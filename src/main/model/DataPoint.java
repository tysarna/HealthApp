package main.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;


/**
 * Generic class to create a data-time pair Used by Entry class and its children
 *
 * @param <T> the type of data
 */
public class DataPoint<T> implements IDataPoint<T> {

  // Fields: generic data type, and LocalDateTime object
  private T data;
  private final LocalDateTime time;

  /**
   * Create a DataPoint object with LocalDateTime
   *
   * @param newData user-inputted data value
   * @param newTime user-inputted LocalDateTime
   */
  public DataPoint(T newData, LocalDateTime newTime) {
    data = newData;
    time = newTime;
  }

  @Override
  public T getData() {
    return data;
  }

  @Override
  public void setData(T data) {
    this.data = data;
  }

  @Override
  public LocalDateTime getTime() {
    return time;
  }

  @Override
  public LocalDate getDate() {
    return time.toLocalDate();
  }

  @Override
  public String toString() {
    return "(" + data + ", " + time + ")";
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DataPoint<?> dataPoint = (DataPoint<?>) o;
    return Objects.equals(data, dataPoint.data) && Objects.equals(time,
        dataPoint.time);
  }

}
