package game.map;

import game.map.cells.FillableCell;
import game.pipes.Pipe;
import org.junit.jupiter.api.Test;
import util.Coordinate;

import static org.junit.jupiter.api.Assertions.*;

public class MapTestAdditional {
    private static Coordinate DEFAULT_COORD = new Coordinate(2, 2);

    /**
     * Tests whether the third pipe can be filled when connected with the source with the correct direction.
     * <p>
     * Succeeds if the pipe is filled.
     * </p>
     */
    @Test
    void givenThreePipes_ifCanFillPipeFromCorrectDirection_thenSuccess() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        map.fillTiles(3);

        assertTrue(() -> map.cells[1][1] instanceof FillableCell);
        final var firstCell = (FillableCell) map.cells[1][1];
        assertTrue(() -> firstCell.getPipe().isPresent() && firstCell.getPipe().get().getFilled());

        assertTrue(() -> map.cells[2][1] instanceof FillableCell);
        final var secondCell = (FillableCell) map.cells[2][1];
        assertTrue(() -> secondCell.getPipe().isPresent() && secondCell.getPipe().get().getFilled());

        assertTrue(() -> map.cells[2][2] instanceof FillableCell);
        final var thirdCell = (FillableCell) map.cells[2][2];
        assertTrue(() -> thirdCell.getPipe().isPresent() && thirdCell.getPipe().get().getFilled());
    }

    /**
     * Tests whether the third pipe can be filled when not connected with the source due to incorrect direction.
     * <p>
     * Succeeds if the pipe is not filled.
     * </p>
     */
    @Test
    void givenThreePipe_ifCanFillPipeFromIncorrectDirection_thenFail() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.VERTICAL)));

        map.fillTiles(3);

        assertTrue(() -> map.cells[1][1] instanceof FillableCell);
        final var firstCell = (FillableCell) map.cells[1][1];
        assertTrue(() -> firstCell.getPipe().isPresent() && firstCell.getPipe().get().getFilled());

        assertTrue(() -> map.cells[2][1] instanceof FillableCell);
        final var secondCell = (FillableCell) map.cells[2][1];
        assertTrue(() -> secondCell.getPipe().isPresent() && secondCell.getPipe().get().getFilled());

        assertTrue(() -> map.cells[2][2] instanceof FillableCell);
        final var thirdCell = (FillableCell) map.cells[2][2];
        assertFalse(() -> thirdCell.getPipe().isPresent() && thirdCell.getPipe().get().getFilled());
    }

    /**
     * Tests whether pipe in a {@link FillableCell} can be undone.
     * <p>
     * Succeeds if the cell is replaced by an empty cell in the coordinate specified.
     * </p>
     */
    @Test
    void placedPipes_ifUndoCorrectCoordinate_assertEmptyCell() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        map.undo(DEFAULT_COORD);

        assertTrue(() -> map.cells[2][2] instanceof FillableCell);
        final var undoCell = (FillableCell) map.cells[2][2];
        assertTrue(() -> undoCell.getPipe().isEmpty());
    }

    /**
     * Tests whether pipe in a cell that is not an instance of {@link FillableCell} can be undone.
     * <p>
     * Succeeds if IllegalArgumentException are thrown.
     * </p>
     */
    @Test
    void placedPipes_ifUndoWrongCoordinate_assertThrows() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        assertThrows(IllegalArgumentException.class,()->{
            map.undo(new Coordinate(3,3));
        });
    }

    /**
     * Tests whether the map can correctly check whether there exists a path from {@code sourceCell} to {@code sinkCell} when such path doesn't exist.
     * <p>
     * Succeeds if the map indicates there's no path.
     * </p>
     */
    @Test
    void givenPipes_ifNoPathFromSourceToSink_thenCheckPathFail() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));

        assertFalse(map.checkPath());

        map.fillTiles(1);

        assertFalse(map.checkPath());
    }

    /**
     * Tests whether the map can correctly check whether there exists a path from {@code sourceCell} to {@code sinkCell} when such path exists.
     * <p>
     * Succeeds if the map indicates there's paths.
     * </p>
     */
    @Test
    void givenPipes_ifAPathFromSourceToSink_thenCheckPathSuccess() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        assertTrue(map.checkPath());

        map.fillTiles(2);

        assertTrue(map.checkPath());
    }

    /**
     * Tests whether the map can correctly determines that the player can go on playing when there is still cells to fill in a round.
     * <p>
     * Succeeds if the map indicates the player has not lost.
     * </p>
     */
    @Test
    void givenPipes_ifExistFill_thenNotHasLost() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        map.fillTiles(2);

        map.fillTiles(3);

        assertFalse(map.hasLost());
    }

    /**
     * Tests whether the map can correctly determines that the player can go on playing when there is no cells to fill in a round.
     * <p>
     * Succeeds if the map indicates the player has lost.
     * </p>
     */
    @Test
    void givenPipes_ifNoFill_thenHasLost() {
        final var cellRep =
                "WWWW\n" +
                        "W.<W\n" +
                        "W..>\n" +
                        "WWWW";
        final var map = assertDoesNotThrow(() -> Map.fromString(4, 4, cellRep));

        assertTrue(() -> map.tryPlacePipe(1, 1, new Pipe(Pipe.Shape.BOTTOM_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 1, new Pipe(Pipe.Shape.TOP_RIGHT)));
        assertTrue(() -> map.tryPlacePipe(2, 2, new Pipe(Pipe.Shape.HORIZONTAL)));

        map.fillTiles(3);

        map.fillTiles(4);

        assertTrue(map.hasLost());
    }
}
