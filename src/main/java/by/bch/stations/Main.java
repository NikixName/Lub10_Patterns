package by.bch.stations;

public class Main {
    public static void main(String[] args) {
        System.out.println(Config.getInstance().getDivisionName());

        StationRegistry registry = new StationRegistry();
        registry.subscribe(station -> System.out.println("Новая станция: " + station.getName()));
        registry.add(StationFactory.create(StationType.SORTING, "Гомель-Сортировочный"));
        registry.add(StationFactory.create(StationType.PASSENGER, "Гомель-Пассажирский"));
        registry.add(StationFactory.create(StationType.FREIGHT, "Речица"));

        System.out.print(new ReportPrinter().print(registry.getStations(), "text"));
        System.out.println(new StationDescriber().describe(registry.getStations().get(0)));
        System.out.println("Стоимость: " + new TariffCalculator(new DiscountTariff()).calculate(15));
    }
}
