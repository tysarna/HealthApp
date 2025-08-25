package main.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import main.model.DataPoint;
import org.jfree.chart.ChartColor;

/**
 * A Page object represents a page in the view of the application.
 * Contains the base methods and layout of a Page.
 */
public abstract class Page extends JFrame implements IPage {

  //This panel is the Container that will hold all the page's elements
  //It will be used for swapping the pages on the window
  private JPanel pagePanel;

  //Our customized UI elements (RGB colors, borders, etc.)
  public static final Color COLOR_SAGE = new ChartColor(172, 192, 157);
  public static final Color COLOR_MOSS = new ChartColor(115, 138, 110);
  public static final Color DARKGREEN = new ChartColor(3,136,57);
  public static final Color PURPLE = new ChartColor(89,17,142);
  public static final Color DARKORANGE = new ChartColor(255,230,0);
  public static final Border BUTTON_BORDER = BorderFactory.createBevelBorder(0);

  /**
   * Constructs a new page with a menu. This page will be placed on top of a window(JFrame).
   */
  public Page() {
    pagePanel = new JPanel(new BorderLayout());
    pagePanel.setBackground(COLOR_SAGE);
  }

  /**
   * Returns the entire page as a JPanel to be displayed.
   *
   * @return a JPanel that contains all the page's elements.
   */
  public JPanel getPagePanel() {
    return pagePanel;
  }

  @Override
  public JTextField getEntryField() {
    return null;
  }

  @Override
  public String getMonth(){
    return "";
  }

  @Override
  public String getDate(){
    return "";
  }

  @Override
  public String getHour(){
    return "";
  }

  @Override
  public String getMin(){
    return "";
  }

  public void resetDateTimeMenus() {
  }

  @Override
  public void addToDataSeries(Number data, LocalDateTime time) {

  }

  @Override
  public void populate(ArrayList array, String name, String yLabel) {

  }

  @Override
  public void populate(ArrayList<DataPoint<Double>> sleep, ArrayList<DataPoint<Integer>> steps,
      ArrayList<DataPoint<Integer>> sugar, ArrayList<DataPoint<Integer>> calories,
      ArrayList<DataPoint<Double>> fluid) {

  }

  @Override
  public JButton getResetButton(){
    return null;
  }

  @Override
  public JButton getAddButton(){
    return null;
  }

}