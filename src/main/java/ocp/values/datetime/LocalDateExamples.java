package ocp.values.datetime;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

/**
 * Exam area: handling date, time, text, numeric and boolean values.
 * Topic: java.time basics (LocalDate, LocalTime, Period, Duration).
 * Exam traps are noted in comments.
 */
public class LocalDateExamples {

    static Period daysAndMonths() {
        return Period.of(0, 2, 10);
    }

    static LocalTime addDuration(LocalTime start) {
        return start.plus(Duration.ofMinutes(90));
    }

    public static void main(String[] args) {
        LocalDate jan31 = LocalDate.of(2026, 1, 31);
        System.out.println(LocalDateUtil.addMonthThenDay(jan31));           // 2026-03-01
        System.out.println(daysAndMonths());                  // P2M10D
        System.out.println(addDuration(LocalTime.of(10, 0))); // 11:30

        // TRAP: LocalDate.of(2026, 2, 30) compiles but throws DateTimeException at runtime.
        // TRAP: months are 1-based in java.time (unlike the old Calendar class).
    }
}
