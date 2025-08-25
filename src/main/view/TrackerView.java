package main.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.Border;
import main.controller.ITrackerController;
import org.jfree.chart.ChartColor;

/**
 * The view of the Health Tracker. Implements the ITrackerView interface and provides a Swing-based
 * user interface for the Health Tracker. Displays the results of user input to the user.
 */
public class TrackerView implements ITrackerView, KeyListener {

  public static final int WIDTH = 1200;
  public static final int HEIGHT = 700;
  private JFrame window;
  private final ITrackerController controller;
  private JPanel menuPanel;

  // Our customized UI elements (RGB colors, borders, etc.)
  public static final Color COLOR_SAGE = new ChartColor(172, 192, 157);
  public static final Color COLOR_MOSS = new ChartColor(115, 138, 110);
  public static final Border BUTTON_BORDER = BorderFactory.createBevelBorder(0);

  // Define fields for every distinct page we'll need
  private final HomePage homePage = new HomePage(); // homePage is initialized out of the constructor
  private final MetricPage sleepPage;
  private final MetricPage fluidPage;
  private final MetricPage sugarPage;
  private final MetricPage calPage;
  private final MetricPage stepPage;

  private IPage currentPage = homePage; // Initialize currentPage to homePage

  /**
   * Constructs a TrackerView object. The object takes in an ITrackerController object as input to
   * connect with the controller. The constructor initializes all the additional pages required in
   * the view. Calls createUI to set up the basic user interface.
   *
   * @param controller the ITrackerController object with which the view should connect.
   */
  public TrackerView(ITrackerController controller) {
    this.controller = controller;
    this.controller.setView(this);

    sleepPage = new MetricPage("Sleep");
    fluidPage = new MetricPage("Fluids");
    sugarPage = new MetricPage("Sugar");
    calPage = new MetricPage("Calories");
    stepPage = new MetricPage("Steps");

    createUI();

    window.setVisible(true);
  }

  @Override
  public IPage getCalPage() {
    return calPage;
  }

  @Override
  public IPage getFluidPage() {
    return fluidPage;
  }

  @Override
  public IPage getSleepPage() {
    return sleepPage;
  }

  @Override
  public IPage getHomePage() {
    return homePage;
  }

  @Override
  public IPage getStepPage() {
    return stepPage;
  }

  @Override
  public IPage getSugarPage() {
    return sugarPage;
  }

  @Override
  public void passMetricToPage(ArrayList array, IPage page, String name, String yLabel) {
    page.populate(array, name, yLabel);
  }

  @Override
  public void createUI() {
    window = new JFrame("Health Tracker");
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    window.setSize(WIDTH, HEIGHT);

    //creating the main menu(on the left)
    menuPanel = new JPanel();
    menuPanel.setLayout(new GridLayout(0, 1));
    menuPanel.setBackground(COLOR_MOSS);

    //Add Home Button
    JButton homeButton = new JButton("Home");
    homeButton.setBorder(BUTTON_BORDER);
    homeButton.setForeground(Color.WHITE);
    homeButton.addActionListener(_ -> switchButton(homeButton));
    homeButton.setBackground(COLOR_MOSS);
    menuPanel.add(homeButton);

    //Add Step Button
    JButton stepButton = new JButton("Steps");
    stepButton.setBorder(BUTTON_BORDER);
    stepButton.setForeground(Color.WHITE);
    stepButton.addActionListener(_ -> switchButton(stepButton));
    stepPage.getAddButton().addActionListener(_ -> addUserData());
    stepPage.getResetButton().addActionListener(_ -> resetField(stepPage));
    stepPage.getEntryField().addKeyListener(this);
    stepButton.setBackground(COLOR_MOSS);
    menuPanel.add(stepButton);

    //Add Blood Sugar Button
    JButton sugarButton = new JButton("Blood Sugar");
    sugarButton.setBorder(BUTTON_BORDER);
    sugarButton.setForeground(Color.WHITE);
    sugarButton.addActionListener(_ -> switchButton(sugarButton));
    sugarPage.getAddButton().addActionListener(_ -> addUserData());
    sugarPage.getResetButton().addActionListener(_ -> resetField(sugarPage));
    sugarPage.getEntryField().addKeyListener(this);
    sugarButton.setBackground(COLOR_MOSS);
    menuPanel.add(sugarButton);

    //Add Fluid Button
    JButton fluidButton = new JButton("Fluid Intake");
    fluidButton.setBorder(BUTTON_BORDER);
    fluidButton.setForeground(Color.WHITE);
    fluidButton.addActionListener(_ -> switchButton(fluidButton));
    fluidPage.getAddButton().addActionListener(_ -> addUserData());
    fluidPage.getResetButton().addActionListener(_ -> resetField(fluidPage));
    fluidPage.getEntryField().addKeyListener(this);
    fluidButton.setBackground(COLOR_MOSS);
    menuPanel.add(fluidButton);

    //Add Sleep Button
    JButton sleepButton = new JButton("Sleep");
    sleepButton.setBorder(BUTTON_BORDER);
    sleepButton.setForeground(Color.WHITE);
    sleepButton.addActionListener(_ -> switchButton(sleepButton));
    sleepPage.getAddButton().addActionListener(_ -> addUserData());
    sleepPage.getResetButton().addActionListener(_ -> resetField(sleepPage));
    sleepPage.getEntryField().addKeyListener(this);
    sleepButton.setBackground(COLOR_MOSS);
    menuPanel.add(sleepButton);

    //Add Calories Button
    JButton calorieButton = new JButton("Calories");
    calorieButton.setBorder(BUTTON_BORDER);
    calorieButton.setForeground(Color.WHITE);
    calorieButton.addActionListener(_ -> switchButton(calorieButton));
    calPage.getAddButton().addActionListener(_ -> addUserData());
    calPage.getResetButton().addActionListener(_ -> resetField(calPage));
    calPage.getEntryField().addKeyListener(this);
    calorieButton.setBackground(COLOR_MOSS);
    menuPanel.add(calorieButton);

    // Add write-data button
    JButton writeButton = new JButton("Write data...");
    writeButton.setBorder(BUTTON_BORDER);
    writeButton.setForeground(Color.WHITE);
    writeButton.addActionListener(_ -> controller.writeDataToCSV("HealthDataOutput"));
    writeButton.setBackground(COLOR_MOSS);
    menuPanel.add(writeButton);
  }

  @Override
  public void refreshPage() {
    window.setVisible(true);
  }

  @Override
  public void showCurrentPage() {
    currentPage.getPagePanel().add(menuPanel, BorderLayout.LINE_START);
    window.setContentPane(currentPage.getPagePanel());
    refreshPage();
  }

  @Override
  public void switchButton(JButton button) {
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
    controller.setCurrentPage(this.currentPage);
    controller.setCurrentMetric(currentPage.getName());
  }

  @Override
  public void addUserData() {
    controller.addMetricEntry(currentPage.getEntryField().getText(), currentPage.getMonth(),
        currentPage.getDate(), currentPage.getHour(), currentPage.getMin());
    resetField(currentPage);
    currentPage.resetDateTimeMenus();
  }

  @Override
  public void updateChart(Number data, LocalDateTime time) {
    currentPage.addToDataSeries(data, time);
  }

  @Override
  public void resetField(IPage page) {
    page.getEntryField().setText("");
    page.resetDateTimeMenus();
  }

  @Override
  public void displayErrorMessage(String message) {
    JOptionPane.showMessageDialog(window, message, "Error", JOptionPane.ERROR_MESSAGE);
  }

  @Override
  public void displaySugarMessage(Integer num, boolean inRange) {
    if (!inRange && num < 80) {
      JOptionPane.showMessageDialog(window, "Your blood sugar is low.", "Warning",
          JOptionPane.WARNING_MESSAGE);
    } else if (!inRange && num > 180) {
      JOptionPane.showMessageDialog(window, "Your blood sugar is high.", "Warning",
          JOptionPane.WARNING_MESSAGE);
    }
  }

  @Override
  public void displaySuccessMessage(String message){
    JOptionPane.showMessageDialog(window, message, "Success", JOptionPane.INFORMATION_MESSAGE);
  }

  @Override
  public void keyTyped(KeyEvent e) {

  }

  @Override
  public void keyPressed(KeyEvent e) {

  }

  @Override
  public void keyReleased(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
      addUserData();
    }
  }
}
