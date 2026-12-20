package ocp.values.datetime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import org.junit.jupiter.api.Test;

class LocalDateExamplesTest {

    @Test
    void periodHasDateFieldsOnly() {
        assertEquals(Period.of(0, 2, 10), LocalDateExamples.daysAndMonths());
    }

    @Test
    void durationAddsToLocalTime() {
        assertEquals(LocalTime.of(11, 30),
                LocalDateExamples.addDuration(LocalTime.of(10, 0)));
    }

    @Test
    void invalidDateThrowsAtRuntime() {
        assertThrows(DateTimeException.class, () -> LocalDate.of(2026, 2, 29));
        assertThrows(DateTimeException.class, () -> LocalDate.of(2026, 2, 30));
    }
}
