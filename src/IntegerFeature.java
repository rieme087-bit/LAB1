import java.util.ArrayList;

public class IntegerFeature extends Feature {
    private ArrayList<Integer> uniqueValues = new ArrayList<>();
    private int minValue = Integer.MAX_VALUE;
    private int maxValue = Integer.MIN_VALUE;

    public IntegerFeature(String name) {
        super(name);
    }

    public void addValue(int v) {
        if (!uniqueValues.contains(v)) {
            uniqueValues.add(v);
        }
        if (v < minValue) minValue = v;
        if (v > maxValue) maxValue = v;
    }

    @Override
    public void printSummary() {
        System.out.println("name: " + Fname);
        System.out.println("type: IntegerFeature");
        System.out.println("unique values: " + uniqueValues);
        System.out.println("low value: " + minValue);
        System.out.println("high value: " + maxValue);
    }
}