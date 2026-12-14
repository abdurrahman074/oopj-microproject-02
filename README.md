# Unit Converter Suite

**OOP with Java (1BCS302) — Micro-Project, Statement No. 1**
Difficulty: Basic · Dept. of CSE, B.L.D.E.A's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur

## Team

| Roll No. | Name | USN | GitHub username |
|---|---|---|---|
| 2 | Abdurrahman Gundgi | 2BL25CS002 | [abdurrahman074](https://github.com/abdurrahman074) |

## Problem statement (in our own words)

We built a menu-driven console program that converts a value from one unit to another in four
categories:

- **Length**: metre, foot, kilometre and mile
- **Weight**: kilogram, pound and gram
- **Temperature**: Celsius, Fahrenheit and Kelvin
- **Currency**: Indian Rupee, US Dollar, Euro and British Pound, at **fixed** exchange rates
  (1 USD = 85.00 INR, 1 EUR = 92.00 INR, 1 GBP = 108.00 INR)

The user picks a category, then the unit to convert **from** and the unit to convert **to**
(the direction), enters a value, and gets the result. The menu keeps coming back until the user
chooses Exit, and the program then shows how many conversions were done. Every input is checked,
so letters, wrong menu numbers, negative lengths or weights, temperatures below absolute zero and
values that are too large are rejected with a clear message instead of crashing the program.

**Objectives**

1. Use suitable data types (`int`, `long`, `double`, `char`, `boolean`, `String`) for menu choices, values and units.
2. Use type casting where a value must change type, and avoid the integer-division mistake.
3. Use arithmetic operators to apply each conversion formula.
4. Use `switch` statements to choose the category, the units and the formula.
5. Write a separate method for each step, so the program is easy to read and test.

## Concepts used and where they appear

| Concept | Where it appears |
|---|---|
| Data types | `int` for menu and unit codes and `conversionCount`; `double` for values and factors; `long` in `Main.readWholeNumber()`; `char` in `TemperatureConverter.unitLetter()`; `boolean` in `isWholeNumber()` and `isDecimalNumber()`; `String` for unit names |
| Type casting | `(int) readWholeNumber(...)` in `Main.main()` and `Main.runConverter()` (long to int); `(long) value` in `Main.plain()` (double to long); `String.valueOf(char)` in `Main.unitLabel()`; `int` literals such as `32` widened to `double` in `TemperatureConverter` |
| Avoiding integer division | `TemperatureConverter` uses `5.0 / 9.0` and `9.0 / 5.0`, because `5 / 9` in Java gives `0` |
| Arithmetic operators | `*` and `/` with the unit factors in `LengthConverter`, `WeightConverter` and `CurrencyConverter`; `+` and `-` in `TemperatureConverter`; `++` for `conversionCount` |
| `switch` statements | Category menu in `Main.main()`; `toMetres()`, `fromMetres()`, `toKilograms()`, `fromKilograms()`, `toCelsius()`, `fromCelsius()`, `toRupees()`, `fromRupees()`, `unitName()` and the helper methods in `Main` |
| Methods | One `convert()` method per converter class, built from a "to base unit" and a "from base unit" method; input methods `readWholeNumber()` and `readDecimal()` in `Main` |
| `static final` constants | Unit codes such as `LengthConverter.FOOT`, factors such as `METRES_PER_MILE`, fixed rates such as `RUPEES_PER_DOLLAR`, `Main.MAX_VALUE` |
| Loops | `do-while` menu in `Main.main()`; `while (true)` input loops in `readWholeNumber()` and `readDecimal()`; `for` loops that print the unit list and check each character of the input |

## How the conversion works

Each category has one **base unit**: metre, kilogram, Celsius or rupee. A value is first changed
into the base unit and then from the base unit into the target unit, so only one factor per unit
is needed instead of one for every pair. Example: 2 miles to feet = 2 × 1609.344 = 3218.688 m,
then 3218.688 / 0.3048 = 10560 ft.

Length and weight answers are shown with 4 decimal places, temperature and currency with 2.
Half-way values are rounded up, as we do by hand (5.865 becomes 5.87).

## Project structure

```
oopj-microproject-02/
|-- README.md
|-- src/
|   |-- Main.java                  menu, input validation, program entry point
|   |-- LengthConverter.java       metre, foot, kilometre, mile
|   |-- WeightConverter.java       kilogram, pound, gram
|   |-- TemperatureConverter.java  Celsius, Fahrenheit, Kelvin
|   \-- CurrencyConverter.java     INR, USD, EUR, GBP at fixed rates
|-- output/                        console output (.txt) and screenshots (.png)
|-- report/                        project report (PDF)
\-- .gitignore
```

## How to compile and run

Requires JDK 8 or later. From the repository folder:

```
javac -d out src/*.java
java -cp out Main
```

(Alternatively: `javac src/*.java` then `java -cp src Main`.)

## Sample input and expected output

**Menu option 1 (Length), from 1 (Metre) to 2 (Foot), value `100`**

```
Enter your choice: 1

--- LENGTH CONVERSION ---
  1. Metre (m)
  2. Foot (ft)
  3. Kilometre (km)
  4. Mile (mile)
Convert FROM (1-4): 1
Convert TO   (1-4): 2
Enter value in m: 100

  RESULT: 100 m  =  328.0840 ft
  Conversions done so far: 1
```

**Menu option 3 (Temperature), from 1 (Celsius) to 2 (Fahrenheit), value `100`**

```
  RESULT: 100 C  =  212.00 F
```

**Error case: temperature below absolute zero**

```
Enter value in F: -500
  Below absolute zero. Enter a value between -459.67 and 100000.
Enter value in F: -459.67

  RESULT: -459.67 F  =  0.00 K
```

More cases (every category, wrong input, same unit, currency rounding and the exit summary) are in
the `output/` folder.
