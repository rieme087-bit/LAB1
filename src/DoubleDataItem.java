public abstract class DoubleDataItem extends DataItem {
    private double value;

    public DoubleDataItem(double v) {
        this.value = v;
    }

    @Override
    public String showString() {
        return Double.toString(value);
    }
}
