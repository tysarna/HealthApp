package main.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import org.junit.jupiter.api.Test;


class StepsTest {

  /**
   * Tests the getDaily() function
   */
  @Test
  void getDaily() {
    Steps test = new Steps();
    LocalDateTime present = LocalDateTime.now().minusDays(1);
    test.addEntry(500, present);
    assertEquals(500, test.getDaily(1));
    test.addEntry(700, present.with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(700, present.with(LocalTime.MIN).minusMinutes(1));
    assertEquals(1200, test.getDaily(1));
  }

  /**
   * Tests the getWeekly() function
   */
  @Test
  void getWeekly() {
    Steps test = new Steps();
    test.addEntry(70, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(3));
    test.addEntry(140, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(210, LocalDateTime.now().minusWeeks(1).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).plusMinutes(1));
    test.addEntry(30, LocalDateTime.now().minusWeeks(1).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).with(LocalTime.MIN).minusMinutes(1));
    assertEquals(60, test.getWeekly(1));
  }
}