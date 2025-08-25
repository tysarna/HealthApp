package main.model;

import java.time.LocalDateTime;

/**
 * Represents a Model for a Tracker: contains all the user's metrics data (blood sugar level, fluid
 * intake, sleep hours, number of steps taken, and caloric intake)
 * Contains methods to store data and access data.
 */
public interface ITrackerModel {

  /**
   * Adds the given data and time to the Fluid metric
   *
   * @param data user-inputted data representing fluid intake
   * @param time timestamp for the data
   */
  void addFluidEntry(double data, LocalDateTime time);

  /**
   * Adds the given data and time to the Sleep metric
   *
   * @param data user-inputted data representing hours of sleep
   * @param time timestamp for the data
   */
  void addSleepEntry(double data, LocalDateTime time);

  /**
   * Adds the given data and time to the Calories metric
   *
   * @param data user-inputted data representing caloric intake
   * @param time timestamp for the data
   */
  void addCalEntry(int data, LocalDateTime time);

  /**
   * Adds the given data and time to the Step metric
   *
   * @param data user-inputted data representing number of steps performed
   * @param time timestamp for the data
   */
  void addStepEntry(int data, LocalDateTime time);

  /**
   * Adds the given data and time to the Blood Sugar metric
   *
   * @param data user-inputted data representing blood sugar number
   * @param time timestamp for the data
   */
  void addSugarEntry(int data, LocalDateTime time);

  /**
   * Gets the Fluid metric
   *
   * @return Fluid object containing fluid intake information
   */
  Fluid getFluid();

  /**
   * Gets the Sleep metric
   *
   * @return Sleep object containing sleep information
   */
  Sleep getSleep();

  /**
   * Gets the Calories metric
   *
   * @return Calories object containing calories information
   */
  Calories getCalories();

  /**
   * Gets the BloodSugar metric
   *
   * @return BloodSugar object containing blood sugar information
   */
  BloodSugar getSugar();

  /**
   * Gets the Steps metric
   *
   * @return Steps object containing info about the user's number of steps taken
   */
  Steps getSteps();

}
