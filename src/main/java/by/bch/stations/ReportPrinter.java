package by.bch.stations;

import java.util.List;

/** Формирует отчёт о станциях в разных форматах. */
public class ReportPrinter {

    // ВАРИАНТ 1. Здесь много if. Нужно заменить на шаблон Strategy.
    public String print(List<Station> stations, String format) {
        StringBuilder result = new StringBuilder();
        if (format.equals("text")) {
            for (Station station : stations) {
                result.append(station.getName()).append(" - ").append(station.getTracks()).append(" путей\n");
            }
        } else if (format.equals("csv")) {
            result.append("name;type;tracks\n");
            for (Station station : stations) {
                result.append(station.getName()).append(";").append(station.getType()).append(";")
                        .append(station.getTracks()).append("\n");
            }
        } else if (format.equals("html")) {
            result.append("<ul>\n");
            for (Station station : stations) {
                result.append("<li>").append(station.getName()).append(" (")
                        .append(station.getTracks()).append(")</li>\n");
            }
            result.append("</ul>\n");
        } else {
            throw new IllegalArgumentException("Неизвестный формат: " + format);
        }
        return result.toString();
    }
}
