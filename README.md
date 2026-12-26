# Tip & Bill Split Calculator

A Java console application that calculates the tip, the total bill and each person's share, in rand.

## Features

- Custom tip percentage
- Splits the total between any number of people
- Asks again after non-numeric input
- Rejects negative amounts and fewer than one person

## How to Run

Requires JDK 8 or later.

```bash
javac TipCalculator.java
java TipCalculator
```

## Example

```text
=== Tip & Bill Split Calculator ===
Enter total bill amount (R): 400
Enter tip percentage (e.g. 10, 15): 10
Number of people splitting the bill: 4

--- Summary ---
Tip Amount:    R40.00
Total Bill:    R440.00
Each Pays:     R110.00
```

Depending on your regional settings, decimals may use a comma instead of a point.

## Known Limitations

- Each share is rounded to the nearest cent, so the shares may not add up exactly to the total.
- A negative value or zero people ends the program.

## Author

Asakundwi Mpete  
Computer Science Student at TUT
