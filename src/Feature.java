public abstract class Feature {
    protected String Fname;

    public String FeatureName(){
        return Fname;

    }
    protected Feature(){}

    public Feature(String n){
        this.Fname = n;

    }

    public abstract void printSummary();
}

