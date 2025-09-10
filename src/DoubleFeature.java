import java.util.ArrayList;
import java.util.Collections;

public class DoubleFeature extends Feature {
    private ArrayList<Double> values = new ArrayList<>();

    public DoubleFeature(String name) {
        super(name);
    }

    public void addValue(double v) {
        values.add(v);
    }

    private double mean() {
        if (values.isEmpty()) return 0;
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.size();
    }

    private double median() {
        if (values.isEmpty()) return 0;
        ArrayList<Double> sorted = new ArrayList<>(values);
        Collections.sort(sorted);
        int mid = sorted.size() / 2;
        if (sorted.size() % 2 == 0) {
            return (sorted.get(mid - 1) + sorted.get(mid)) / 2.0;
        } else {
            return sorted.get(mid);
        }
    }

    private double stdDev() {
        if (values.isEmpty()) return 0;
        double m = mean();
        double sum = 0;
        for (double v : values) {
            sum += (v - m) * (v - m);
        }
        return Math.sqrt(sum / values.size());
    }

    @Override
    public void printSummary() {
        System.out.println("name: " + Fname);
        System.out.println("type: DoubleFeature");
        System.out.println("mean: " + mean());
        System.out.println("median: " + median());
        System.out.println("std dev: " + stdDev());
    }
}
