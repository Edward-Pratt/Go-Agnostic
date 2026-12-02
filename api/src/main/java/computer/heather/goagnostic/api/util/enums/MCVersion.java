package computer.heather.goagnostic.api.util.enums;

public enum MCVersion {
    //I really wish I didn't need the v, but this makes doing checks against it easier
    v1_7_10,
    v1_12,
    v1_16,
    v1_21;

    public String getCanonicalName() {
        //Might need more refining in future, but hopefully not
        return this.name().replace("v", "")
            .replace("_", ".");
    }

    @Override 
    public String toString() {
        return getCanonicalName();
    }

}
