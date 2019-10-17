package game.map;

import game.map.cells.FillableCell;
import game.pipes.Pipe;
import org.junit.jupiter.api.Test;
import util.Coordinate;

import static org.junit.jupiter.api.Assertions.*;

public class MapTestAdditional {
    private static Coordinate DEFAULT_COORD = new Coordinate(2, 2);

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

    @Test
    void givenPipes_ifAPathFromSourceToSinkWithoutFill_thenSuccess() {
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
    }

    @Test
    void givenPipes_ifAPathFromSourceToSinkWithSomeFill_thenSuccess() {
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

        assertTrue(map.checkPath());
    }

    @Test
    void givenPipes_ifExistFill_thenSuccess() {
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

    @Test
    void givenPipes_ifNoFill_thenFail() {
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
