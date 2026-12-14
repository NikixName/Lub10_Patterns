package by.bch.stations;

/** Льготный тариф: скидка 20 % при партии больше 10 вагонов. */
public class DiscountTariff implements TariffStrategy {
    @Override
    public double cost(int wagons) {
        double total = wagons * 10.0;
        return wagons > 10 ? total * 0.8 : total;
    }
}
