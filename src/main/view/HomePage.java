package main.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import main.model.DataPoint;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.DateAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.time.Minute;
import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

/**
 * A class to represent the home page of our user interface. The home page receives all metric data
 * to display in a single chart.
 */
public class HomePage extends Page implements ActionListener {

  private final JCheckBox[] checkboxes;
  private final String[] metrics = {"Blood Sugar", "Calories", "Fluid", "Sleep", "Steps"};

  private final Color[] colors = {Color.RED, DARKORANGE, Color.CYAN, Color.BLUE, DARKGREEN};

  private final JPanel checkboxPanel;
  private final JPanel chartPanel;
  private final JPanel contentPanel;

  private ArrayList<DataPoint<Double>> sleepData;
  private ArrayList<DataPoint<Integer>> sugarData;
  private ArrayList<DataPoint<Integer>> stepData;
  private ArrayList<DataPoint<Integer>> calData;
  private ArrayList<DataPoint<Double>> fluidData;


  /**
   * Constructs a HomePage object. Creates checkboxes for each metric. Creates and adds the panels.
   */
  public HomePage() {
    super(); // set up the menu

    // create checkboxes
    checkboxes = new JCheckBox[metrics.length];
    for (int i = 0; i < metrics.length; i++) {
      checkboxes[i] = new JCheckBox(metrics[i]);
      checkboxes[i].setSelected(true);
      checkboxes[i].addActionListener(this);
    }

    //create panel for checkboxes
    checkboxPanel = new JPanel();
    checkboxPanel.setBackground(COLOR_SAGE);

    //add checkboxes to the panel
    for (int i = 0; i < metrics.length; i++) {
      checkboxPanel.add(checkboxes[i]);
    }

    // chart panel
    chartPanel = new JPanel(new BorderLayout());
    chartPanel.setBackground(COLOR_SAGE);

    // main panel
    contentPanel = new JPanel(new BorderLayout());
    contentPanel.setBackground(COLOR_SAGE);

    // add panels to the main one
    contentPanel.add(checkboxPanel, BorderLayout.SOUTH);
    contentPanel.add(chartPanel, BorderLayout.CENTER);

    // add to the page
    getPagePanel().add(contentPanel, BorderLayout.CENTER);
  }

  @Override
  public void populate(ArrayList<DataPoint<Double>> sleep, ArrayList<DataPoint<Integer>> steps,
      ArrayList<DataPoint<Integer>> sugar, ArrayList<DataPoint<Integer>> calories,
      ArrayList<DataPoint<Double>> fluid) {

    this.sleepData = sleep;
    this.stepData = steps;
    this.calData = calories;
    this.sugarData = sugar;
    this.fluidData = fluid;

    updateChart();
  }

  /**
   * Updates the dataset based on user changes and checkbox selection. Creates the chart. Sets chart
   * features, axes, design, etc.
   */
  private void updateChart() {
    // Create dataset for time series
    TimeSeriesCollection dataset = new TimeSeriesCollection();

    // Create all series upfront, but only add selected ones to the dataset
    TimeSeries[] allSeries = new TimeSeries[metrics.length];

    // Initialize all series
    for (int i = 0; i < metrics.length; i++) {
      allSeries[i] = new TimeSeries(metrics[i]);
    }

    // Populate Blood Sugar series
    if (checkboxes[0].isSelected() && sugarData != null) {
      for (DataPoint<Integer> point : sugarData) {
        RegularTimePeriod timePeriod = createTimePeriod(point.getTime());
        allSeries[0].add(timePeriod, point.getData());
      }
      dataset.addSeries(allSeries[0]);
    }

    // Populate Calories series
    if (checkboxes[1].isSelected() && calData != null) {
      for (DataPoint<Integer> point : calData) {
        RegularTimePeriod timePeriod = createTimePeriod(point.getTime());
        allSeries[1].add(timePeriod, point.getData());
      }
      dataset.addSeries(allSeries[1]);
    }

    // Populate Fluid series
    if (checkboxes[2].isSelected() && fluidData != null) {
      for (DataPoint<Double> point : fluidData) {
        RegularTimePeriod timePeriod = createTimePeriod(point.getTime());
        allSeries[2].add(timePeriod, point.getData());
      }
      dataset.addSeries(allSeries[2]);
    }

    // Populate Sleep series
    if (checkboxes[3].isSelected() && sleepData != null) {
      for (DataPoint<Double> point : sleepData) {
        RegularTimePeriod timePeriod = createTimePeriod(point.getTime());
        allSeries[3].add(timePeriod, point.getData());
      }
      dataset.addSeries(allSeries[3]);
    }

    // Populate Steps series
    if (checkboxes[4].isSelected() && stepData != null) {
      for (DataPoint<Integer> point : stepData) {
        RegularTimePeriod timePeriod = createTimePeriod(point.getTime());
        allSeries[4].add(timePeriod, point.getData());
      }
      dataset.addSeries(allSeries[4]);
    }

    // Create chart
    JFreeChart chart = ChartFactory.createTimeSeriesChart(
        "Health Metrics",  // title
        "Date & Time",     // x-axis label
        "Value",           // y-axis label
        dataset,           // data
        true,              // include legend
        true,              // tooltips
        false              // urls
    );

    // Get plot
    XYPlot plot = (XYPlot) chart.getPlot();
    plot.setBackgroundPaint(COLOR_SAGE);

    // Set up date axis with minute precision and more date labels
    DateAxis dateAxis = (DateAxis) plot.getDomainAxis();
    SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd HH:mm");
    dateAxis.setDateFormatOverride(dateFormat);

    // Increase the number of tick marks to show more dates
    dateAxis.setTickMarksVisible(true);
    dateAxis.setTickLabelsVisible(true);

    // Set auto tick unit selection to ensure appropriate tick spacing
    dateAxis.setAutoTickUnitSelection(true);

    // Rotate the tick labels to prevent overlap
    dateAxis.setVerticalTickLabels(true);

    // Set auto range to true to include all data points
    dateAxis.setAutoRange(true);

    // Create renderer that always uses our defined colors
    XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();

    // Set colors and line styles for all series
    for (int i = 0; i < dataset.getSeriesCount(); i++) {
      // Find the original index of this series in our metrics array
      String seriesKey = (String) dataset.getSeries(i).getKey();
      int originalIndex = -1;

      for (int j = 0; j < metrics.length; j++) {
        if (metrics[j].equals(seriesKey)) {
          originalIndex = j;
          break;
        }
      }

      if (originalIndex >= 0) {
        // Use the color from our colors array by original index
        renderer.setSeriesPaint(i, colors[originalIndex]);
        renderer.setSeriesStroke(i, new java.awt.BasicStroke(2.0f));
        renderer.setSeriesShapesVisible(i, true);
      }
    }

    plot.setRenderer(renderer);

    // Create and add the chart panel
    ChartPanel chartPanel = new ChartPanel(chart);

    // Update chart display
    this.chartPanel.removeAll();
    this.chartPanel.add(chartPanel, BorderLayout.CENTER);
    this.chartPanel.revalidate();
    this.chartPanel.repaint();
  }

  /**
   * Helper method to create time period with minute precision from LocalDateTime
   *
   * @param dateTime a LocalDateTime object.
   * @return a RegularTimePeriod object.
   */
  private RegularTimePeriod createTimePeriod(LocalDateTime dateTime) {
    return new Minute(
        dateTime.getMinute(),
        dateTime.getHour(),
        dateTime.getDayOfMonth(),
        dateTime.getMonthValue(),
        dateTime.getYear()
    );
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    updateChart(); // Update chart whenever any checkbox or button is clicked
  }

}
