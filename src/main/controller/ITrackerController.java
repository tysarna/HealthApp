package main.controller;

import java.io.IOException;
import main.view.IPage;
import main.view.ITrackerView;

/**
 * An interface for the controller of our HealthTracker program. Handles user input, and updates the
 * model and the view accordingly.
 */
public interface ITrackerController {

  /**
   * Assigns the controller a view object.
   */
  void setView(ITrackerView view);

  /**
   * Reads data from a CSV file into the program. Adds the data to the model.
   *
   * @param filePath the location of the CSV file from which to read, relative to
   *                 src.main.java.resources folder.
   * @throws IOException if there is an I/O error.
   */
  void readDataFromCSV(String filePath) throws IOException;

  /**
   * Writes health metrics data to a CSV file
   *
   * @param filePath path to the CSV file
   */
  void writeDataToCSV(String filePath);

  /**
   * Gets all metrics from the model. Assigns metric data to the view for visualization. Assigns
   * each metric-specific page the correct title and y-axis label based on the metric. Passes all
   * data to the homePage.
   */
  void passMetricToView();

  /**
   * Sets currentPage to the given IPage to keep track of what is being displayed. Calls on the view
   * to ensure that it updates with the currentPage.
   *
   * @param currentPage the IPage being displayed in the view.
   */
  void setCurrentPage(IPage currentPage);

  /**
   * Sets currentMetric based on currentPage. If currentPage is homePage, sets currentMetric to
   * null.
   *
   * @param name the name of currentPage by which currentMetric is determined.
   */
  void setCurrentMetric(String name);

  /**
   * Gets a String user entry and date from the view. Processes the data and passes it to the model
   * for storage. Takes the stored data from the model and updates the view. Catches exceptions
   * thrown from the model and directs view to display an error message.
   *
   * @param text  the data entry.
   * @param month the user-chosen month.
   * @param date  the user-chosen date.
   * @param hour  the user-chosen hour.
   * @param min   the user-chosen minute.
   */
  void addMetricEntry(String text, String month, String date, String hour, String min);

  /**
   * Calls readDataFromCSV to get initial data. Calls passMetricToView to pass all data from the
   * model to the view. Runs the program and calls view to initialize the view window.
   */
  void go();


}
