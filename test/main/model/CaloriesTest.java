package main.model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CaloriesTest {

  @BeforeEach
  void setUp() {
    Calories test = new Calories();
    test.addEntry(450, LocalDateTime.now().with(LocalTime.MIN));
    test.addEntry(650, LocalDateTime.now().with(LocalTime.MIN).plusMinutes(1));
  }

  /**
   * Tests the getDaily() function
   */
  @Test
  void getDaily() {
    Calories test = new Calories();
    test.addEntry(450, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(650, LocalDateTime.now().minusDays(1).with(LocalTime.MIN).plusMinutes(2));
    test.addEntry(650, LocalDateTime.now().minusDays(1).minusDays(2));
    assertEquals(1100, test.getDaily(1));
  }


  /**
   * Tests the getWeekly() function
   */
  @Test
  void getWeekly() {
    Calories test = new Calories();
    test.addEntry(700, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(1));
    test.addEntry(1400, LocalDateTime.now().minusWeeks(1).with(LocalTime.MIN).plusMinutes(2));
    test.addEntry(650, LocalDateTime.now().minusWeeks(1).minusDays(8));
    assertEquals(300, test.getWeekly(1));
  }
}