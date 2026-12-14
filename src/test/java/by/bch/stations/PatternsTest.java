package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Проверка найденных шаблонов: фабрика, наблюдатель, стратегия. */
class PatternsTest {
    @Test
    void factoryCreatesTracks() {
        assertEquals(20, StationFactory.create(StationType.SORTING, "А").getTracks());
    }

    @Test
    void observerIsNotified() {
        StationRegistry registry = new StationRegistry();
        List<String> names = new ArrayList<>();
        registry.subscribe(station -> names.add(station.getName()));
        registry.add(StationFactory.create(StationType.FREIGHT, "Речица"));
        assertEquals(List.of("Речица"), names);
    }

    @Test
    void strategyChangesCost() {
        TariffCalculator calculator = new TariffCalculator(new StandardTariff());
        assertEquals(150.0, calculator.calculate(15));
        calculator.setStrategy(new DiscountTariff());
        assertEquals(120.0, calculator.calculate(15));
    }
}
