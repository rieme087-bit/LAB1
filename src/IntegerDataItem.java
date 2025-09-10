public abstract class IntegerDataItem extends DataItem {
    private int value;

    public IntegerDataItem(int v) {
        this.value = v;
    }

    @Override
    public String showString() {
        return Integer.toString(value);
    }
}
