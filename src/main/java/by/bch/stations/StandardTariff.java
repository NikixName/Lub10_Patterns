package by.bch.stations;

/** Обычный тариф: фиксированная ставка за вагон. */
public class StandardTariff implements TariffStrategy {
    @Override
    public double cost(int wagons) {
        return wagons * 10.0;
    }
}
