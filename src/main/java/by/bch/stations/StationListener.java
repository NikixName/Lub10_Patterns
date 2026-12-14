package by.bch.stations;

/** Тот, кто хочет знать о появлении новой станции. */
public interface StationListener {
    void stationAdded(Station station);
}
