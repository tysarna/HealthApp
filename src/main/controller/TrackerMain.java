package main.controller;

import java.io.IOException;
import main.model.ITrackerModel;
import main.model.TrackerModel;
import main.view.TrackerView;

/**
 * Our main class.
 * Creates and links a model, view, and controller.
 * Runs the program through the controller.
 */
public class TrackerMain {

  public static void main(String[] args) throws IOException {
    ITrackerModel model = new TrackerModel();
    ITrackerController controller = new TrackerController(model);
    new TrackerView(controller);
    controller.go();
  }
}
