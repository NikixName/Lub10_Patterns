package by.bch.stations;

/** Считает стоимость обработки партии вагонов выбранным тарифом. */
public class TariffCalculator {
    private TariffStrategy strategy;

    public TariffCalculator(TariffStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(TariffStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(int wagons) {
        return strategy.cost(wagons);
    }
}
