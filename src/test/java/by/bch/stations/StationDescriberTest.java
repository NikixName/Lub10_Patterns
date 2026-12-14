package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Проверка варианта 2. После вашей правки этот тест должен остаться зелёным. */
class StationDescriberTest {
    @Test
    void passenger() {
        Station station = StationFactory.create(StationType.PASSENGER, "Гомель-Пассажирский");
        assertEquals("Гомель-Пассажирский: пассажирская станция, посадка и высадка",
                new StationDescriber().describe(station));
    }

    @Test
    void freight() {
        Station station = StationFactory.create(StationType.FREIGHT, "Речица");
        assertEquals("Речица: грузовая станция, погрузка и выгрузка", new StationDescriber().describe(station));
    }

    @Test
    void sorting() {
        Station station = StationFactory.create(StationType.SORTING, "Гомель-Сортировочный");
        assertEquals("Гомель-Сортировочный: сортировочная станция, формирование составов",
                new StationDescriber().describe(station));
    }
}
