public class WeightConverter {
    public static final int KILOGRAM = 1;
    public static final int POUND = 2;
    public static final int GRAM = 3;
    public static final int UNIT_COUNT = 3;

    private static final double KILOGRAMS_PER_POUND = 0.45359237;
    private static final double KILOGRAMS_PER_GRAM = 0.001;

    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;
        }
        double kilograms = toKilograms(value, fromUnit);
        return fromKilograms(kilograms, toUnit);
    }

    public static double toKilograms(double value, int unit) {
        switch (unit) {
            case POUND: return value * KILOGRAMS_PER_POUND;
            case GRAM:  return value * KILOGRAMS_PER_GRAM;
            default:    return value;
        }
    }

    public static double fromKilograms(double kilograms, int unit) {
        switch (unit) {
            case POUND: return kilograms / KILOGRAMS_PER_POUND;
            case GRAM:  return kilograms / KILOGRAMS_PER_GRAM;
            default:    return kilograms;
        }
    }

    public static String unitName(int unit) {
        switch (unit) {
            case POUND: return "Pound";
            case GRAM:  return "Gram";
            default:    return "Kilogram";
        }
    }

    public static String unitSymbol(int unit) {
        switch (unit) {
            case POUND: return "lb";
            case GRAM:  return "g";
            default:    return "kg";
        }
    }
}
