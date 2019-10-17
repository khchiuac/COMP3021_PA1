package game.map.cells;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import util.Coordinate;
import util.Direction;

import static org.junit.jupiter.api.Assertions.*;

public class CellTestAdditional {
    private static Coordinate DEFAULT_COORDINATE = new Coordinate(1, 2);

    private Cell cell = null;

    /**
     * Tests whether can correctly create a {@link FillableCell} when given the corresponding character.
     * <p>
     * Succeeds if the {@link FillableCell} is correctly constructed.
     * </p>
     */
    @Test
    void givenFillableCellChar_whenCreateCellFromCharWithTerminationType_assertCorrectType() {
        cell = Cell.fromChar('.', DEFAULT_COORDINATE, TerminationCell.Type.SOURCE);

        assertTrue(cell instanceof FillableCell);
        assertEquals(DEFAULT_COORDINATE, cell.coord);
    }

    @AfterEach
    void tearDown() {
        cell = null;
    }
}
