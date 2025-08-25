package main.model;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

class BloodSugarTest {

  @org.junit.jupiter.api.BeforeEach
  void setUp() {
    BloodSugar test = new BloodSugar();
    test.addEntry(120, LocalDateTime.now().with(LocalTime.MIN));
    test.addEntry(100, LocalDateTime.now().with(LocalTime.MIN).plusMinutes(1));
  }

  /**
   * Tests the inRange() function
   */
  @org.junit.jupiter.api.Test
  void inRange() {
    BloodSugar test = new BloodSugar();
    assertTrue(test.inRange(110));
    assertFalse(test.inRange(190));
  }


  /**
   * Tests the getDaily() function
   */
  @org.junit.jupiter.api.Test
  void getDaily() {
    BloodSugar test = new BloodSugar();
    test.addEntry(120, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(100, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(2));
    assertEquals(110, test.getDaily(1));
  }

  /**
   * Tests the getWeekly() function
   */
  @org.junit.jupiter.api.Test
  void getWeekly() {
    BloodSugar test = new BloodSugar();
    test.addEntry(120, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(100, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(2));
    test.addEntry(130, LocalDateTime.now().minusWeeks(1).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).with(LocalTime.MIN).minusMinutes(1));
    assertEquals(110, test.getWeekly(1));
  }
}