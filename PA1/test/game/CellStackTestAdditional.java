package game;

import game.map.cells.FillableCell;
import game.pipes.Pipe;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Coordinate;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class CellStackTestAdditional {
    private CellStack stack = null;
    private FillableCell cell = null;
    private Pipe pipe = null;
    private static Coordinate DEFAULT_COORD = new Coordinate(1, 2);
    private static Pipe.Shape DEFAULT_SHAPE = Pipe.Shape.CROSS;

    @Test
    void givenStackWithFilledCell_ifPop_returnNull() {
        stack = new CellStack();
        pipe = new Pipe(DEFAULT_SHAPE);
        pipe.setFilled();
        cell = new FillableCell(DEFAULT_COORD, pipe);

        stack.push(cell);

        final var poppedCell = assertDoesNotThrow(() -> stack.pop());

        assertNull(poppedCell);
    }

    @AfterEach
    void teardown() {
        stack = null;
        cell = null;
    }
}
