package main.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import main.model.DataPoint;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.DateAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.chart.ui.RectangleInsets;
import org.jfree.data.time.Millisecond;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;
import org.jfree.data.xy.XYDataset;

/**
 * A MetricPage represents a page of the program that displays the user's metric data on a chart.
 * Each metric is represented on its own metric page. The user can also input new data and a
 * timestamp on the MetricPage.
 */
public class MetricPage extends Page {

  private ArrayList<DataPoint<Double>> arrayData;
  public static final int NUMBER_OF_DIGITS = 5;

  //Array of months and days used for dropdown menus
  public static final String[] MONTHS = {"--", "January", "February", "March", "April", "May",
      "June",
      "July", "August", "September", "October", "November", "December"};
  public final String[] ALL_DATES;
  public final String[] HOURS;
  public final String[] MINUTES;
  private String[] dates;

  //used to create the data chart
  private final TimeSeries dataSeries;
  private final TimeSeriesCollection dataset;

  //used to track data
  private final JTextField entryField;
  private ChartPanel chartPanel; //panel on chart
  private JComboBox<String> monthMenu; //month dropdown
  private JComboBox<String> dateMenu; //date dropdown
  private JComboBox<String> hourMenu; //hour dropdown
  private JComboBox<String> minMenu; //minute dropdown
  private final JPanel inputPanel; //panel containing input options/buttons
  private final JButton addButton;
  private final JButton resetButton;

  //name of the Metric
  private String name;
  private String yLabel;

  @Override
  public String getName() {
    return name;
  }

  @Override
  public void populate(ArrayList array, String name, String yLabel) {
    this.name = name;
    this.yLabel = yLabel;
    this.arrayData = array;

    //set up months for Month,Date selection
    dates = ALL_DATES;

    getPagePanel().add(inputPanel, BorderLayout.NORTH);

    //creating a TimeSeriesChart in a Chart Panel
    this.createChartPanel();

    //dropdown menu for month input
    JLabel monthLabel = new JLabel("Month:");
    inputPanel.add(monthLabel);
    monthMenu = new JComboBox<String>(MONTHS);

    inputPanel.add(monthMenu);

    //dropdown menu for date input
    JLabel dateLabel = new JLabel("Date:");
    inputPanel.add(dateLabel);
    dateMenu = new JComboBox<String>(dates);

    inputPanel.add(dateMenu);

    //dropdown menu for hour input
    JLabel hourLabel = new JLabel("Hour:");
    inputPanel.add(hourLabel);
    hourMenu = new JComboBox<String>(HOURS);

    inputPanel.add(hourMenu);

    //dropdown menu for minute menu
    JLabel minLabel = new JLabel("Minute:");
    inputPanel.add(minLabel);
    minMenu = new JComboBox<String>(MINUTES);

    inputPanel.add(minMenu);
  }


  /**
   * Creates a MetricPage for the given metric.
   *
   * @param name the name of the metric being represented on this MetricPage
   */
  public MetricPage(String name) {
    super();

    //set up the dates and hours for user-input date/time
    ALL_DATES = new String[32];
    ALL_DATES[0] = "--";
    for (int i = 1; i <= 31; i++) {
      ALL_DATES[i] = i + "";
    }
    HOURS = new String[25];
    HOURS[0] = "--";
    for (int i = 1; i <= 24; i++) {
      HOURS[i] = i + "";
    }
    MINUTES = new String[61];
    MINUTES[0] = "--";
    for (int i = 1; i <= 60; i++) {
      MINUTES[i] = (i - 1) + "";
    }

    dataset = new TimeSeriesCollection();
    dataSeries = new TimeSeries(name);
    dataset.addSeries(dataSeries);

    this.name = name;
    JLabel title = new JLabel("Symptom Tracker");
    getPagePanel().add(title, BorderLayout.NORTH);

    //button panel
    inputPanel = new JPanel();
    inputPanel.setLayout(new FlowLayout());
    inputPanel.setBackground(COLOR_SAGE);

    //input text field
    entryField = new JTextField("0.0", NUMBER_OF_DIGITS);
    entryField.setBackground(Color.WHITE);
    inputPanel.add(entryField);

    //Add Entry Button
    addButton = new JButton("Add " + name + " Entry");

    inputPanel.add(addButton);

    //Add Reset Button
    resetButton = new JButton("Reset");

    inputPanel.add(resetButton);
  }

  /**
   * Creates a JPanel to display the chart visualization for the metric.
   */
  private void createChartPanel() {
    XYDataset dataset = createTimeDataset();
    JFreeChart metricChart = createTimeChart(dataset);
    chartPanel = new ChartPanel(metricChart, false);
    chartPanel.setPreferredSize(new java.awt.Dimension(500, 270));
    chartPanel.setMouseZoomable(true, false);
    getPagePanel().add(chartPanel, BorderLayout.CENTER);
  }

  /**
   * Creates a TimeSeriesChart that shows the user's metric data with timestamps. Will show as a
   * line chart with Y-axis as the metric data and X-axis as the time.
   *
   * @param dataset the user's data with timestamps
   * @return a JFreeChart representing the line chart displaying the given data
   */
  private JFreeChart createTimeChart(XYDataset dataset) {

    JFreeChart chart = ChartFactory.createTimeSeriesChart(
        name,               // title
        "Time",             // x-axis label
        yLabel,             // y-axis label
        dataset,            // data
        true,               // create a legend
        true,               // create tooltips
        false               // do not generate URLs
    );

    chart.setBackgroundPaint(Color.white);
    XYPlot plot = chart.getXYPlot();

    //set up visual colors and datapoint visuals
    plot.setBackgroundPaint(COLOR_SAGE);
    plot.setDomainGridlinePaint(Color.white);
    plot.setRangeGridlinePaint(Color.white);
    plot.setAxisOffset(new RectangleInsets(5.0, 5.0, 5.0, 5.0));
    plot.setDomainCrosshairVisible(true);
    plot.setRangeCrosshairVisible(true);

    XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
    plot.setRenderer(renderer);
    Shape shape = new Ellipse2D.Double(-5, -5, 10, 10);
    renderer.setSeriesShape(0, shape);
    renderer.setSeriesShapesVisible(0, true);

    DateAxis axis = (DateAxis) plot.getDomainAxis();
    axis.setDateFormatOverride(new SimpleDateFormat("MMM dd h:mm a"));
    return chart;
  }

  /**
   * Creates the dataset used by the TimeSeriesChart to show the user's metric data
   *
   * @return the dataset with the user's metric data and timestamps
   */
  private XYDataset createTimeDataset() {
    for (DataPoint<Double> entry : arrayData) {
      dataSeries.add(convertToMilli(entry.getTime()), entry.getData());
    }
    return dataset;
  }

  /**
   * Helps convert a LocalDateTime date into a Minute object for JFree chart creation. Contains
   * dayofweek, month, date, hour, min, timezone, year, and millisecond
   *
   * @param date the given LocalDateTime being converted
   * @return a Millisecond representing the same given time in a Millisecond format
   */
  private static Millisecond convertToMilli(LocalDateTime date) {
    Instant i = date.atZone(ZoneId.systemDefault()).toInstant();
    java.util.Date javaDate = Date.from(i);
    return new Millisecond(javaDate);
  }

  @Override
  public JButton getAddButton() {
    return addButton;
  }

  @Override
  public JTextField getEntryField() {
    return entryField;
  }

  @Override
  public JButton getResetButton() {
    return resetButton;
  }

  @Override
  public String getMonth() {
    return monthMenu.getSelectedItem().toString();
  }

  @Override
  public String getDate() {
    return dateMenu.getSelectedItem().toString();
  }

  @Override
  public String getHour() {
    return hourMenu.getSelectedItem().toString();
  }

  @Override
  public String getMin() {
    return minMenu.getSelectedItem().toString();
  }

  @Override
  public void resetDateTimeMenus() {
    monthMenu.setSelectedIndex(0);
    dateMenu.setSelectedIndex(0);
    hourMenu.setSelectedIndex(0);
    minMenu.setSelectedIndex(0);
  }

  @Override
  public void addToDataSeries(Number data, LocalDateTime time) {
    dataSeries.add(convertToMilli(time), data);
  }
}
