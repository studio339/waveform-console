# Waveform console

JavaFX viewer for repeatable simulated device captures at 1 kHz. Choose 32 or 256 samples. Acquire takes the next capture. Apply changes the trailing moving average on the current capture. Cancel restores the applied width in the input. If a shorter capture cannot fit the applied width, the console displays the raw signal until the width fits again.

Open the project folder as a Maven project in IntelliJ IDEA with JDK 21. Run the Maven goals `compile javafx:run`. The screen is in `src/main/resources/viewer/viewer.fxml`.
