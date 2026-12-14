package by.bch.stations;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    // ВАРИАНТ 2. Поведение зависит от типа через if. Нужно заменить на полиморфизм
    // (подклассы станций и фабрика) или шаблон Strategy.
    public String describe(Station station) {
        if (station.getType() == StationType.PASSENGER) {
            return station.getName() + ": пассажирская станция, посадка и высадка";
        } else if (station.getType() == StationType.FREIGHT) {
            return station.getName() + ": грузовая станция, погрузка и выгрузка";
        } else if (station.getType() == StationType.SORTING) {
            return station.getName() + ": сортировочная станция, формирование составов";
        } else {
            throw new IllegalArgumentException("Неизвестный тип");
        }
    }
}
