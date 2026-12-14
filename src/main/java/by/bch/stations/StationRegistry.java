package by.bch.stations;

import java.util.ArrayList;
import java.util.List;

/** Реестр станций. Сообщает подписчикам о новых станциях. */
public class StationRegistry {
    private final List<Station> stations = new ArrayList<>();
    private final List<StationListener> listeners = new ArrayList<>();

    public void subscribe(StationListener listener) {
        listeners.add(listener);
    }

    public void add(Station station) {
        stations.add(station);
        for (StationListener listener : listeners) {
            listener.stationAdded(station);
        }
    }

    public List<Station> getStations() { return stations; }
}
