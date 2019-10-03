package game.map.cells;

import game.MapElement;
import game.pipes.Pipe;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import util.Coordinate;

import java.util.Optional;

/**
 * Represents a {@link Cell} which can contain a pipe.
 */
public class FillableCell extends Cell implements MapElement {

    @Nullable
    private final Pipe pipe;

    /**
     * Constructs a {@link FillableCell}.
     *
     * @param coord Coordinate where the cell resides in the map.
     */
    public FillableCell(@NotNull Coordinate coord) {
        //TODO
        super(coord);
        pipe = null;
    }

    /**
     * Constructs a {@link FillableCell} with a pipe already contained in it.
     *
     * @param coord Coordinate where the cell resides in the map.
     * @param pipe The pipe inside this cell.
     */
    public FillableCell(@NotNull Coordinate coord, @Nullable Pipe pipe) {
        //TODO
        super(coord);
        this.pipe = pipe;
        // pipe = null;
    }

    /**
     * @return An {@link java.util.Optional} representing the pipe in this tile.
     */
    public @NotNull Optional<Pipe> getPipe() {
        // TODO
        if (pipe!=null) {
            Optional<Pipe> op = Optional.of(pipe);
            return op;
        }
        else throw new NullPointerException("There's no pipe in the cell!");
    }

    /**
     * @return The character representation of the pipe, or {@code '.'} if the cell is empty.
     */
    @Override
    public char toSingleChar() {
        // TODO
        if (getPipe().isEmpty()) {
            return '.';
        }
        else { // pipe is not null
            return getPipe().get().toSingleChar();
        }
        // return '\0';
    }
}
