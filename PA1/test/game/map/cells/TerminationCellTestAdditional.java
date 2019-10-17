package game.map.cells;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import util.Coordinate;
import util.Direction;
import util.PipePatterns;

import static org.junit.jupiter.api.Assertions.*;

public class TerminationCellTestAdditional {
    private static Coordinate DEFAULT_COORD = new Coordinate(1, 2);
    private static Direction DEFAULT_DIR = Direction.UP;
    private static TerminationCell.Type DEFAULT_TYPE = TerminationCell.Type.SOURCE;

    private TerminationCell cell = null;

    /**
     * Tests whether can correctly set a given {@link FillableCell} to be filled.
     * <p>
     * Succeeds if the {@link FillableCell} is correctly filled.
     * </p>
     */
    @Test
    void givenCell_whenSetFilled_assertCorrectisFilled() {
        cell = new TerminationCell(DEFAULT_COORD, DEFAULT_DIR, DEFAULT_TYPE);
        cell.setFilled();

        assertEquals(PipePatterns.Filled.UP_ARROW, cell.toSingleChar());
    }

    @AfterEach
    void tearDown() {
        cell = null;
    }
}
