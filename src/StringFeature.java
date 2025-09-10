import java.util.ArrayList;

public class StringFeature extends Feature {
    private ArrayList<String> uniqueValues = new ArrayList<>();

    public StringFeature(String name) {
        super(name);
    }

    public void addValue(String v) {
        if (!uniqueValues.contains(v)) {
            uniqueValues.add(v);
        }
    }

    public boolean contains(String v) {
        return uniqueValues.contains(v);
    }

    public int indexOf(String v) {
        return uniqueValues.indexOf(v);
    }

    @Override
    public void printSummary() {
        System.out.println("name: " + Fname);
        System.out.println("type: StringFeature");
        System.out.println("unique values: " + uniqueValues);

        // Search for "XXX"
        String test1 = "XXX";
        System.out.println("Search \"" + test1 + "\": found? " + contains(test1) + ", index: " + indexOf(test1));

        // Search for last unique value
        if (!uniqueValues.isEmpty()) {
            String last = uniqueValues.get(uniqueValues.size() - 1);
            System.out.println("Search \"" + last + "\": found? " + contains(last) + ", index: " + indexOf(last));
        }
    }
}
