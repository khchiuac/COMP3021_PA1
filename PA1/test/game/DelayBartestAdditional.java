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
