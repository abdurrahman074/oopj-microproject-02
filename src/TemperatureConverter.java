public class TemperatureConverter {
    public static final int CELSIUS = 1;
    public static final int FAHRENHEIT = 2;
    public static final int KELVIN = 3;
    public static final int UNIT_COUNT = 3;

    public static final double ABSOLUTE_ZERO_CELSIUS = -273.15;

    public static double convert(double value, int fromUnit, int toUnit) {
        if (fromUnit == toUnit) {
            return value;
        }
        double celsius = toCelsius(value, fromUnit);
        return fromCelsius(celsius, toUnit);
    }

    public static double toCelsius(double value, int unit) {
        switch (unit) {
            case FAHRENHEIT: return (value - 32) * 5.0 / 9.0;
            case KELVIN:     return value + ABSOLUTE_ZERO_CELSIUS;
            default:         return value;
        }
    }

    public static double fromCelsius(double celsius, int unit) {
        switch (unit) {
            case FAHRENHEIT: return celsius * 9.0 / 5.0 + 32;
            case KELVIN:     return celsius - ABSOLUTE_ZERO_CELSIUS;
            default:         return celsius;
        }
    }

    public static double minimumValue(int unit) {
        switch (unit) {
            case FAHRENHEIT: return -459.67;
            case KELVIN:     return 0.0;
            default:         return ABSOLUTE_ZERO_CELSIUS;
        }
    }

    public static String unitName(int unit) {
        switch (unit) {
            case FAHRENHEIT: return "Fahrenheit";
            case KELVIN:     return "Kelvin";
            default:         return "Celsius";
        }
    }

    public static char unitLetter(int unit) {
        switch (unit) {
            case FAHRENHEIT: return 'F';
            case KELVIN:     return 'K';
            default:         return 'C';
        }
    }
}
