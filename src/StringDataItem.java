public abstract class StringDataItem extends DataItem {
    private String value;

    public StringDataItem(String v) {
        this.value = v;
    }

    @Override
    public String showString() {
        return value;
    }
}
