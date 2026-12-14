package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Проверка варианта 1. После вашей правки этот тест должен остаться зелёным. */
class ReportPrinterTest {
    private final List<Station> stations = List.of(new Station("Речица", StationType.FREIGHT, 8));

    @Test
    void textFormat() {
        assertEquals("Речица - 8 путей\n", new ReportPrinter().print(stations, "text"));
    }

    @Test
    void csvFormat() {
        assertEquals("name;type;tracks\nРечица;FREIGHT;8\n", new ReportPrinter().print(stations, "csv"));
    }

    @Test
    void htmlFormat() {
        assertEquals("<ul>\n<li>Речица (8)</li>\n</ul>\n", new ReportPrinter().print(stations, "html"));
    }

    @Test
    void unknownFormat() {
        assertThrows(IllegalArgumentException.class, () -> new ReportPrinter().print(stations, "pdf"));
    }
}
