package by.bch.stations;

/** Способ расчёта стоимости обработки вагона. */
public interface TariffStrategy {
    double cost(int wagons);
}
