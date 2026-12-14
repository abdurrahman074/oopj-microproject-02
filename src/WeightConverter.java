/**
 * WeightConverter - converts between kilogram, pound and gram.
 *
 * Every value is first changed into kilograms (the base unit), and then from
 * kilograms into the target unit.
 */
public class WeightConverter {

    // Unit codes used by the menu
    public static final int KILOGRAM = 1;
    public static final int POUND = 2;
    public static final int GRAM = 3;
    public static final int UNIT_COUNT = 3;

    // How many kilograms are in one of each unit (exact definitions)
    private static final double KILOGRAMS_PER_POUND = 0.45359237;
    private static final double KILOGRAMS_PER_GRAM = 0.001;

    /** Converts a weight from one unit to another. */
    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;                               // same unit: nothing to convert
        }
        double kilograms = toKilograms(value, fromUnit);
        return fromKilograms(kilograms, toUnit);
    }

    /** Changes a value in the given unit into kilograms. */
    public static double toKilograms(double value, int unit) {
        switch (unit) {
            case POUND: return value * KILOGRAMS_PER_POUND;
            case GRAM:  return value * KILOGRAMS_PER_GRAM;
            default:    return value;                   // already in kilograms
        }
    }

    /** Changes a value in kilograms into the given unit. */
    public static double fromKilograms(double kilograms, int unit) {
        switch (unit) {
            case POUND: return kilograms / KILOGRAMS_PER_POUND;
            case GRAM:  return kilograms / KILOGRAMS_PER_GRAM;
            default:    return kilograms;
        }
    }

    /** Full name of a unit, used in the menu. */
    public static String unitName(int unit) {
        switch (unit) {
            case POUND: return "Pound";
            case GRAM:  return "Gram";
            default:    return "Kilogram";
        }
    }

    /** Short symbol of a unit, used in the result line. */
    public static String unitSymbol(int unit) {
        switch (unit) {
            case POUND: return "lb";
            case GRAM:  return "g";
            default:    return "kg";
        }
    }
}
