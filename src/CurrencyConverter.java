public class CurrencyConverter {
    public static final int RUPEE = 1;
    public static final int DOLLAR = 2;
    public static final int EURO = 3;
    public static final int POUND = 4;
    public static final int UNIT_COUNT = 4;

    public static final double RUPEES_PER_DOLLAR = 85.00;
    public static final double RUPEES_PER_EURO = 92.00;
    public static final double RUPEES_PER_POUND = 108.00;

    public static double convert(double amount, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return amount;
        }
        double rupees = toRupees(amount, fromUnit);
        return fromRupees(rupees, toUnit);
    }

    public static double toRupees(double amount, int unit) {
        switch (unit) {
            case DOLLAR: return amount * RUPEES_PER_DOLLAR;
            case EURO:   return amount * RUPEES_PER_EURO;
            case POUND:  return amount * RUPEES_PER_POUND;
            default:     return amount;
        }
    }

    public static double fromRupees(double rupees, int unit) {
        switch (unit) {
            case DOLLAR: return rupees / RUPEES_PER_DOLLAR;
            case EURO:   return rupees / RUPEES_PER_EURO;
            case POUND:  return rupees / RUPEES_PER_POUND;
            default:     return rupees;
        }
    }

    public static String unitName(int unit) {
        switch (unit) {
            case DOLLAR: return "US Dollar";
            case EURO:   return "Euro";
            case POUND:  return "British Pound";
            default:     return "Indian Rupee";
        }
    }

    public static String unitSymbol(int unit) {
        switch (unit) {
            case DOLLAR: return "USD";
            case EURO:   return "EUR";
            case POUND:  return "GBP";
            default:     return "INR";
        }
    }
}
