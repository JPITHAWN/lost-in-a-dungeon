// Enum of all six elemental affinities plus their damage-multiplier table.
// 1.2 = effective, 0.8 = not effective, 1.0 = neutral.
public enum AffinityLogic {
    EARTHGROWLER, // strong against BLAZEKIN and AQUAMANCER
    BLAZEKIN,     // strong against SKYDWELLER and SHADOWLING
    SKYDWELLER,   // strong against AQUAMANCER and LUMENATOR
    AQUAMANCER,   // strong against BLAZEKIN and LUMENATOR
    LUMENATOR,    // strong against SHADOWLING and EARTHGROWLER
    SHADOWLING;   // strong against EARTHGROWLER and SKYDWELLER

    // damageMultiplier[attacker.ordinal()][receiver.ordinal()]
    // Columns: Earth, Blaze, Sky, Aqua, Lumen, Shadow
    private static final double[][] damageMultiplier = {
        {1.0, 1.2, 1.0, 1.2, 0.8, 0.8}, // Earth
        {0.8, 1.0, 1.2, 0.8, 1.0, 1.2}, // Blaze
        {1.0, 0.8, 1.0, 1.2, 1.2, 0.8}, // Sky
        {0.8, 1.2, 0.8, 1.0, 1.2, 1.0}, // Aqua
        {1.2, 1.0, 0.8, 0.8, 1.0, 1.2}, // Lumen
        {1.2, 0.8, 1.2, 1.0, 0.8, 1.0}  // Shadow
    };

    public static double getMultiplier(AffinityLogic attacker, AffinityLogic receiver) {
        return damageMultiplier[attacker.ordinal()][receiver.ordinal()];
    }
}
