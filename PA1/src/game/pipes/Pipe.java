package game.pipes;

import game.MapElement;
import org.jetbrains.annotations.NotNull;
import util.Direction;
import util.PipePatterns;

import java.util.ArrayList;

public class Pipe implements MapElement {

    @NotNull
    private final Shape shape;
    private boolean filled = false;

    /**
     * Creates a new pipe with a given shape.
     *
     * @param shape Shape of the pipe.
     */
    public Pipe(@NotNull Shape shape) {
        // TODO
        this.shape = shape;
    }

    /**
     * Sets the pipe as filled.
     */
    public void setFilled() {
        // TODO
        filled = true;
    }

    /**
     * @return Whether this pipe is filled.
     */
    public boolean getFilled() {
        // TODO
        return filled;
        // return false;
    }

    /**
     * @return List of connections for this pipe.
     * @throws IllegalStateException if {@code this} pipe cannot be identified.
     */
    public @NotNull Direction[] getConnections() throws IllegalStateException{
        // TODO
        ArrayList<Direction> connections = new ArrayList<>();
        if (shape==Shape.HORIZONTAL) {
            connections.add(Direction.LEFT);
            connections.add(Direction.RIGHT);
        }
        else if (shape==Shape.VERTICAL) {
            connections.add(Direction.UP);
            connections.add(Direction.DOWN);
        }
        else if (shape==Shape.TOP_LEFT) {
            connections.add(Direction.UP);
            connections.add(Direction.LEFT);
        }
        else if (shape==Shape.TOP_RIGHT) {
            connections.add(Direction.UP);
            connections.add(Direction.RIGHT);
        }
        else if (shape==Shape.BOTTOM_LEFT) {
            connections.add(Direction.DOWN);
            connections.add(Direction.LEFT);
        }
        else if (shape==Shape.BOTTOM_RIGHT) {
            connections.add(Direction.DOWN);
            connections.add(Direction.RIGHT);
        }
        else if (shape==Shape.CROSS) { // if (shape==Shape.CROSS)
            connections.add(Direction.UP);
            connections.add(Direction.DOWN);
            connections.add(Direction.LEFT);
            connections.add(Direction.RIGHT);
        }
        else throw new IllegalStateException("This pipe can't be identified.");
        Direction[] connectionsArray = new Direction[connections.size()];
        connections.toArray(connectionsArray);
        return connectionsArray;
    }

    /**
     * @return The character representation of this pipe. Note that the representation is different for filled and
     * unfilled pipes.
     */
    @Override
    public char toSingleChar() {
        // TODO
        if (filled) {
            if (shape==Shape.HORIZONTAL) return PipePatterns.Filled.HORIZONTAL;
            else if (shape==Shape.VERTICAL) return PipePatterns.Filled.VERTICAL;
            else if (shape==Shape.TOP_LEFT) return PipePatterns.Filled.TOP_LEFT;
            else if (shape==Shape.TOP_RIGHT) return PipePatterns.Filled.TOP_RIGHT;
            else if (shape==Shape.BOTTOM_LEFT) return PipePatterns.Filled.BOTTOM_LEFT;
            else if (shape==Shape.BOTTOM_RIGHT) return PipePatterns.Filled.BOTTOM_RIGHT;
            else if (shape==Shape.CROSS) return PipePatterns.Filled.CROSS;
            else return '\0';
        }
        else { //!filled
            if (shape==Shape.HORIZONTAL) return PipePatterns.Unfilled.HORIZONTAL;
            else if (shape==Shape.VERTICAL) return PipePatterns.Unfilled.VERTICAL;
            else if (shape==Shape.TOP_LEFT) return PipePatterns.Unfilled.TOP_LEFT;
            else if (shape==Shape.TOP_RIGHT) return PipePatterns.Unfilled.TOP_RIGHT;
            else if (shape==Shape.BOTTOM_LEFT) return PipePatterns.Unfilled.BOTTOM_LEFT;
            else if (shape==Shape.BOTTOM_RIGHT) return PipePatterns.Unfilled.BOTTOM_RIGHT;
            else if (shape==Shape.CROSS) return PipePatterns.Unfilled.CROSS;
            else return '\0';
        }
    }

    /**
     * Converts a String to a Pipe.
     *
     * <p>
     * Refer to README for the list of ASCII representation to the pipes.
     * </p>
     *
     * @param rep String representation of the pipe. For example, "HZ" corresponds to a pipe of horizontal shape.
     * @return Pipe identified by the string.
     * @throws IllegalArgumentException if the String does not represent a known pipe.
     */
    public static @NotNull Pipe fromString(@NotNull String rep) throws IllegalArgumentException{
        // TODO
        if (rep.equals("TL")) return (new Pipe(Shape.TOP_LEFT));
        else if (rep.equals("TR")) return (new Pipe(Shape.TOP_RIGHT));
        else if (rep.equals("BL")) return (new Pipe(Shape.BOTTOM_LEFT));
        else if (rep.equals("BR")) return (new Pipe(Shape.BOTTOM_RIGHT));
        else if (rep.equals("HZ")) return (new Pipe(Shape.HORIZONTAL));
        else if (rep.equals("VT")) return (new Pipe(Shape.VERTICAL));
        else if (rep.equals("CR")) return (new Pipe(Shape.CROSS));
        else throw new IllegalArgumentException("The String does not represent a known pipe!");
    }

    public enum Shape {
        HORIZONTAL(PipePatterns.Filled.HORIZONTAL, PipePatterns.Unfilled.HORIZONTAL),
        VERTICAL(PipePatterns.Filled.VERTICAL, PipePatterns.Unfilled.VERTICAL),
        TOP_LEFT(PipePatterns.Filled.TOP_LEFT, PipePatterns.Unfilled.TOP_LEFT),
        TOP_RIGHT(PipePatterns.Filled.TOP_RIGHT, PipePatterns.Unfilled.TOP_RIGHT),
        BOTTOM_LEFT(PipePatterns.Filled.BOTTOM_LEFT, PipePatterns.Unfilled.BOTTOM_LEFT),
        BOTTOM_RIGHT(PipePatterns.Filled.BOTTOM_RIGHT, PipePatterns.Unfilled.BOTTOM_RIGHT),
        CROSS(PipePatterns.Filled.CROSS, PipePatterns.Unfilled.CROSS);

        final char filledChar;
        final char unfilledChar;

        /**
         *
         * @param filled Representation of {@code this} shape when filled
         * @param unfilled Representation of {@code this} shape when unfilled
         */
        Shape(char filled, char unfilled) {
            this.filledChar = filled;
            this.unfilledChar = unfilled;
        }

        /**
         *
         * @param isFilled The filling state of {@code this} shape
         * @return The character representation of {@code this} shape according to the filling state
         */
        char getCharByState(boolean isFilled) {
            // TODO
            if (isFilled) return filledChar;
            else return unfilledChar;
            // return '\0';
        }
    }
}
