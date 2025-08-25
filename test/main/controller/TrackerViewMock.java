package main.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Objects;
import javax.swing.JButton;
import main.view.IPage;
import main.view.ITrackerView;
import main.view.MetricPage;
import main.view.Page;

/**
 * Represents a mock version of a TrackerView that appends relevant String descriptions to a log
 * instead of using a GUI. Uses a StringBuilder log to track the functionality of each method and
 * the data being passed in from the Controller.
 */
public class TrackerViewMock implements ITrackerView {

  //Tracks the String descriptions and data being passed to each method
  private final Appendable out;
  TrackerController controller;

  // Define fields for every distinct page we'll need
  private Page homePage = new MetricPage("Home");
  private MetricPage sleepPage;
  private MetricPage fluidPage;
  private MetricPage sugarPage;
  private MetricPage calPage;
  private MetricPage stepPage;

  private IPage currentPage = homePage; // initialize current page to homepage


  /**
   * Creates a TrackerViewMock that takes in the Controller and an Appendable source
   *
   * @param controller the TrackerController that we are testing for functionality
   * @param out        an Appendable where we append our data and String descriptions to
   * @throws IOException if Appendable out is null
   */
  public TrackerViewMock(TrackerController controller, Appendable out) throws IOException {
    this.out = Objects.requireNonNull(out, "Appendable can't be null");
    this.controller = controller;
    this.controller.setView(this);

    sleepPage = new MetricPage("Sleep");
    fluidPage = new MetricPage("Fluids");
    sugarPage = new MetricPage("Sugar");
    calPage = new MetricPage("Calories");
    stepPage = new MetricPage("Steps");

    createUI();
    controller.passMetricToView();
  }

  /**
   * Gets the Calorie Page and appends relevant String description.
   *
   * @return Calorie MetricPage
   */
  public MetricPage getCalPage() {
    try {
      out.append("Gets Calorie page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return calPage;
  }

  /**
   * Gets the Fluid Page and appends relevant String description.
   *
   * @return Fluid MetricPage
   */
  public MetricPage getFluidPage() {
    try {
      out.append("Gets Fluid page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return fluidPage;
  }

  /**
   * Gets the Sleep Page and appends relevant String description.
   *
   * @return Sleep MetricPage
   */
  public MetricPage getSleepPage() {
    try {
      out.append("Gets Sleep page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return sleepPage;
  }

  /**
   * Gets the Home Page and appends relevant String description.
   *
   * @return Home MetricPage
   */
  public Page getHomePage() {
    try {
      out.append("Gets Home page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return homePage;
  }

  /**
   * Gets the Step Page and appends relevant String description.
   *
   * @return Step MetricPage
   */
  public MetricPage getStepPage() {
    try {
      out.append("Gets Step page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return stepPage;
  }

  /**
   * Gets the Blood Sugar Page and appends relevant String description.
   *
   * @return Blood Sugar MetricPage
   */
  public MetricPage getSugarPage() {
    try {
      out.append("Gets Blood Sugar page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return sugarPage;
  }

  /**
   * Passes data and information to an IPage object to be passed to the correct MetricPage
   *
   * @param array  the data array that should be displayed on the chart on the IPage.
   * @param page   the IPage to which the array, name, and yLabel should be linked.
   * @param name   the name of the chart on the IPage.
   * @param yLabel the y-axis label of the chart on the IPage.
   */
  public void passMetricToPage(ArrayList array, IPage page, String name, String yLabel) {
    try {
      out.append("Passing metric data to " + name + " page.\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    page.populate(array, name, yLabel);
  }

  /**
   * Appends relevant String description related to creating the UI of the Page
   */
  public void createUI() {
    try {
      out.append("Created UI\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Appends relevant String description related to refreshing the UI elements on the Page
   */
  public void refreshPage() {
    try {
      out.append("Refresh page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Given a pressed button, reads its text to switch the currentPage field of the view. Calls the
   * controller to switch its own currentPage field. Calls the controller to update its
   * currentMetric. Appends relevant String description related to which button was pressed.
   *
   * @param button the button that was pressed.
   */
  @Override
  public void switchButton(JButton button) {
    try {
      out.append("Clicked button: switch to " + button.getText() + "\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    String selection = button.getText();
    if (selection.equalsIgnoreCase("home")) {
      currentPage = homePage;
    }
    if (selection.equalsIgnoreCase("sleep")) {
      currentPage = sleepPage;
    }
    if (selection.equalsIgnoreCase("Blood sugar")) {
      currentPage = sugarPage;
    }
    if (selection.equalsIgnoreCase("calories")) {
      currentPage = calPage;
    }
    if (selection.equalsIgnoreCase("Steps")) {
      currentPage = stepPage;
    }
    if (selection.equalsIgnoreCase("fluid intake")) {
      currentPage = fluidPage;
    }

  }

  /**
   * Appends relevant String description related to the current page being displayed
   */
  public void showCurrentPage() {
    try {
      out.append("Showing " + currentPage.getName() + " page\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Passes user input to the controller, from the text field on the page. Resets the text field to
   * empty after the user enters the data.
   */
  public void addUserData() {
    controller.addMetricEntry(currentPage.getEntryField().getText(), "--", "--", "--", "--");

  }

  /**
   * Appends relevant String description related to clearing the entry text field of text.
   *
   * @param page the currentPage whose text field to clear.
   */
  @Override
  public void resetField(IPage page) {
    try {
      out.append("Reset field\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Appends relevant String description related displaying an error message.
   *
   * @param message the message to display.
   */
  @Override
  public void displayErrorMessage(String message) {
    try {
      out.append("Display error message\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Displays warning if user's blood sugar level is too high or too low
   *
   * @param num     the blood sugar value.
   * @param inRange whether or not the value is in range.
   */
  @Override
  public void displaySugarMessage(Integer num, boolean inRange) {
    try {
      if (!inRange && num < 80) {
        out.append("Display warning: Your blood sugar is low.\n");
      } else if (!inRange && num > 130) {
        out.append("Display warning: Your blood sugar is high.\n");
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

  }

  /**
   * Displays a success message using the given message
   *
   * @param message the message to display.
   */
  @Override
  public void displaySuccessMessage(String message) {
    try {
      out.append("Display Success Message: " + message + "\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

  }

  /**
   * Displays the given user-inputted data along with the time.
   *
   * @param data the user's entered data.
   * @param time the time of the data entry.
   */
  public void updateChart(Number data, LocalDateTime time) {
    try {
      time = time.truncatedTo(ChronoUnit.MINUTES);
      out.append("Updating chart. Data: " + data + ", Time: " + time + "\n");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

}
