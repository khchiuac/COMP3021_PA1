package game.pipes;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import util.Direction;
import util.PipePatterns;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class PipeTestAdditional {
    private static Pipe.Shape DEFAULT_SHAPE = Pipe.Shape.CROSS;

    private Pipe pipe = null;

    @Test
    void givenShape_assertCorrectUnfilledPipe() {
        pipe = new Pipe(DEFAULT_SHAPE);

        assertFalse(pipe.getFilled());
    }

    @Test
    void givenShape_setFilled_assertCorrectFilledPipe() {
        pipe = new Pipe(DEFAULT_SHAPE);
        pipe.setFilled();

        assertTrue(pipe.getFilled());
    }

    @Test
    void givenCrossPipe_assertGetConnectiongs() {
        pipe = new Pipe(DEFAULT_SHAPE);

        assertTrue(Arrays.asList(pipe.getConnections()).contains(Direction.UP));
        assertTrue(Arrays.asList(pipe.getConnections()).contains(Direction.DOWN));
        assertTrue(Arrays.asList(pipe.getConnections()).contains(Direction.LEFT));
        assertTrue(Arrays.asList(pipe.getConnections()).contains(Direction.RIGHT));
    }

    @Test
    void givenPipe_assertSingleCharRepresentation() {
        pipe = new Pipe(DEFAULT_SHAPE);

        assertEquals(PipePatterns.Unfilled.CROSS, pipe.toSingleChar());
    }

    @AfterEach
    void tearDown() {pipe = null;}
}
