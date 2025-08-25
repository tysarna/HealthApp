package main.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;


class SleepTest {

  /**
   * Tests the addEntry() function
   */
  @Test
  void addEntry() {
    Sleep test = new Sleep();
    LocalDateTime present = LocalDateTime.now();
    test.addEntry(8.0, present.minusMinutes(5));
    assertThrows(DateTimeException.class, () -> test.addEntry(8.0, present));
    assertEquals(8.0, test.getLastData());
    assertEquals(present.minusMinutes(5), test.getLastTime());

  }

  /**
   * Tests the getDaily() function
   */
  @Test
  void getDaily() {
    Sleep test = new Sleep();
    LocalDateTime present = LocalDateTime.now();
    test.addEntry(8.0, present.minusDays(1).with(LocalTime.MIN).plusMinutes(5));
    test.addEntry(6.0, present.minusDays(1).with(LocalTime.MIN).minusMinutes(1));
    assertEquals(8.0, test.getDaily(1));
  }

  /**
   * Tests the getWeekly() function
   */
  @Test
  void getWeekly() {
    Sleep test = new Sleep();
    LocalDateTime present = LocalDateTime.now();
    test.addEntry(7.0, present.minusWeeks(1).with(LocalTime.MIN).plusMinutes(5));
    test.addEntry(9.0, present.minusWeeks(1).minusDays(8));
    assertEquals(1.0, test.getWeekly(1));
  }
}