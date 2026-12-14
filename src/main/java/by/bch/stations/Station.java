package by.bch.stations;

/** Железнодорожная станция: название, тип, число путей. */
public class Station {
    private final String name;
    private final StationType type;
    private final int tracks;

    public Station(String name, StationType type, int tracks) {
        this.name = name;
        this.type = type;
        this.tracks = tracks;
    }

    public String getName() { return name; }
    public StationType getType() { return type; }
    public int getTracks() { return tracks; }
}
