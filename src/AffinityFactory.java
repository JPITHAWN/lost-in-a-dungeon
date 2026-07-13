// Design Pattern: Factory
// Creates affinity Character instances from a menu digit string.
// Callers never reference concrete affinity classes directly.
public class AffinityFactory {

    // Returns the matching affinity template, or null for an invalid choice
    public static Character setAffinity(String choice) {
        return switch (choice) {
            case "1" -> new AffEARTHGROWLER();
            case "2" -> new AffBLAZEKIN();
            case "3" -> new AffSKYDWELLER();
            case "4" -> new AffAQUAMANCER();
            case "5" -> new AffLUMENATOR();
            case "6" -> new AffSHADOWLING();
            default  -> null;
        };
    }
}
