package main.model;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

/**
 * A class to track blood sugar. Relies on user input. Extends Metric using Integer
 */
public class BloodSugar extends Metric<Integer> {

  /**
   * Calls superclass to construct object
   */
  public BloodSugar() {
    super();
  }

  /**
   * A static method to check whether a specific blood sugar value is in the expected range
   *
   * @param sugar the value to check
   * @return true (in-range) or false (out-of-range)
   */
  public static boolean inRange(int sugar) {
    return sugar <= 180 && sugar >= 80;
  }

  @Override
  public double getDaily(int day) {
    LocalDateTime now = LocalDateTime.now();
    now = now.minusDays(day);
    LocalDateTime startOfDay = now.with(LocalTime.MIN);
    LocalDateTime endOfDay = now.with(LocalTime.MAX);
    int num = 0;
    double sumNum = 0;
    for (int i = 0; i < this.getArray().size(); i++) {
      if (this.getArray().get(i).getTime().isAfter(startOfDay) && this.getArray().get(i).getTime()
          .isBefore(endOfDay)) {
        num++;
        sumNum += this.getArray().get(i).getData();
      }

    }
    return sumNum / num;
  }

  @Override
  public double getWeekly(int week) {
    LocalDateTime now = LocalDateTime.now();
    now = now.minusDays(7L * week);
    LocalDateTime startOfWeek = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        .withHour(0).withMinute(0).withSecond(0).withNano(0);
    LocalDateTime endOfWeek = now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).withHour(23)
        .withMinute(59).withSecond(59).withNano(999999999);
    int num = 0;
    double sumNum = 0;
    for (int i = 0; i < this.getArray().size(); i++) {
      if (this.getArray().get(i).getTime().isAfter(startOfWeek) && this.getArray().get(i).getTime()
          .isBefore(endOfWeek)) {
        num++;
        sumNum += this.getArray().get(i).getData();
      }

    }
    return sumNum / num;
  }

}
