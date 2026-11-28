package viewer;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ChoiceBox;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ViewerController {
    @FXML private LineChart<Number, Number> chart;
    @FXML private ChoiceBox<Integer> length;
    @FXML private TextField width;
    @FXML private Label error;
    @FXML private Label status;
    private int appliedWidth = 9;
    private long seed = 42;

    @FXML private void initialize() {
        length.getItems().setAll(256, 32);
        length.setValue(256);
        error.managedProperty().bind(error.visibleProperty());
        error.setVisible(false);
        length.setOnAction(event -> {
            cancel();
            render();
        });
        render();
    }

    @FXML private void nextCapture() {
        seed++;
        render();
    }

    @FXML private void apply() {
        int limit = length.getValue();
        try {
            int value = Integer.parseInt(width.getText().trim());
            if (value >= 1 && value <= limit) {
                appliedWidth = value;
                cancel();
                render();
                return;
            }
        } catch (NumberFormatException ignored) {
            // Invalid integers use the same feedback as widths outside the capture.
        }
        error.setText("Enter a whole number between 1 and " + limit + " samples.");
        error.setVisible(true);
    }

    @FXML private void cancel() {
        width.setText(Integer.toString(appliedWidth));
        error.setVisible(false);
    }

    private void render() {
        double[] raw = Signal.capture(length.getValue(), seed);
        chart.getData().clear();
        chart.getData().add(series("Raw", raw));
        if (appliedWidth > raw.length) {
            status.setText("Raw only. The " + appliedWidth + "-sample average exceeds this "
                    + raw.length + "-sample capture.");
            return;
        }
        var filtered = Signal.movingAverage(raw, appliedWidth);
        chart.getData().add(series("Average", filtered));
        status.setText("Applied average: " + appliedWidth + " samples");
    }

    private XYChart.Series<Number, Number> series(String name, double[] values) {
        var trace = new XYChart.Series<Number, Number>();
        trace.setName(name);
        for (int i = 0; i < values.length; i++) {
            trace.getData().add(new XYChart.Data<>(i, values[i]));
        }
        return trace;
    }
}
