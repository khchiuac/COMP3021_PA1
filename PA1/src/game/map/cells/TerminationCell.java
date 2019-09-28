package game.map.cells;

import org.jetbrains.annotations.NotNull;
import util.Coordinate;
import util.Direction;
import util.PipePatterns;

import javax.naming.directory.DirContext;

/**
 * Represents a source or a sink {@link Cell}.
 */
public class TerminationCell extends Cell {

    private boolean isFilled = false;
    @NotNull
    public final Direction pointingTo;
    @NotNull
    public final Type type;

    /**
     *
     * @param coord coordination of this cell
     * @param d direction of this termination
     * @param type type of this termination
     */
    public TerminationCell(Coordinate coord, @NotNull Direction d, @NotNull Type type) {
        // TODO
        super(coord);
        this.pointingTo = d;
        this.type = type;
    }

    /**
     * Sets this cell as filled.
     */
    public void setFilled() {
        // TODO
        isFilled = true;
    }

    /**
     * <p>
     * Hint: use {@link util.PipePatterns}
     * </p>
     *
     * @return the character representation of a termination cell in game
     */
    @Override
    public char toSingleChar() {
        // TODO
        if (isFilled) {
            if (pointingTo==Direction.UP) return PipePatterns.Filled.UP_ARROW;
            else if (pointingTo==Direction.DOWN) return PipePatterns.Filled.DOWN_ARROW;
            else if (pointingTo==Direction.LEFT) return PipePatterns.Filled.LEFT_ARROW;
            else if (pointingTo==Direction.RIGHT) return PipePatterns.Filled.RIGHT_ARROW;
            else return '\0';
        }
        else { //!isFilled
            if (pointingTo==Direction.UP) return PipePatterns.Unfilled.UP_ARROW;
            else if (pointingTo==Direction.DOWN) return PipePatterns.Unfilled.DOWN_ARROW;
            else if (pointingTo==Direction.LEFT) return PipePatterns.Unfilled.LEFT_ARROW;
            else if (pointingTo==Direction.RIGHT) return PipePatterns.Unfilled.RIGHT_ARROW;
            else return '\0';
        }
        // return '\0';
    }

    public enum Type {
        SOURCE, SINK
    }
}
