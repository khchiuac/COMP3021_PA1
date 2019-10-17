package game;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DelayBartestAdditional {
    private DelayBar bar = null;

    @BeforeEach
    void setUp() {bar = new DelayBar(5);}

    @AfterEach
    void teardown() {bar = null;}

    /**
     * Tests whether a {@link DelayBar} can correctly return the number of rounds to wait before the water starts to flow.
     * <p>
     * Succeeds if the correctly number of rounds to wait before the water starts to flow is returned.
     * </p>
     */
    @Test
    void givenDelayBar_ifCountDown_assertDistance() {
        bar.countdown(); // countDown once

        assertEquals(0, bar.distance());

        for (int i = 0; i<4; ++i) { //countDown four times more
            bar.countdown();
        }
        assertEquals(0, bar.distance());

        bar.countdown(); // countDown once

        assertEquals(1, bar.distance());
    }
}
