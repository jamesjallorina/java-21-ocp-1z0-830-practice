package ocp.values.datetime;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class LocalDateUtilTest {

    @Test
    void monthEndIsClampedBeforeDayIsAdded() {
        assertEquals(LocalDate.of(2026, 3, 1),
                LocalDateUtil.addMonthThenDay(LocalDate.of(2026, 1, 31)));
    }

    @Test
    void addMontThenDay() {
        LocalDate actual = LocalDateUtil.addMonthThenDay(LocalDate.of(2026, 1, 1));
        LocalDate expected = LocalDate.of(2026, 2, 2);
        assertEquals(expected, actual);
    }

    @Test
    void addMonthThenWeek() {
        LocalDate actual = LocalDateUtil.addMonthThenWeek(LocalDate.of(2026, 1, 1));
        LocalDate expected = LocalDate.of(2026, 2, 8);
        assertEquals(expected, actual);
    }

    @Test
    void addYearThenMonth() {
        LocalDate actual = LocalDateUtil.addYearThenMonth(LocalDate.of(2026, 1, 1));
        LocalDate expected = LocalDate.of(2027, 2, 1);
        assertEquals(expected, actual);
    }

    @Test
    void addYearThenMonthThenWeekThenDay() {
        LocalDate actual = LocalDateUtil.addYearThenMonthThenWeekThenDay(LocalDate.of(2026, 1, 1));
        LocalDate expected = LocalDate.of(2027, 2, 9);
        assertEquals(expected, actual);
    }
}
