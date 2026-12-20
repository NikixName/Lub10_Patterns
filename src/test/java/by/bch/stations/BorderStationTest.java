package by.bch.stations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/** Проверка нового элемента варианта 4 — пограничной станции (BORDER). */
class BorderStationTest {
    @Test
    void borderStationIsCreatedAndDescribed() {
        Station station = StationFactory.create(StationType.BORDER, "Брузги");
        assertEquals(StationType.BORDER, station.getType());
        assertEquals(6, station.getTracks());
        assertEquals("Брузги: пограничная станция, таможенный контроль",
                new StationDescriber().describe(station));
    }
}
