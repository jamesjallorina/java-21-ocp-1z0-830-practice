package ocp.values.datetime;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.ZoneId;

public class LocalDateUtil {

    private static final ZoneId DEFAULT_ZONE = ZoneId.of(Zones.ASIA_SINGAPORE);

    public static LocalDate addMonthThenDay(LocalDate start) {
        return start.plusMonths(1).plusDays(1);
    }

    public static LocalDate addMonthThenWeek(LocalDate start) {
        return start.plusMonths(1).plusWeeks(1);
    }

    public static LocalDate addYearThenMonth(LocalDate start) {
        return start.plusYears(1).plusMonths(1);
    }

    public static LocalDate addYearThenMonthThenWeekThenDay(LocalDate start) {
        return start.plusYears(1)
                .plusMonths(1)
                .plusWeeks(1)
                .plusDays(1);
    }

    public static int compare(LocalDate current, LocalDate other) {
        return current.compareTo(other);
    }

    public static LocalDate now() {
        return LocalDate.now(DEFAULT_ZONE);
    }

    public static LocalDate now(String zoneId) {
        return LocalDate.now(ZoneId.of(zoneId));
    }

    public static LocalDate now(String id, ZoneId fallback) {
        try{
            ZoneId zone = ZoneId.of(id);
            return LocalDate.now(zone);
        }catch(DateTimeException e){
            return LocalDate.now(fallback);
        }
    }
}
