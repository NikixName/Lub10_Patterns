package by.bch.stations;

/** Общие настройки программы. */
public class Config {
    private static Config instance;

    private final String divisionName = "Гомельское отделение Белорусской железной дороги";

    private Config() {
    }

    public static Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    public String getDivisionName() { return divisionName; }
}
