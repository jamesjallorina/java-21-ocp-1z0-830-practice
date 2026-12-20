package ocp.values.datetime;

import java.time.LocalDate;

public class LocalDateUtil {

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
}
