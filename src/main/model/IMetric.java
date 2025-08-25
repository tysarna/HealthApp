package main.model;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * An interface that represents a metric to be tracked. Contains the methods for adding, modifying,
 * removing, and getting data. Data is stored in an ArrayList.
 *
 * @param <T> the type of data that should be stored (Integer, Double, etc.).
 */
public interface IMetric<T> {

  /**
   * Adds a data-time pair to the storage array.
   *
   * @param data the user's data to be added to the tracker.
   * @param time the user's preferred time to be associated with the data.
   */
  void addEntry(T data, LocalDateTime time);

  /**
   * Modifies an entry, based on the data and the time.
   *
   * @param data the data in the entry to be modified.
   * @param time the time of the entry to be modified.
   */
  void modifyEntry(T data, LocalDateTime time);

  /**
   * Retrieves data based on the index.
   *
   * @param index the index of the data-time pair to retrieve.
   * @return the data value only.
   */
  T getData(int index);

  /**
   * Removes an entry based on the index.
   *
   * @param index the index of the entry to remove.
   */
  void removeEntry(int index);

  /**
   * Gets the time of the most entry most recently added to the tracker.
   *
   * @return the LocalDateTime representation of the time most recently added.
   */
  LocalDateTime getLastTime();

  /**
   * Gets the data value of the entry most recently added to the tracker.
   *
   * @return the data value of the data most recently added.
   */
  T getLastData();

  ArrayList<DataPoint<T>> getArray();

  /**
   * Calculates the daily value of a metric.
   * Daily value may be the total or the average, depending on the metric.
   *
   * @param day which day for which to calculate the daily value
   * @return the daily value.
   */
  double getDaily(int day);

  /**
   * Calculates the weekly value of a metric.
   * Weekly may be the total or the average, depending on the metric.
   *
   * @param week which week for which to calculate the weekly value
   * @return the weekly value.
   */
  double getWeekly(int week);

  /**
   * Checks Equality
   *
   * @return Boolean representing Equality
   */
  @Override
  boolean equals(Object o);

  /**
   * Converts the object to a string
   *
   * @return String of the Object
   */
  @Override
  String toString();
}
