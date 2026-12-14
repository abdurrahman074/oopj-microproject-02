public class LengthConverter {
    public static final int METRE = 1;
    public static final int FOOT = 2;
    public static final int KILOMETRE = 3;
    public static final int MILE = 4;
    public static final int UNIT_COUNT = 4;

    private static final double METRES_PER_FOOT = 0.3048;
    private static final double METRES_PER_KILOMETRE = 1000.0;
    private static final double METRES_PER_MILE = 1609.344;

    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;
        }
        double metres = toMetres(value, fromUnit);
        return fromMetres(metres, toUnit);
    }

    public static double toMetres(double value, int unit) {
        switch (unit) {
            case FOOT:      return value * METRES_PER_FOOT;
            case KILOMETRE: return value * METRES_PER_KILOMETRE;
            case MILE:      return value * METRES_PER_MILE;
            default:        return value;
        }
    }

    public static double fromMetres(double metres, int unit) {
        switch (unit) {
            case FOOT:      return metres / METRES_PER_FOOT;
            case KILOMETRE: return metres / METRES_PER_KILOMETRE;
            case MILE:      return metres / METRES_PER_MILE;
            default:        return metres;
        }
    }

    public static String unitName(int unit) {
        switch (unit) {
            case FOOT:      return "Foot";
            case KILOMETRE: return "Kilometre";
            case MILE:      return "Mile";
            default:        return "Metre";
        }
    }

    public static String unitSymbol(int unit) {
        switch (unit) {
            case FOOT:      return "ft";
            case KILOMETRE: return "km";
            case MILE:      return "mile";
            default:        return "m";
        }
    }
}
