package main.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class DataPointTest {

  /**
   * Tests the getData() function
   */
  @Test
  void getData() {
    DataPoint<Integer> point = new DataPoint<>(3, LocalDateTime.now());
    assertEquals(3, point.getData());
  }

  /**
   * Tests the setData() function
   */
  @Test
  void setData() {
    DataPoint<Integer> point = new DataPoint<>(3, LocalDateTime.now());
    point.setData(5);
    assertEquals(5, point.getData());
  }

  /**
   * Tests the getTime() function
   */
  @Test
  void getTime() {
    LocalDateTime present = LocalDateTime.now();
    DataPoint<Integer> point = new DataPoint<>(3, present);
    assertEquals(present, point.getTime());
  }

  /**
   * Tests the getDate() function
   */
  @Test
  void getDate() {
    LocalDateTime present = LocalDateTime.now();
    DataPoint<Integer> point = new DataPoint<>(3, present);
    assertEquals(present.toLocalDate(), point.getDate());
  }
}