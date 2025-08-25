package main.controller;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import main.model.BloodSugar;
import main.model.Calories;
import main.model.Fluid;
import main.model.ITrackerModel;
import main.model.Sleep;
import main.model.Steps;

/**
 * Represents a mock version of a TrackerModel. Uses a StringBuilder to track the functionality of
 * each method and the data being accessed.
 */
public class TrackerModelMock implements ITrackerModel {
  private Fluid fluid;
  private Sleep sleep;
  private Calories calories;
  private BloodSugar sugar;
  private Steps steps;

  //StringBuilder that tracks functionality for each method
  private StringBuilder log;


  /**
   * Creates a mock TrackerModel using the given StringBuilder
   * @param log StringBuilder that logs all the data being accessed in each method and functionality
   */
  public TrackerModelMock(StringBuilder log){
    this.log = log;

    fluid = new Fluid();
    sleep = new Sleep();
    calories = new Calories();
    sugar = new BloodSugar();
    steps = new Steps();
  }

  /**
   * Adds the given fluid data and timestamp to the log
   * @param data user-inputted data representing fluid intake
   * @param time timestamp for the data
   */
  public void addFluidEntry(double data, LocalDateTime time){
    time = time.truncatedTo(ChronoUnit.MINUTES);
    log.append("Add to fluid array. Data: "+data+", Time: "+time+"\n");
  }

  /**
   * Adds the given sleep data and timestamp to the log
   * @param data user-inputted data representing hours of sleep
   * @param time timestamp for the data
   */
  public void addSleepEntry(double data, LocalDateTime time){
    time = time.truncatedTo(ChronoUnit.MINUTES);
    log.append("Add to sleep array. Data: "+data+", Time: "+time+"\n");
  }

  /**
   * Adds the given caloric data and timestamp to the log
   * @param data user-inputted data representing caloric intake
   * @param time timestamp for the data
   */
  public void addCalEntry(int data, LocalDateTime time){
    time = time.truncatedTo(ChronoUnit.MINUTES);
    log.append("Add to calories array. Data: "+data+", Time: "+time+"\n");
  }

  /**
   * Adds the given step data and timestamp to the log
   * @param data user-inputted data representing number of steps performed
   * @param time timestamp for the data
   */
  public void addStepEntry(int data, LocalDateTime time){
    time = time.truncatedTo(ChronoUnit.MINUTES);
    log.append("Add to step array. Data: "+data+", Time: "+time+"\n");
  }

  /**
   * Adds the given blood sugar data and timestamp to the log
   * @param data user-inputted data representing blood sugar number
   * @param time timestamp for the data
   */
  public void addSugarEntry(int data, LocalDateTime time){
    time = time.truncatedTo(ChronoUnit.MINUTES);
    log.append("Add to blood sugar array. Data: "+data+", Time: "+time+"\n");
  }

  /**
   * Gets the Fluid data from the model. For the mock model, this will simply confirm that the
   * controller is calling for the Fluid Metric
   * @return dummy Fluid object  
   */
  public Fluid getFluid(){
    log.append("Returning Fluid from model\n");
    return fluid;
  }

  /**
   * Gets the Sleep data from the model. For the mock model, this will simply confirm that the
   * controller is calling for the Sleep Metric
   * @return dummy Sleep object  
   */
  public Sleep getSleep(){
    log.append("Returning Sleep from model\n");
    return sleep;
  }

  /**
   * Gets the Calories data from the model. For the mock model, this will simply confirm that the
   * controller is calling for the Calories Metric
   * @return dummy Calories object  
   */
  public Calories getCalories() {
    log.append("Returning Calories from model\n");
    return calories;
  }

  /**
   * Gets the BloodSugar data from the model. For the mock model, this will simply confirm that the
   * controller is calling for the BloodSugar Metric
   * @return dummy BloodSugar object  
   */
  public BloodSugar getSugar() {
    log.append("Returning Blood Sugar from model\n");
    return sugar;
  }

  /**
   * Gets the Step data from the model. For the mock model, this will simply confirm that the
   * controller is calling for the Step Metric
   * @return dummy Step object  
   */
  public Steps getSteps() {
    log.append("Returning Steps from model\n");
    return steps;
  }

}
