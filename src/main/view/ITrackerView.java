package main.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.JButton;

/**
 * An interface for the view of our program. Defines the methods required for displaying the GUI and
 * interacting with the user. Handles all user interface aspects, including updating charts,
 * displaying messages/warnings, and capturing user input.
 */
public interface ITrackerView {

  /**
   * Passes data and information to an IPage object for that IPage's visual display. Calls the
   * populate method for the given parameters.
   *
   * @param array  the data array that should be displayed on the chart on the IPage.
   * @param page   the IPage to which the array, name, and yLabel should be linked.
   * @param name   the name of the chart on the IPage.
   * @param yLabel the y-axis label of the chart on the IPage.
   */
  void passMetricToPage(ArrayList array, IPage page, String name, String yLabel);

  /**
   * Gets the IPage that shows calories data.
   *
   * @return the IPage representing calories.
   */
  IPage getCalPage();

  /**
   * Gets the IPage that shows fluid data.
   *
   * @return the IPage representing fluids.
   */
  IPage getFluidPage();

  /**
   * Gets the IPage that shows sleep data.
   *
   * @return the IPage representing sleep.
   */
  IPage getSleepPage();

  /**
   * Gets the IPage that shows the home page, with multiple metrics.
   *
   * @return the IPage representing the home page.
   */
  IPage getHomePage();

  /**
   * Gets the IPage that shows steps data.
   *
   * @return the IPage representing steps.
   */
  IPage getStepPage();

  /**
   * Gets the IPage that shows blood sugar data.
   *
   * @return the IPage representing blood sugar.
   */
  IPage getSugarPage();

  /**
   * Creates the overall user interface for the program. Creates the menu panel. Adds
   * actionListeners and keyListeners to buttons.
   */
  void createUI();

  /**
   * Sets the main window to visible.
   */
  void refreshPage();

  /**
   * Given a pressed button, reads its text to switch the currentPage field of the view. Calls the
   * controller to switch its own currentPage field. Calls the controller to update its
   * currentMetric.
   *
   * @param button the button that was pressed.
   */
  void switchButton(JButton button);

  /**
   * Places the current page on the window. Based on the pagePanel associated with the currentPage.
   */
  void showCurrentPage();

  /**
   * Passes user input to the controller, from the text field on the page. Resets the text field to
   * empty after the user enters the data.
   */
  void addUserData();

  /**
   * Adds entered data into the data series for the chart shown on the page. Updates the chart with
   * the new data in the data series.
   *
   * @param data the user's entered data.
   * @param time the time of the data entry.
   */
  void updateChart(Number data, LocalDateTime time);

  /**
   * Clears the entry text field of text.
   *
   * @param page the currentPage whose text field to clear.
   */
  void resetField(IPage page);

  /**
   * Creates a popup on the view with an error message.
   *
   * @param message the message to display.
   */
  void displayErrorMessage(String message);

  /**
   * Creates a popup on the view with a warning if a user's blood sugar is out of range.
   *
   * @param num     the blood sugar value.
   * @param inRange whether or not the value is in range.
   */
  void displaySugarMessage(Integer num, boolean inRange);

  /**
   * Creates a popup on the view with a success message for a successful operation.
   *
   * @param message the message to display.
   */
  void displaySuccessMessage(String message);

}
