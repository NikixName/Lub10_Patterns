package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ConfigTest {
    @Test
    void configIsSingle() {
        assertSame(Config.getInstance(), Config.getInstance());
    }
}
