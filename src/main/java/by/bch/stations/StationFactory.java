package by.bch.stations;

/** Создаёт станции нужного типа по заданным параметрам. */
public class StationFactory {

    public static Station create(StationType type, String name) {
        switch (type) {
            case PASSENGER:
                return new Station(name, type, 4);
            case FREIGHT:
                return new Station(name, type, 8);
            case SORTING:
                return new Station(name, type, 20);
            case BORDER:
                return new Station(name, type, 6);
            default:
                throw new IllegalArgumentException("Неизвестный тип: " + type);
        }
    }
}
