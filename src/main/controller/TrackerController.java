package main.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import main.model.BloodSugar;
import main.model.DataPoint;
import main.model.IMetric;
import main.model.ITrackerModel;
import main.view.IPage;
import main.view.ITrackerView;

/**
 * A controller for the HealthTracker program. Handles user input; updates the model and the view
 * accordingly. Tracks currentPage and currentMetric based upon user interaction with the view.
 * Contains instance variables for the model and view to which to connect.
 */
public class TrackerController implements ITrackerController {

  private ITrackerView view;
  private final ITrackerModel model;
  private IPage currentPage;
  private IMetric currentMetric;

  /**
   * Constructor for the TrackerController class.
   *
   * @param model the model that the controller must link with.
   */
  public TrackerController(ITrackerModel model) {
    this.model = model;
  }

  @Override
  public void setView(ITrackerView view) {
    this.view = view;
  }

  @Override
  public void readDataFromCSV(String filePath) throws IOException {
    // Open the file
    InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filePath);

    if(inputStream == null){
      view.displayErrorMessage("The input file could not be found: " + filePath);
      return;
    }

    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

    // Skip file header
    reader.readLine();

    // Read lines
    String line;
    while ((line = reader.readLine()) != null) {
      String[] values = line.split(",");

      try {

        // Need at least a date-time to proceed
        if (values.length < 1 || values[0].trim().isEmpty())
          continue;

        // Parse date-time (now expects full datetime format)
        String dateTimeStr = values[0];
        LocalDateTime dateTime;

        // Check if date has time component
        if (dateTimeStr.contains("T")) {
          dateTime = LocalDateTime.parse(dateTimeStr);
        } else {
          // Default to noon if only date is provided
          dateTime = LocalDateTime.parse(dateTimeStr + "T12:00:00");
        }

        // Process blood sugar if present
        if (values.length > 1 && !values[1].trim().isEmpty()) {
          try {
            int bloodSugarVal = Integer.parseInt(values[1]);
            model.addSugarEntry(bloodSugarVal, dateTime);
          } catch (NumberFormatException e) {
            view.displayErrorMessage("Error parsing blood sugar: " + values[1]);
          }
        }

        // Process calories if present
        if (values.length > 2 && !values[2].trim().isEmpty()) {
          try {
            int calories = Integer.parseInt(values[2]);
            model.addCalEntry(calories, dateTime);
          } catch (NumberFormatException e) {
            view.displayErrorMessage("Error parsing calories: " + values[2]);
          }
        }

        // Process fluid if present
        if (values.length > 3 && !values[3].trim().isEmpty()) {
          try {
            double fluidVal = Double.parseDouble(values[3]);
            model.addFluidEntry(fluidVal, dateTime);
          } catch (NumberFormatException e) {
            view.displayErrorMessage("Error parsing fluid: " + values[3]);
          }
        }

        // Process sleep if present
        if (values.length > 4 && !values[4].trim().isEmpty()) {
          try {
            double sleepVal = Double.parseDouble(values[4]);
            model.addSleepEntry(sleepVal, dateTime);
          } catch (NumberFormatException e) {
            view.displayErrorMessage("Error parsing sleep data: " + values[4]);
          }
        }

        // Process steps if present
        if (values.length > 5 && !values[5].trim().isEmpty()) {
          try {
            int stepsVal = Integer.parseInt(values[5]);
            model.addStepEntry(stepsVal, dateTime);
          } catch (NumberFormatException e) {
            view.displayErrorMessage("Error parsing steps: " + values[5]);
          }
        }

      } catch (NumberFormatException e) {
        view.displayErrorMessage("Error parsing line: " + line + ": " + e.getMessage());
      }
    }

    view.displaySuccessMessage("External data successfully read.");
    reader.close();
  }

  @Override
  public void writeDataToCSV(String filePath) {
    try {
      // Get file from resources folder for writing
      DateTimeFormatter time = DateTimeFormatter.ofPattern("dd-MM-yyyy HH-mm-ss");
      String fileName = filePath + "_" + time.format(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS)) + ".csv";
      File file = new File(fileName);
      FileWriter writer = new FileWriter(file);

      // Write header
      writer.write("DateTime,BloodSugar,Calories,Fluid,Sleep,Steps\n");

      // Collect all unique timestamps from all metrics
      Set<LocalDateTime> allTimestamps = new HashSet<>();
      for (DataPoint<Integer> point : model.getSugar().getArray()) {
        allTimestamps.add(point.getTime());
      }
      for (DataPoint<Integer> point : model.getCalories().getArray()) {
        allTimestamps.add(point.getTime());
      }
      for (DataPoint<Double> point : model.getFluid().getArray()) {
        allTimestamps.add(point.getTime());
      }
      for (DataPoint<Double> point : model.getSleep().getArray()) {
        allTimestamps.add(point.getTime());
      }
      for (DataPoint<Integer> point : model.getSteps().getArray()) {
        allTimestamps.add(point.getTime());
      }

      // Sort timestamps chronologically
      List<LocalDateTime> sortedTimestamps = new ArrayList<>(allTimestamps);
      Collections.sort(sortedTimestamps);

      // For each timestamp, write a line with available data
      for (LocalDateTime timestamp : sortedTimestamps) {
        StringBuilder line = new StringBuilder();

        // Add timestamp
        line.append(timestamp.toString()).append(",");

        // Add blood sugar if present
        for (DataPoint<Integer> point : model.getSugar().getArray()) {
          if (point.getTime().equals(timestamp)) {
            line.append(point.getData());
            break;
          }
        }
        line.append(",");

        // Add food name and calories if present
        for (DataPoint<Integer> point : model.getCalories().getArray()) {
          if (point.getTime().equals(timestamp)) {
            line.append(point.getData());
            break;
          }
        }
        line.append(",");

        // Add fluid if present
        for (DataPoint<Double> point : model.getFluid().getArray()) {
          if (point.getTime().equals(timestamp)) {
            line.append(point.getData());
            break;
          }
        }
        line.append(",");

        // Add sleep if present
        for (DataPoint<Double> point : model.getSleep().getArray()) {
          if (point.getTime().equals(timestamp)) {
            line.append(point.getData());
            break;
          }
        }
        line.append(",");

        // Add steps if present
        for (DataPoint<Integer> point : model.getSteps().getArray()) {
          if (point.getTime().equals(timestamp)) {
            line.append(point.getData());
            break;
          }
        }

        // Write the line
        writer.write(line + "\n");
      }

      writer.close();
      view.displaySuccessMessage("Data successfully written to " + fileName + "!");
    } catch (IOException e) {
      view.displayErrorMessage("Error writing CSV file: " + e.getMessage());
    }
  }

  @Override
  public void passMetricToView() {
    this.view.passMetricToPage(model.getFluid().getArray(), view.getFluidPage(), "Fluids",
        "Fluids (mL)");
    this.view.passMetricToPage(model.getSleep().getArray(), view.getSleepPage(), "Sleep",
        "Sleep (hours)");
    this.view.passMetricToPage(model.getCalories().getArray(), view.getCalPage(), "Calories",
        "Caloric Intake");
    this.view.passMetricToPage(model.getSugar().getArray(), view.getSugarPage(), "Blood Sugar",
        "Blood sugar (mg/dL)");
    this.view.passMetricToPage(model.getSteps().getArray(), view.getStepPage(), "Steps", "Steps");

    view.getHomePage().populate(model.getSleep().getArray(), model.getSteps().getArray(),
        model.getSugar().getArray(), model.getCalories().getArray(), model.getFluid().getArray());
  }

  @Override
  public void setCurrentPage(IPage currentPage) {
    this.currentPage = currentPage;
    view.showCurrentPage();
  }

  @Override
  public void setCurrentMetric(String name) {
    currentMetric = null;
    if (name.equalsIgnoreCase("Fluids")) {
      this.currentMetric = model.getFluid();
    }
    if (name.equalsIgnoreCase("Sleep")) {
      this.currentMetric = model.getSleep();
    }
    if (name.equalsIgnoreCase("Calories")) {
      this.currentMetric = model.getCalories();
    }
    if (name.equalsIgnoreCase("Blood Sugar")) {
      this.currentMetric = model.getSugar();
    }
    if (name.equalsIgnoreCase("Steps")) {
      this.currentMetric = model.getSteps();
    }
  }

  @Override
  public void addMetricEntry(String data, String month, String date, String hour, String min){
    try {
      LocalDateTime currentTime = LocalDateTime.now();
      if(month.equals("--") && date.equals("--") && hour.equals("--") && min.equals("--")){
        currentTime = LocalDateTime.now();
      }
      else if(month.equals("--") || date.equals("--") || hour.equals("--") || min.equals("--")){
        throw new IllegalArgumentException("Please input a valid date and time.");
      }
      else{
        Month newMonth = Month.valueOf(month.toUpperCase());
        int newDate = stringToInt(date);
        int newHour = stringToInt(hour);
        int newMin = stringToInt(min);

        currentTime = LocalDateTime.of(LocalDateTime.now().getYear(),newMonth, newDate, newHour, newMin);
      }

      if (currentPage.getName().equalsIgnoreCase("Fluids")) {
        double dataEntry = stringToDouble(data);
        model.addFluidEntry(dataEntry, currentTime);
      }
      if (currentPage.getName().equalsIgnoreCase("Sleep")) {
        double dataEntry = stringToDouble(data);
        model.addSleepEntry(dataEntry, currentTime);
      }
      if (currentPage.getName().equalsIgnoreCase("Calories")) {
        int dataEntry = stringToInt(data);
        model.addCalEntry(dataEntry, currentTime);
      }
      if (currentPage.getName().equalsIgnoreCase("Blood Sugar")) {
        int dataEntry = stringToInt(data);
        model.addSugarEntry(dataEntry, currentTime);
        view.displaySugarMessage(dataEntry, BloodSugar.inRange(dataEntry));
      }
      if (currentPage.getName().equalsIgnoreCase("Steps")) {
        int dataEntry = stringToInt(data);
        model.addStepEntry(dataEntry, currentTime);
      }

      view.updateChart((Number) currentMetric.getLastData(), currentMetric.getLastTime());

    } catch (NumberFormatException e) {
      if (data.equalsIgnoreCase("")) {
        return;
      }
      view.displayErrorMessage("Please enter a valid number.");
    } catch (IllegalArgumentException | DateTimeException e) {
      view.displayErrorMessage(e.getMessage());
    } catch (NullPointerException e) {
      view.displayErrorMessage("A null pointer exception has occurred. Please try again.");
    } catch (Exception e){
      view.displayErrorMessage("An error has occurred. Please try again or restart the program.");
    }
  }

  /**
   * A static method to convert a user's entry into a double.
   *
   * @param string the user's inputted data.
   * @return the data as a double.
   */
  private static double stringToDouble(String string) {
    return Double.parseDouble(string);
  }

  /**
   * A static method to convert a user's entry into an integer.
   *
   * @param string the user's inputted data.
   * @return the data as an integer.
   */
  private static int stringToInt(String string) {
    return Integer.parseInt(string);
  }

  @Override
  public void go() {
    try {
      this.readDataFromCSV("healthdata.csv");
      passMetricToView();
    } catch (IOException e) {
      view.displayErrorMessage(
          "Input data could not be read. \nPlease ensure your file is correctly formatted.");
    }
    view.showCurrentPage(); // Initializes the view window to show the current page
  }
}