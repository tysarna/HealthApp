package main.model;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;

/**
 * An abstract generic class extended by each tracked health metric.
 *
 * @param <T> the data type to be stored in an ArrayList
 */
public abstract class Metric<T extends Number> implements IMetric<T> {

  // A new instance of Entry will create an ArrayList to which DataPoint objects are added
  private final ArrayList<DataPoint<T>> array;

  public Metric() {
    array = new ArrayList<DataPoint<T>>();
  }

  @Override
  public void addEntry(T data, LocalDateTime time) {
    if (data instanceof Integer && (Integer) data < 0
        || data instanceof Double && (Double) data < 0) {
      throw new IllegalArgumentException("Please enter a positive number.");
    }
    if (time.isAfter(LocalDateTime.now())) {
      throw new DateTimeException("Future time cannot be used");
    }
    DataPoint<T> point = new DataPoint<>(data, time);
    array.add(point);
  }

  @Override
  public void modifyEntry(T data, LocalDateTime time) {
    for (int i = 0; i < array.size(); i++) {
      if (array.get(i).getTime().equals(time)) {
        array.get(i).setData(data);
      }
    }
  }

  @Override
  public T getData(int index) {
    return array.get(index).getData();
  }

  @Override
  public void removeEntry(int index) {
    array.remove(index);
  }

  @Override
  public LocalDateTime getLastTime() {
    return array.getLast().getTime();
  }

  @Override
  public T getLastData() {
    return array.getLast().getData();
  }

  @Override
  public ArrayList<DataPoint<T>> getArray() {
    return array;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Metric<?> metric = (Metric<?>) o;
    return Objects.equals(array, metric.array);
  }

  @Override
  public String toString() {
    return "Metric{" +
        "array=" + array.toString() +
        '}';
  }
}
