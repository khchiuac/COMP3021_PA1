package game.map;

import game.map.cells.Cell;
import game.map.cells.FillableCell;
import game.map.cells.TerminationCell;
import game.map.cells.Wall;
import game.pipes.Pipe;
import io.Deserializer;
import org.jetbrains.annotations.NotNull;
import util.Coordinate;
import util.Direction;
import util.StringUtils;

import java.util.*;

/**
 * Map of the game.
 */
public class Map {
    // if ConcurrentUpdateException, see fillTiles() function in see class

    private final int rows;
    private final int cols;
    @NotNull
    final Cell[][] cells;

    public TerminationCell sourceCell;
    public TerminationCell sinkCell;


    /**
     * You can use this variable to implement the {@link Map#fillTiles} method, but it is not necessary
     */
    @NotNull
    private final Set<Coordinate> filledTiles = new HashSet<>();
    /**
     * You can use this variable to implement the {@link Map#fillTiles} method, but it is not necessary
     */
    private int prevFilledTiles = 0;
    private int postFilledTiles = 0;
    /**
     * You can use this variable to implement the {@link Map#fillTiles} method, but it is not necessary
     */
    private Integer prevFilledDistance;

    /**
     * Creates a map with size of rows x cols.
     *
     * <p>
     * You should make sure that the map generated adheres to the specifications as stated in the README.
     * </p>
     *
     * @param rows Number of rows.
     * @param cols Number of columns.
     */
    public Map(int rows, int cols) {
        // TODO
        if (rows<3 || cols<3) throw new IllegalArgumentException("# of rows < 3 or # cols < 3");
        else {
            rows += 2;
            cols += 2;
            this.rows = rows;
            this.cols = cols;
            cells = new Cell[rows][cols];
            // create the map
            for (int i=0; i<rows; ++i) {
                for (int j=0; j<cols; ++j) {
                    Coordinate coord = new Coordinate(i, j);
                    if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                        cells[i][j] = Cell.fromChar('W', coord, null);
                    }
                    else cells[i][j] = Cell.fromChar('.', coord, null);
                }
            }
            Random rand = new Random();

            // create sourceCell
            int sourceCellType = rand.nextInt(4); // Pointing up, down, left and right
            int sourceCellRow = rand.nextInt(rows-2)+1;
            int sourceCellCol = rand.nextInt(cols-2)+1;
            Coordinate sourceCoord = null;
            switch (sourceCellType) {
                case 0: // pointing up, can't be at row 1
                    if (sourceCellRow==1) ++sourceCellRow;
                    sourceCoord = new Coordinate(sourceCellRow, sourceCellCol);
                    sourceCell = new TerminationCell(sourceCoord, Direction.UP, TerminationCell.Type.SOURCE);
                    cells[sourceCellRow][sourceCellCol] = sourceCell;
                    break;
                case 1: // pointing down, can't be at row (rows-2)
                    if (sourceCellRow==rows-2) --sourceCellRow;
                    sourceCoord = new Coordinate(sourceCellRow, sourceCellCol);
                    sourceCell = new TerminationCell(sourceCoord, Direction.DOWN, TerminationCell.Type.SOURCE);
                    cells[sourceCellRow][sourceCellCol] = sourceCell;
                    break;
                case 2: // pointing left, can't be at col 1
                    if (sourceCellCol==1) ++sourceCellCol;
                    sourceCoord = new Coordinate(sourceCellRow, sourceCellCol);
                    sourceCell = new TerminationCell(sourceCoord, Direction.LEFT, TerminationCell.Type.SOURCE);
                    cells[sourceCellRow][sourceCellCol] = sourceCell;
                    break;
                default: // pointing right, can't be at col (cols-2)
                    if (sourceCellCol==cols-2) --sourceCellCol;
                    sourceCoord = new Coordinate(sourceCellRow, sourceCellCol);
                    sourceCell = new TerminationCell(sourceCoord, Direction.RIGHT, TerminationCell.Type.SOURCE);
                    cells[sourceCellRow][sourceCellCol] = sourceCell;
                    break;
            }

            // create sinkCell
            int sinkCellType = rand.nextInt(4);
            int possibleRow = rand.nextInt(rows-2)+1;
            int possibleCol = rand.nextInt(cols-2)+1;
            Coordinate sinkCoord = null;
            switch (sinkCellType) {
                case 0: // row 0, pointing up
                    sinkCoord = new Coordinate(0, possibleCol);
                    sinkCell = new TerminationCell(sinkCoord, Direction.UP, TerminationCell.Type.SINK);
                    cells[0][possibleCol] = sinkCell;
                    break;
                case 1: // row (rows-1), pointing down
                    sinkCoord = new Coordinate(rows-1, possibleCol);
                    sinkCell = new TerminationCell(sinkCoord, Direction.DOWN, TerminationCell.Type.SINK);
                    cells[rows-1][possibleCol] = sinkCell;
                    break;
                case 2: // col 0, pointing left
                    sinkCoord = new Coordinate(possibleRow, 0);
                    sinkCell = new TerminationCell(sinkCoord, Direction.LEFT, TerminationCell.Type.SINK);
                    cells[possibleRow][0] = sinkCell;
                    break;
                default: // col (cols-1), pointing right
                    sinkCoord = new Coordinate(possibleRow, cols-1);
                    sinkCell = new TerminationCell(sinkCoord, Direction.RIGHT, TerminationCell.Type.SINK);
                    cells[possibleRow][cols-1] = sinkCell;
            }
        }
    }

    /**
     * Creates a map with the given cells.
     *
     * <p>
     * You should make sure that the map generated adheres to the specifications as stated in the README.
     * </p>
     *
     * @param rows  Number of rows.
     * @param cols  Number of columns.
     * @param cells Cells to fill the map.
     */
    public Map(int rows, int cols, @NotNull Cell[][] cells) {
        // TODO
        if (rows<3 || cols<3) throw new IllegalArgumentException("# of rows < 3 or # cols < 3");
        else {
            this.rows = rows;
            this.cols = cols;
            this.cells = cells;
            // sourceCell & sinkCell
            for (int i=0; i<rows; ++i) {
                for (int j=0; j<cols; ++j) {
                    if (cells[i][j] instanceof TerminationCell) {
                        TerminationCell thisTerminationCell = (TerminationCell) cells[i][j];
                        if (thisTerminationCell.type==TerminationCell.Type.SOURCE)
                            sourceCell = new TerminationCell(thisTerminationCell.coord, thisTerminationCell.pointingTo, thisTerminationCell.type);
                        else
                            sinkCell = new TerminationCell(thisTerminationCell.coord, thisTerminationCell.pointingTo, thisTerminationCell.type);
                    }
                }
            }
        }
    }

    /**
     * Constructs a map from a map string.
     * <p>
     * This is a convenience method for unit testing.
     * </p>
     *
     * @param rows     Number of rows.
     * @param cols     Number of columns.
     * @param cellsRep String representation of the map, with columns delimited by {@code '\n'}.
     * @return A map with the cells set from {@code cellsRep}.
     * @throws IllegalArgumentException If the map is incorrectly formatted.
     */
    @NotNull
    static Map fromString(int rows, int cols, @NotNull String cellsRep) {
        var cells = Deserializer.parseString(rows, cols, cellsRep);

        return new Map(rows, cols, cells);
    }

    /**
     * Tries to place a pipe at (row, col).
     *
     * @param coord Coordinate to place pipe at.
     * @param pipe  Pipe to place in cell.
     * @return {@code true} if the pipe is placed in the cell, {@code false} otherwise.
     */
    public boolean tryPlacePipe(@NotNull final Coordinate coord, @NotNull final Pipe pipe) {
        return tryPlacePipe(coord.row, coord.col, pipe);
    }

    /**
     * Tries to place a pipe at (row, col).
     *
     * <p>
     * Note: You cannot overwrite the pipe of a cell once the cell is occupied.
     * </p>
     * <p>
     * Hint: Remember to check whether the map coordinates are within bounds, and whether the target cell is a 
     * {@link FillableCell}.
     * </p>
     *
     * @param row One-Based row number to place pipe at.
     * @param col One-Based column number to place pipe at.
     * @param p   Pipe to place in cell.
     * @return {@code true} if the pipe is placed in the cell, {@code false} otherwise.
     */
    boolean tryPlacePipe(int row, int col, @NotNull Pipe p) {
        // TODO
        // check the coordinate is within bounds
        if (row<0 || row>=rows) return false;
        if (col<0 || col>=cols) return false;

        // check the target cell is a FillableCell
        if (!(cells[row][col] instanceof FillableCell)) return false;
        else {
            FillableCell thisCell = (FillableCell)(cells[row][col]);
            // the FillableCell is not occupied
            if (thisCell.getPipe().isEmpty()){
                cells[row][col] = new FillableCell(cells[row][col].coord, p);
                return true;
            }
            // the FillableCell is occupied
            else return false;
        }
        // return false;
    }

    /**
     * Displays the current map.
     */
    public void display() {
        final int padLength = Integer.valueOf(rows - 1).toString().length();

        Runnable printColumns = () -> {
            System.out.print(StringUtils.createPadding(padLength, ' '));
            System.out.print(' ');
            for (int i = 0; i < cols - 2; ++i) {
                System.out.print((char) ('A' + i));
            }
            System.out.println();
        };

        printColumns.run();

        for (int i = 0; i < rows; ++i) {
            if (i != 0 && i != rows - 1) {
                System.out.print(String.format("%1$" + padLength + "s", i));
            } else {
                System.out.print(StringUtils.createPadding(padLength, ' '));
            }

            Arrays.stream(cells[i]).forEachOrdered(elem -> System.out.print(elem.toSingleChar()));

            if (i != 0 && i != rows - 1) {
                System.out.print(i);
            }

            System.out.println();
        }

        printColumns.run();
    }

    /**
     * Undoes a step from the map.
     *
     * <p>
     * Effectively replaces the cell with an empty cell in the coordinate specified.
     * </p>
     *
     * @param coord Coordinate to reset.
     * @throws IllegalArgumentException if the cell is not an instance of {@link FillableCell}.
     */
    public void undo(@NotNull final Coordinate coord) {
        // TODO
        Cell thisCell = cells[coord.row][coord.col];
        if (!(thisCell instanceof FillableCell)) throw new IllegalArgumentException("The cell is not an instance of FillableCell");
        else {
            cells[coord.row][coord.col] = new FillableCell(coord);
        }
    }

    /**
     * Fills the source cell.
     */
    public void fillBeginTile() {
        sourceCell.setFilled();
    }

    /**
     * Fills all pipes that are within {@code distance} units from the {@code sourceCell}.
     * 
     * <p>
     * Hint: There are two ways to approach this. You can either iteratively fill the tiles by distance (i.e. filling 
     * distance=0, distance=1, etc), or you can save the tiles you have already filled, and fill all adjacent cells of 
     * the already-filled tiles. Whichever method you choose is up to you, as long as the result is the same.
     * </p>
     *
     * @param distance Distance to fill pipes.
     */
    public void fillTiles(int distance) {
        // TODO
        fillBeginTile(); // fill the source tile
        prevFilledTiles = filledTiles.size();
        filledTiles.clear();
        if (distance!=0) {
            Direction sourceDirection = sourceCell.pointingTo;
            Coordinate offset = sourceDirection.getOffset();
            Coordinate pointed = sourceCell.coord.add(offset);
            if ((cells[pointed.row][pointed.col] instanceof FillableCell) && (((FillableCell) cells[pointed.row][pointed.col]).getPipe().isPresent()) && (!filledTiles.contains(pointed))) {
                if (Arrays.asList(((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getConnections()).contains(sourceDirection.getOpposite())) {
                    if (!((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getFilled()) // when the tile is not filled
                        ((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().setFilled();
                    filledTiles.add(pointed);
                }
            }
            if (distance>1) { // loop through all the filled tiles
                for (int d=1; d<distance; ++d) {
                    int filledTilesSize = filledTiles.size();
                    final Set<Coordinate> wantedFilledTiles = new HashSet<>();
                    for (Coordinate filledCoord : filledTiles) {
                        for (Direction pointedDirection : ((FillableCell) cells[filledCoord.row][filledCoord.col]).getPipe().get().getConnections()) {
                            offset = pointedDirection.getOffset();
                            pointed = filledCoord.add(offset);
                            if ((cells[pointed.row][pointed.col] instanceof FillableCell) && (((FillableCell) cells[pointed.row][pointed.col]).getPipe().isPresent()) && (!filledTiles.contains(pointed))) {
                                if (Arrays.asList(((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getConnections()).contains(pointedDirection.getOpposite())) {
                                    if (!((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getFilled())
                                        ((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().setFilled();
                                    wantedFilledTiles.add(pointed);
                                }
                            }
                        }
                    }
                    for (Coordinate wantedfilledCoord : wantedFilledTiles) {
                        filledTiles.add(wantedfilledCoord);
                    }
                }
            }
        }
        postFilledTiles = filledTiles.size();
    }

    // for storing checked tiles, used in checkPath() and helper function checkCell()
    @NotNull
    private final Set<Coordinate> checkedTiles = new HashSet<>();

    // helper function for checking a Fillable cell, used in checkPath()
    public boolean checkCell(Coordinate coord) {
        for (Direction pointedDirection : ((FillableCell)cells[coord.row][coord.col]).getPipe().get().getConnections()) { // for all the cells pointing at by the pipe in this cell
            Coordinate offset = pointedDirection.getOffset();
            Coordinate pointed = coord.add(offset); // the coordinate of the pointed cell
            if ((cells[pointed.row][pointed.col] instanceof TerminationCell) && (!pointed.equals(sourceCell.coord))) return true;
            else if ((cells[pointed.row][pointed.col] instanceof FillableCell) && (!checkedTiles.contains(pointed))) { // when the pointed cell is unchecked before
                FillableCell pointedCell = (FillableCell)cells[pointed.row][pointed.col];
                if (pointedCell.getPipe().isPresent()) { // when the cell is not empty, pipe inside
                    if (Arrays.asList(((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getConnections()).contains(pointedDirection.getOpposite())) {
                        checkedTiles.add(coord); // this cell is checked!
                        return checkCell(pointed);
                    }
                }
            }
        }
        return false;
    }

    /**
     * Checks whether there exists a path from {@code sourceCell} to {@code sinkCell}.
     * 
     * <p>
     * Hint: This problem is similar to finding a specific node in a graph. As stated in the README, one of the ways you
     * could approach this is to use Breadth-First Search.
     * </p>
     *
     * @return {@code true} if a path exists, else {@code false}.
     */
    public boolean checkPath() {
        // TODO
        checkedTiles.clear();
        Direction sourceDirection = sourceCell.pointingTo;
        Coordinate offset = sourceDirection.getOffset();
        Coordinate pointed = sourceCell.coord.add(offset);
        if (cells[pointed.row][pointed.col] instanceof TerminationCell) return true; // when the source cell points directly at the sink cell
        else if (cells[pointed.row][pointed.col] instanceof FillableCell) {
            if (((FillableCell)cells[pointed.row][pointed.col]).getPipe().isEmpty()) return false; // when the source cell points at an empty cell
            else if (Arrays.asList(((FillableCell) cells[pointed.row][pointed.col]).getPipe().get().getConnections()).contains(sourceDirection.getOpposite())) { // connected
                return checkCell(pointed);
            }
        }
        return false;
    }

    /**
     * <p>
     * Hint: From the README: {@code The game is lost when a round ends and no pipes are filled during the round.} Is
     * there a way to check whether pipes are filled during a round?
     * </p>
     *
     * @return {@code true} if the game is lost.
     */
    public boolean hasLost() {
        // TODO
        return (prevFilledTiles==postFilledTiles);
    }
}
