package main.model;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * A class to track sleep data. Relies on user input. Extends Metric using Double class
 */
public class Sleep extends Metric<Double> {

  /**
   * Calls superclass to construct object
   */
  public Sleep() {
    super();
  }

  @Override
  public void addEntry(Double data, LocalDateTime time) {
    for (int i = 0; i < getArray().size(); i++) {
      if (time.truncatedTo(ChronoUnit.DAYS)
          .equals(getArray().get(i).getTime().truncatedTo(ChronoUnit.DAYS))) {
        throw new DateTimeException("Sleep data may be added once per day.");
      }
    }
    super.addEntry(data, time);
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


