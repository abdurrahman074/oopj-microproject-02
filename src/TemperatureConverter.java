/**
 * TemperatureConverter - converts between Celsius, Fahrenheit and Kelvin.
 *
 * Temperature scales do not start at the same zero, so a single multiplying
 * factor is not enough. Every value is first changed into Celsius with a
 * formula, and then from Celsius into the target scale.
 */
public class TemperatureConverter {

    // Unit codes used by the menu
    public static final int CELSIUS = 1;
    public static final int FAHRENHEIT = 2;
    public static final int KELVIN = 3;
    public static final int UNIT_COUNT = 3;

    // Absolute zero, the lowest possible temperature, in Celsius
    public static final double ABSOLUTE_ZERO_CELSIUS = -273.15;

    /** Converts a temperature from one scale to another. */
    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;                               // same unit: nothing to convert
        }
        double celsius = toCelsius(value, fromUnit);
        return fromCelsius(celsius, toUnit);
    }

    /** Changes a temperature in the given scale into Celsius. */
    public static double toCelsius(double value, int unit) {
        switch (unit) {
            case FAHRENHEIT: return (value - 32) * 5.0 / 9.0;    // 5.0 / 9.0 avoids integer division
            case KELVIN:     return value + ABSOLUTE_ZERO_CELSIUS;
            default:         return value;                      // already in Celsius
        }
    }

    /** Changes a temperature in Celsius into the given scale. */
    public static double fromCelsius(double celsius, int unit) {
        switch (unit) {
            case FAHRENHEIT: return celsius * 9.0 / 5.0 + 32;
            case KELVIN:     return celsius - ABSOLUTE_ZERO_CELSIUS;
            default:         return celsius;
        }
    }

    /** Lowest allowed value in the given scale (absolute zero). */
    public static double minimumValue(int unit) {
        switch (unit) {
            case FAHRENHEIT: return -459.67;
            case KELVIN:     return 0.0;
            default:         return ABSOLUTE_ZERO_CELSIUS;
        }
    }

    /** Full name of a scale, used in the menu. */
    public static String unitName(int unit) {
        switch (unit) {
            case FAHRENHEIT: return "Fahrenheit";
            case KELVIN:     return "Kelvin";
            default:         return "Celsius";
        }
    }

    /** One-letter symbol of a scale, stored in a char. */
    public static char unitLetter(int unit) {
        switch (unit) {
            case FAHRENHEIT: return 'F';
            case KELVIN:     return 'K';
            default:         return 'C';
        }
    }
}
