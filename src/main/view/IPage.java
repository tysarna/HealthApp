package main.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import main.model.DataPoint;

/**
 * An interface for Page representing a visual page in the program window. An IPage is used to
 * create each of the different pages in the program, including a homepage and one metric page for
 * each metric.
 */
public interface IPage {

  /**
   * Gets the page's panel containing all of that page's visual elements
   *
   * @return a JPanel containing all the page's visual components
   */
  JPanel getPagePanel();

  /**
   * Gets the page's entry field where the user types in data
   *
   * @return a JTextField that takes in user input on the page
   */
  JTextField getEntryField();

  /**
   * Gets the user-inputted month from the month dropdown menu
   *
   * @return String representing a month
   */
  String getMonth();

  /**
   * Gets the user-inputted date from the date dropdown menu
   *
   * @return String representing a number date
   */
  String getDate();

  /**
   * Gets the user-inputted hour from the hour dropdown menu
   *
   * @return String representing the hour
   */
  String getHour();

  /**
   * Gets the user-inputted minute from the minute dropdown menu
   *
   * @return String representing the minute
   */
  String getMin();

  /**
   * Resets the month,date,hour,min dropdown menus to their default state of "--"
   */
  void resetDateTimeMenus();

  /**
   * Adds the given data and time to the page's data series, which is used to create the data chart
   *
   * @param data a Number representing the user's metric data
   * @param time a date and timestamp for the data, used to help chart the data
   */
  void addToDataSeries(Number data, LocalDateTime time);

  /**
   * Passes data related to a metric to the corresponding metric page. The data is then used to
   * create chart visualizations.
   *
   * @param array  an ArrayList containing the user's data and timestamps related to a metric
   * @param name   the name of the metric being represented
   * @param yLabel name of the metric and unit of measurement used. Also used as the YLabel for the
   *               chart visualization
   */
  void populate(ArrayList array, String name, String yLabel);

  /**
   * Passes all data for all metrics to the home page. The data is then used to create chart
   * visualizations.
   *
   * @param sleep    an ArrayList containing the user's sleep data and timestamps
   * @param steps    an ArrayList containing the user's step data and timestamps
   * @param sugar    an ArrayList containing the user's blood sugar data and timestamps
   * @param calories an ArrayList containing the user's calories consumed data and timestamps
   * @param fluid    an ArrayList containing the user's fluid intake data and timestamps
   */
  void populate(ArrayList<DataPoint<Double>> sleep, ArrayList<DataPoint<Integer>> steps,
      ArrayList<DataPoint<Integer>> sugar, ArrayList<DataPoint<Integer>> calories,
      ArrayList<DataPoint<Double>> fluid);

  /**
   * Gets the name of the page
   *
   * @return a String representing the name of the page
   */
  String getName();

  /**
   * Gets the 'Reset' button for a MetricPage
   *
   * @return a JButton representing the 'Reset' button
   */
  JButton getResetButton();

  /**
   * Gets the 'Add Entry' button for a MetricPage
   *
   * @return a JButton representing the 'Add Entry' button
   */
  JButton getAddButton();
}
