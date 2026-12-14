import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Unit Converter Suite - OOP with Java (1BCS302) Micro-Project, Statement 1.
 *
 * Menu-driven console program that converts values between units in four
 * categories: length (m/ft/km/mile), weight (kg/lb/g), temperature (C/F/K)
 * and currency (INR/USD/EUR/GBP at fixed rates). The user picks a category,
 * the unit to convert FROM and the unit to convert TO, enters a value and
 * gets the result. The menu repeats until the user chooses Exit.
 *
 * Compile and run (from the repository folder):
 *   javac -d out src/*.java
 *   java -cp out Main
 */
public class Main {

    // Category codes used by the main menu
    public static final int LENGTH = 1;
    public static final int WEIGHT = 2;
    public static final int TEMPERATURE = 3;
    public static final int CURRENCY = 4;

    // Largest value the user may enter, so every answer stays exact to the decimals shown
    public static final double MAX_VALUE = 100_000.0;

    private static final Scanner SC = new Scanner(System.in);
    private static int conversionCount = 0;   // how many conversions were done in this run

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("              UNIT CONVERTER SUITE");
        System.out.println("     Length | Weight | Temperature | Currency");
        System.out.println("==================================================");

        int choice;
        do {                                       // menu repeats until the user exits
            printMainMenu();
            choice = (int) readWholeNumber("Enter your choice: ", 0, 4);   // long -> int cast
            switch (choice) {
                case LENGTH:
                case WEIGHT:
                case TEMPERATURE:
                case CURRENCY:
                    runConverter(choice);
                    break;
                default:
                    System.out.println();
                    System.out.println("Total conversions done: " + conversionCount);
                    System.out.println("Thank you for using Unit Converter Suite!");
            }
        } while (choice != 0);
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("------------------ MAIN MENU ------------------");
        System.out.println("  1. Length       (m, ft, km, mile)");
        System.out.println("  2. Weight       (kg, lb, g)");
        System.out.println("  3. Temperature  (C, F, K)");
        System.out.println("  4. Currency     (INR, USD, EUR, GBP)");
        System.out.println("  0. Exit");
        System.out.println("-----------------------------------------------");
    }

    /** Asks for the two units and the value, then prints the converted result. */
    private static void runConverter(int category) {
        int count = unitCount(category);

        System.out.println();
        System.out.println("--- " + categoryName(category).toUpperCase() + " CONVERSION ---");
        for (int unit = 1; unit <= count; unit++) {
            System.out.println("  " + unit + ". " + unitName(category, unit)
                    + " (" + unitLabel(category, unit) + ")");
        }
        if (category == CURRENCY) {
            System.out.println("  Fixed rates: 1 USD = " + format(CurrencyConverter.RUPEES_PER_DOLLAR, 2)
                    + " INR, 1 EUR = " + format(CurrencyConverter.RUPEES_PER_EURO, 2)
                    + " INR, 1 GBP = " + format(CurrencyConverter.RUPEES_PER_POUND, 2) + " INR");
        }

        int fromUnit = (int) readWholeNumber("Convert FROM (1-" + count + "): ", 1, count);
        int toUnit = (int) readWholeNumber("Convert TO   (1-" + count + "): ", 1, count);

        String belowMinimumNote = (category == TEMPERATURE)
                ? "Below absolute zero."
                : "Negative values are not allowed.";
        double value = readDecimal("Enter value in " + unitLabel(category, fromUnit) + ": ",
                minimumValue(category, fromUnit), MAX_VALUE, belowMinimumNote);

        double result = convert(category, value, fromUnit, toUnit);
        conversionCount++;

        int places = decimalPlaces(category);
        System.out.println();
        System.out.println("  RESULT: " + showInput(value) + " " + unitLabel(category, fromUnit)
                + "  =  " + format(result, places) + " " + unitLabel(category, toUnit));
        if (fromUnit == toUnit) {
            System.out.println("  (Same unit chosen for FROM and TO, so the value does not change.)");
        }
        System.out.println("  Conversions done so far: " + conversionCount);
    }

    // ---------- small helper methods that pick the right converter class ----------

    private static String categoryName(int category) {
        switch (category) {
            case LENGTH:      return "Length";
            case WEIGHT:      return "Weight";
            case TEMPERATURE: return "Temperature";
            default:          return "Currency";
        }
    }

    private static int unitCount(int category) {
        switch (category) {
            case LENGTH:      return LengthConverter.UNIT_COUNT;
            case WEIGHT:      return WeightConverter.UNIT_COUNT;
            case TEMPERATURE: return TemperatureConverter.UNIT_COUNT;
            default:          return CurrencyConverter.UNIT_COUNT;
        }
    }

    private static String unitName(int category, int unit) {
        switch (category) {
            case LENGTH:      return LengthConverter.unitName(unit);
            case WEIGHT:      return WeightConverter.unitName(unit);
            case TEMPERATURE: return TemperatureConverter.unitName(unit);
            default:          return CurrencyConverter.unitName(unit);
        }
    }

    private static String unitLabel(int category, int unit) {
        switch (category) {
            case LENGTH:      return LengthConverter.unitSymbol(unit);
            case WEIGHT:      return WeightConverter.unitSymbol(unit);
            case TEMPERATURE: return String.valueOf(TemperatureConverter.unitLetter(unit));   // char -> String
            default:          return CurrencyConverter.unitSymbol(unit);
        }
    }

    private static double convert(int category, double value, int fromUnit, int toUnit) {
        switch (category) {
            case LENGTH:      return LengthConverter.convert(value, fromUnit, toUnit);
            case WEIGHT:      return WeightConverter.convert(value, fromUnit, toUnit);
            case TEMPERATURE: return TemperatureConverter.convert(value, fromUnit, toUnit);
            default:          return CurrencyConverter.convert(value, fromUnit, toUnit);
        }
    }

    /** Smallest value allowed: absolute zero for temperature, 0 for everything else. */
    private static double minimumValue(int category, int unit) {
        if (category == TEMPERATURE) {
            return TemperatureConverter.minimumValue(unit);
        }
        return 0.0;
    }

    /** Money and temperature are shown with 2 decimals, length and weight with 4. */
    private static int decimalPlaces(int category) {
        switch (category) {
            case TEMPERATURE:
            case CURRENCY:
                return 2;
            default:
                return 4;
        }
    }

    // ---------- formatting ----------

    /**
     * Rounds a value to the given number of decimal places and turns it into text.
     * A double cannot store most decimals exactly (5.865 is really 5.86499999...),
     * so the value is first rounded to 6 extra decimal places to remove that tiny
     * error, and then rounded "half up" like we do by hand (5.865 becomes 5.87).
     */
    private static String format(double value, int places) {
        BigDecimal number = BigDecimal.valueOf(value).setScale(places + 6, RoundingMode.HALF_UP);
        return number.setScale(places, RoundingMode.HALF_UP).toPlainString();
    }

    /** Shows the value the user typed, without extra zeros (12.50 is shown as 12.5). */
    private static String showInput(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    /** Shows a limit without ".0" when it is a whole number, e.g. 0 or 100000. */
    private static String plain(double value) {
        if (value == (long) value) {               // double -> long cast drops the decimal part
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    // ---------- input reading and validation ----------

    /**
     * Reads a whole number between min and max. Keeps asking until the input is
     * valid, so letters, decimals or out-of-range values never crash the program.
     */
    private static long readWholeNumber(String prompt, long min, long max) {
        while (true) {
            System.out.print(prompt);
            String text = readLine();
            if (!isWholeNumber(text)) {
                System.out.println("  Invalid input '" + text + "'. Please enter a whole number.");
                continue;
            }
            if (text.length() > 10) {              // far longer than any menu number
                System.out.println("  Out of range. Enter a value between " + min + " and " + max + ".");
                continue;
            }
            long value = Long.parseLong(text);
            if (value < min || value > max) {
                System.out.println("  Out of range. Enter a value between " + min + " and " + max + ".");
                continue;
            }
            return value;
        }
    }

    /**
     * Reads a decimal number between min and max. Keeps asking until the input is
     * valid. belowMinimumNote explains why a too-small value is rejected.
     */
    private static double readDecimal(String prompt, double min, double max, String belowMinimumNote) {
        while (true) {
            System.out.print(prompt);
            String text = readLine();
            if (!isDecimalNumber(text)) {
                System.out.println("  Invalid input '" + text
                        + "'. Please enter a number such as 25 or 12.5.");
                continue;
            }
            double value = Double.parseDouble(text);
            String range = "Enter a value between " + plain(min) + " and " + plain(max) + ".";
            if (value < min) {
                System.out.println("  " + belowMinimumNote + " " + range);
                continue;
            }
            if (value > max) {
                System.out.println("  Too large. " + range);
                continue;
            }
            return value;
        }
    }

    /** Reads one line of input; ends the program cleanly if the input has finished. */
    private static String readLine() {
        if (!SC.hasNextLine()) {
            System.out.println();
            System.out.println("No more input. Exiting.");
            System.exit(0);
        }
        return SC.nextLine().trim();
    }

    /** True if text is an optional '-' followed by one or more digits. */
    private static boolean isWholeNumber(String text) {
        if (text.isEmpty() || text.equals("-")) {
            return false;
        }
        int startIndex = (text.charAt(0) == '-') ? 1 : 0;
        for (int i = startIndex; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /** True if text is an optional '-', digits, and at most one decimal point (e.g. 12.5). */
    private static boolean isDecimalNumber(String text) {
        int startIndex = (!text.isEmpty() && text.charAt(0) == '-') ? 1 : 0;
        int digits = 0;
        int points = 0;
        for (int i = startIndex; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isDigit(c)) {
                digits++;
            } else if (c == '.') {
                points++;
            } else {
                return false;
            }
        }
        return digits > 0 && points <= 1;
    }
}
