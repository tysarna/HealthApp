package main.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import javax.swing.JButton;
import main.model.ITrackerModel;
import main.view.IPage;
import main.view.ITrackerView;
import main.view.MetricPage;
import org.junit.jupiter.api.Test;

/**
 * Testing the functionality of the Controller using a mock Model and View.
 */
public class TrackerControllerTest{
  //out keeps track of the outputs from TrackerViewMock
  //log keeps track of the outputs from TrackerModelMock
  StringBuffer out = new StringBuffer();
  StringBuilder log = new StringBuilder();

  //Mock view does not have a GUI. Uses text output to a StringBuffer to test functionality.
  ITrackerModel model = new TrackerModelMock(log);
  TrackerController controller;
  ITrackerView view;

  //Pages for each Metric for testing
  IPage fluidPage = new MetricPage("Fluid");
  IPage sleepPage = new MetricPage("Sleep");
  IPage caloriesPage = new MetricPage("Calories");
  IPage sugarPage = new MetricPage("Blood Sugar");
  IPage stepPage = new MetricPage("Steps");


  {
    try {
      controller = new TrackerController(model);
      view = new TrackerViewMock(controller,out);

    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Testing that the go method calls the correct methods from model and view
   * Should read in data to model and display a home page on view
   */
  @Test
  public void testGo() {
    out.setLength(0);
    controller.go();
    assertEquals("Display Success Message: External data successfully read.\n"
        + "Gets Fluid page\n"
        + "Passing metric data to Fluids page.\n"
        + "Gets Sleep page\n"
        + "Passing metric data to Sleep page.\n"
        + "Gets Calorie page\n"
        + "Passing metric data to Calories page.\n"
        + "Gets Blood Sugar page\n"
        + "Passing metric data to Blood Sugar page.\n"
        + "Gets Step page\n"
        + "Passing metric data to Steps page.\n"
        + "Gets Home page\n"
        + "Showing Home page\n", out.toString());
  }

  /**
   * Testing that the method sets the current page based on the JButton that's being clicked
   */
  @Test
  public void testSetCurrentPage() {
    controller.go();
    out.setLength(0);

    //when a menu button is clicked, the current page is set to match the button clicked
    JButton button = new JButton("fluid intake");
    view.switchButton(button);
    controller.setCurrentPage(fluidPage);
    assertEquals("Clicked button: switch to fluid intake\n"
        + "Showing Fluids page\n", out.toString());
    out.setLength(0);

    //sleep page
    button.setText("sleep");
    view.switchButton(button);
    controller.setCurrentPage(sleepPage);
    assertEquals("Clicked button: switch to sleep\n"
            + "Showing Sleep page\n", out.toString());
    out.setLength(0);

    //blood sugar page
    button.setText("Blood sugar");
    view.switchButton(button);
    controller.setCurrentPage(sugarPage);
    assertEquals("Clicked button: switch to Blood sugar\n"
        + "Showing Blood Sugar page\n", out.toString());
    out.setLength(0);

    //step page
    button.setText("Steps");
    view.switchButton(button);
    controller.setCurrentPage(stepPage);
    assertEquals("Clicked button: switch to Steps\n"
        + "Showing Steps page\n", out.toString());
    out.setLength(0);

    //calories page
    button.setText("calories");
    view.switchButton(button);
    controller.setCurrentPage(caloriesPage);
    assertEquals("Clicked button: switch to calories\n"
        + "Showing Calories page\n", out.toString());

  }

  /**
   * Tests that the current metric field is being set correctly
   */
  @Test
  public void testSetCurrentMetric() {
    controller.go();
    log.setLength(0);
    controller.setCurrentMetric("Fluids");
    assertEquals("Returning Fluid from model\n", log.toString());
    log.setLength(0);
    controller.setCurrentMetric("Sleep");
    assertEquals("Returning Sleep from model\n", log.toString());
    log.setLength(0);
    controller.setCurrentMetric("Calories");
    assertEquals("Returning Calories from model\n", log.toString());
    log.setLength(0);
    controller.setCurrentMetric("Blood Sugar");
    assertEquals("Returning Blood Sugar from model\n", log.toString());
    log.setLength(0);
    controller.setCurrentMetric("Steps");
    assertEquals("Returning Steps from model\n", log.toString());

  }

  /**
   * Tests that data can be added for all the Metric classes. Also tests error handling for invalid
   * inputs for data and for time. Sleep also cannot have more than 1 input a day.
   */
  @Test
  public void testAddMetricEntry() {
    controller.go();
    log.setLength(0);
    out.setLength(0);

    //Test: adding data will update the chart in the view (it will also add the current time)
    //For the sake of testing, the time is cut off to Minutes
    IPage fluidPage = new MetricPage("Fluids");
    controller.setCurrentPage(fluidPage);
    controller.setCurrentMetric("Fluids");
    controller.addMetricEntry("36","--","--","--","--");
    LocalDateTime currTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    assertEquals("Returning Fluid from model\n"
        + "Add to fluid array. Data: 36.0, Time: "+currTime +"\n", log.toString());

    log.setLength(0);


    controller.setCurrentPage(sleepPage);
    controller.setCurrentMetric("Sleep");
    controller.addMetricEntry("8","--","--","--","--");
    currTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    assertEquals("Returning Sleep from model\n" +
        "Add to sleep array. Data: 8.0, Time: "+currTime +"\n", log.toString());

    log.setLength(0);

    controller.setCurrentPage(caloriesPage);
    controller.setCurrentMetric("Calories");
    controller.addMetricEntry("450","--","--","--","--");
    currTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    assertEquals("Returning Calories from model\n" +
        "Add to calories array. Data: 450, Time: "+currTime +"\n", log.toString());

    log.setLength(0);

    controller.setCurrentPage(sugarPage);
    controller.setCurrentMetric("Blood Sugar");
    controller.addMetricEntry("100","--","--","--","--");
    currTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    assertEquals("Returning Blood Sugar from model\n" +
        "Add to blood sugar array. Data: 100, Time: "+currTime +"\n"
        , log.toString());

    log.setLength(0);

    controller.setCurrentPage(stepPage);
    controller.setCurrentMetric("Steps");
    controller.addMetricEntry("1200","--","--","--","--");
    currTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    assertEquals("Returning Steps from model\n"  +
        "Add to step array. Data: 1200, Time: "+currTime +"\n", log.toString());

    //testing invalid user-inputs:
    //will display an error when input is: negative, an empty String, the wrong Number type
    controller.setCurrentPage(stepPage);
    controller.setCurrentMetric("Steps");

    //testing negative entry input
    out.setLength(0);
    controller.addMetricEntry("-40","--","--","--","--");
    assertEquals("Display error message\n", out.toString());

    //testing blank entry input
    out.setLength(0);
    controller.addMetricEntry("  ","--","--","--","--");
    assertEquals("Display error message\n", out.toString());

    //testing incorrect number format as an input
    out.setLength(0);
    controller.addMetricEntry("60.7","--","--","--","--");
    assertEquals("Display error message\n", out.toString());

    //testing incomplete date/time input
    out.setLength(0);
    controller.addMetricEntry("60","--","20","--","--");
    assertEquals("Display error message\n", out.toString());

    //testing incomplete date/time input
    out.setLength(0);
    controller.addMetricEntry("60","JULY","--","--","--");
    assertEquals("Display error message\n", out.toString());

    //adding a second sleep input in the same day will cause an error message
    controller.setCurrentPage(sleepPage);
    controller.setCurrentMetric("Sleep");
    out.setLength(0);
    controller.addMetricEntry("10","--","--","--","--");
    assertEquals("Display error message\n", out.toString());

  }

  /**
   * Testing that data from the model is being passed to controller to the view
   */
  @Test
  public void testPassMetricToView(){
    controller.go();
    log.setLength(0);
    out.setLength(0);
    controller.passMetricToView();
    assertEquals("Returning Fluid from model\n"
        + "Returning Sleep from model\n"
        + "Returning Calories from model\n"
        + "Returning Blood Sugar from model\n"
        + "Returning Steps from model\n"
        + "Returning Sleep from model\n"
        + "Returning Steps from model\n"
        + "Returning Blood Sugar from model\n"
        + "Returning Calories from model\n"
        + "Returning Fluid from model\n", log.toString());
  }

  /**
   * Tests that the data is being read in and stored to the correct Metric in the model
   */
  @Test
  public void testReadDataFromCSV() {
    controller.go();
    out.setLength(0);
    log.setLength(0);
    try {
      controller.readDataFromCSV("main/resources/healthdataMock.csv");
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    assertEquals("Add to blood sugar array. Data: 110, Time: 2025-04-01T08:30\n"
        + "Add to calories array. Data: 380, Time: 2025-04-01T08:30\n"
        + "Add to fluid array. Data: 250.0, Time: 2025-04-01T08:30\n"
        + "Add to sleep array. Data: 7.0, Time: 2025-04-01T08:30\n"
        + "Add to step array. Data: 1250, Time: 2025-04-01T08:30\n"
        + "Add to blood sugar array. Data: 105, Time: 2025-04-01T18:15\n"
        + "Add to calories array. Data: 520, Time: 2025-04-01T18:15\n"
        + "Add to fluid array. Data: 350.0, Time: 2025-04-01T18:15\n"
        + "Add to step array. Data: 5800, Time: 2025-04-01T18:15\n", log.toString());
  }

  /**
   * Tests that the data is being pulled from the correct Metric classes to write to file.
   * View should display a success message after data is written.
   */
  @Test
  public void testWriteDataToCSV(){
    controller.go();
    log.setLength(0);
    out.setLength(0);

    controller.writeDataToCSV("WriteDataMock");
    assertEquals("Returning Blood Sugar from model\n"
        + "Returning Calories from model\n"
        + "Returning Fluid from model\n"
        + "Returning Sleep from model\n"
        + "Returning Steps from model\n",log.toString());
    assertTrue(out.toString().contains("Display Success Message: Data successfully written to WriteDataMock"));
  }
}
