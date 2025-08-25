package main.model;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;


/**
 * A class to track activity through steps. Relies on user input. Extends Metric using Integer
 */
public class Steps extends Metric<Integer> {

  /**
   * Calls superclass to construct object
   */
  public Steps() {
    super();
  }

  @Override
  public double getDaily(int day) {
    LocalDateTime now = LocalDateTime.now();
    now = now.minusDays(day);
    LocalDateTime startOfDay = now.with(LocalTime.MIN);
    LocalDateTime endOfDay = now.with(LocalTime.MAX);
    double sumNum = 0;
    for (int i = 0; i < this.getArray().size(); i++) {
      if (this.getArray().get(i).getTime().isAfter(startOfDay) && this.getArray().get(i).getTime()
          .isBefore(endOfDay)) {
        sumNum += this.getArray().get(i).getData();
      }

    }
    return sumNum;
  }

  @Override
  public double getWeekly(int week) {
    LocalDateTime now = LocalDateTime.now();
    now = now.minusDays(7L * week);
    LocalDateTime startOfWeek = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        .withHour(0).withMinute(0).withSecond(0).withNano(0);
    LocalDateTime endOfWeek = now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).withHour(23)
        .withMinute(59).withSecond(59).withNano(999999999);
    double sumNum = 0;
    for (int i = 0; i < this.getArray().size(); i++) {
      if (this.getArray().get(i).getTime().isAfter(startOfWeek) && this.getArray().get(i).getTime()
          .isBefore(endOfWeek)) {
        sumNum += this.getArray().get(i).getData();
      }

    }
    return sumNum / 7;
  }

}
