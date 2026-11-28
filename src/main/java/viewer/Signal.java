package viewer;

import java.util.Random;

final class Signal {
    // Each array represents a separate triggered acquisition at 1 kHz.
    static double[] capture(int length, long seed) {
        var random = new Random(seed);
        double[] samples = new double[length];
        for (int i = 0; i < length; i++) {
            double pulse = i >= 12 && i < 18 ? 1.0 : 0.0;
            samples[i] = 1.0 + pulse + 0.08 * random.nextGaussian();
        }
        return samples;
    }

    static double[] movingAverage(double[] samples, int width) {
        if (width < 1 || width > samples.length) {
            throw new IllegalArgumentException("Window must fit the capture");
        }
        double[] result = new double[samples.length];
        double sum = 0;
        for (int i = 0; i < samples.length; i++) {
            sum += samples[i];
            if (i >= width) {
                sum -= samples[i - width];
            }
            result[i] = sum / Math.min(i + 1, width);
        }
        return result;
    }
}
