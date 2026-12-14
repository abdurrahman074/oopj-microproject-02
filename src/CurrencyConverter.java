/**
 * CurrencyConverter - converts between Indian Rupee, US Dollar, Euro and
 * British Pound using FIXED exchange rates (not live market rates).
 *
 * Every amount is first changed into rupees (the base currency), and then from
 * rupees into the target currency. The answer is shown with 2 decimal places,
 * because money is counted in paise / cents.
 */
public class CurrencyConverter {

    // Currency codes used by the menu
    public static final int RUPEE = 1;
    public static final int DOLLAR = 2;
    public static final int EURO = 3;
    public static final int POUND = 4;
    public static final int UNIT_COUNT = 4;

    // Fixed rates: how many rupees one unit of each currency is worth
    public static final double RUPEES_PER_DOLLAR = 85.00;
    public static final double RUPEES_PER_EURO = 92.00;
    public static final double RUPEES_PER_POUND = 108.00;

    /** Converts an amount from one currency to another. */
    public static double convert(double amount, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return amount;                               // same unit: nothing to convert
        }
        double rupees = toRupees(amount, fromUnit);
        return fromRupees(rupees, toUnit);
    }

    /** Changes an amount in the given currency into rupees. */
    public static double toRupees(double amount, int unit) {
        switch (unit) {
            case DOLLAR: return amount * RUPEES_PER_DOLLAR;
            case EURO:   return amount * RUPEES_PER_EURO;
            case POUND:  return amount * RUPEES_PER_POUND;
            default:     return amount;                 // already in rupees
        }
    }

    /** Changes an amount in rupees into the given currency. */
    public static double fromRupees(double rupees, int unit) {
        switch (unit) {
            case DOLLAR: return rupees / RUPEES_PER_DOLLAR;
            case EURO:   return rupees / RUPEES_PER_EURO;
            case POUND:  return rupees / RUPEES_PER_POUND;
            default:     return rupees;
        }
    }

    /** Full name of a currency, used in the menu. */
    public static String unitName(int unit) {
        switch (unit) {
            case DOLLAR: return "US Dollar";
            case EURO:   return "Euro";
            case POUND:  return "British Pound";
            default:     return "Indian Rupee";
        }
    }

    /** Three-letter currency code, used in the result line. */
    public static String unitSymbol(int unit) {
        switch (unit) {
            case DOLLAR: return "USD";
            case EURO:   return "EUR";
            case POUND:  return "GBP";
            default:     return "INR";
        }
    }
}
