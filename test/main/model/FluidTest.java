package main.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

class FluidTest {

  /**
   * Tests the getDaily() function
   */
  @org.junit.jupiter.api.Test
  void getDaily() {
    Fluid test = new Fluid();
    test.addEntry(450.0, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(650.0, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(2));
    test.addEntry(650.0, LocalDateTime.now().minusDays(1).minusDays(2));
    assertEquals(1100.0, test.getDaily(1));
  }

  /**
   * Tests the getWeekly() function
   */
  @org.junit.jupiter.api.Test
  void getWeekly() {
    Fluid test = new Fluid();
    test.addEntry(700.0, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(1400.0, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(2));
    test.addEntry(650.0, LocalDateTime.now().minusWeeks(1).minusDays(8));
    assertEquals(300, test.getWeekly(1));
  }
}