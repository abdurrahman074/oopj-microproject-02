/**
 * LengthConverter - converts between metre, foot, kilometre and mile.
 *
 * Every value is first changed into metres (the base unit), and then from
 * metres into the target unit. This way only one factor is needed per unit.
 */
public class LengthConverter {

    // Unit codes used by the menu
    public static final int METRE = 1;
    public static final int FOOT = 2;
    public static final int KILOMETRE = 3;
    public static final int MILE = 4;
    public static final int UNIT_COUNT = 4;

    // How many metres are in one of each unit (exact international definitions)
    private static final double METRES_PER_FOOT = 0.3048;
    private static final double METRES_PER_KILOMETRE = 1000.0;
    private static final double METRES_PER_MILE = 1609.344;

    /** Converts a length from one unit to another. */
    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;                               // same unit: nothing to convert
        }
        double metres = toMetres(value, fromUnit);
        return fromMetres(metres, toUnit);
    }

    /** Changes a value in the given unit into metres. */
    public static double toMetres(double value, int unit) {
        switch (unit) {
            case FOOT:      return value * METRES_PER_FOOT;
            case KILOMETRE: return value * METRES_PER_KILOMETRE;
            case MILE:      return value * METRES_PER_MILE;
            default:        return value;               // already in metres
        }
    }

    /** Changes a value in metres into the given unit. */
    public static double fromMetres(double metres, int unit) {
        switch (unit) {
            case FOOT:      return metres / METRES_PER_FOOT;
            case KILOMETRE: return metres / METRES_PER_KILOMETRE;
            case MILE:      return metres / METRES_PER_MILE;
            default:        return metres;
        }
    }

    /** Full name of a unit, used in the menu. */
    public static String unitName(int unit) {
        switch (unit) {
            case FOOT:      return "Foot";
            case KILOMETRE: return "Kilometre";
            case MILE:      return "Mile";
            default:        return "Metre";
        }
    }

    /** Short symbol of a unit, used in the result line. */
    public static String unitSymbol(int unit) {
        switch (unit) {
            case FOOT:      return "ft";
            case KILOMETRE: return "km";
            case MILE:      return "mile";
            default:        return "m";
        }
    }
}
