package main.model;

import java.time.LocalDateTime;

/**
 * A class that handles the model of our program. Responsible for storing and getting our metric
 * objects, as well as adding data to them. This class links directly to the ITrackerController
 * class.
 */
public class TrackerModel implements ITrackerModel {

  private Fluid fluid;
  private Sleep sleep;
  private Calories calories;
  private BloodSugar sugar;
  private Steps steps;

  /**
   * The constructor for TrackerModel. Creates new objects for each metric.
   */
  public TrackerModel() {
    fluid = new Fluid();
    sleep = new Sleep();
    calories = new Calories();
    sugar = new BloodSugar();
    steps = new Steps();
  }


  public void addFluidEntry(double data, LocalDateTime time) {
    fluid.addEntry(data, time);
  }

  public void addSleepEntry(double data, LocalDateTime time) {
    sleep.addEntry(data, time);
  }

  public void addCalEntry(int data, LocalDateTime time) {
    calories.addEntry(data, time);
  }

  public void addStepEntry(int data, LocalDateTime time) {
    steps.addEntry(data, time);
  }

  public void addSugarEntry(int data, LocalDateTime time) {
    sugar.addEntry(data, time);
  }

  public Fluid getFluid() {
    return fluid;
  }

  public Sleep getSleep() {
    return sleep;
  }

  public Calories getCalories() {
    return calories;
  }

  public BloodSugar getSugar() {
    return sugar;
  }

  public Steps getSteps() {
    return steps;
  }

}
