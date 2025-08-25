package main.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * An interface to represent a point of data that contains both a data value and a time. A new
 * IDataPoint is created for every entry that a user adds to the program.
 *
 * @param <T> the type of data to be stored with the time.
 */
public interface IDataPoint<T> {

  /**
   * Returns the data value.
   *
   * @return the data value.
   */
  T getData();

  /**
   * Sets the data value.
   *
   * @param data the data value to be modified.
   */
  void setData(T data);

  /**
   * Gets the time of a data point.
   *
   * @return the LocalDateTime time.
   */
  LocalDateTime getTime();

  /**
   * Gets the date of a data point.
   *
   * @return the LocalDate.
   */
  LocalDate getDate();

  /**
   * Converts an IDataPoint to its String representation.
   *
   * @return the String representation of an IDataPoint.
   */
  String toString();

  /**
   * Check equality of Datapoint with another object.
   *
   * @param o the object to check against.
   * @return Boolean representing equality.
   */
  boolean equals(Object o);

}
