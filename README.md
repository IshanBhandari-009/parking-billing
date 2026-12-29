# Parking Billing System

A Java console application that calculates hourly parking fees dynamically by segregating vehicles based on user-defined length, height, and width thresholds.

## Features
- **Custom Pricing Tiers:** Lets operators configure any number of vehicle size brackets with custom length, height, and width thresholds alongside hourly rates.
- **Dimension-Based Vehicle Classification:** Evaluates incoming vehicle dimensions against configured tiers to assign the highest applicable pricing bracket.
- **Input Validation & Billing Loop:** Validates positive vehicle dimensions and parking hours before computing a single total parking fee across multiple vehicles.

## How to Run
```bash
javac src/Main.java
java -cp src Main
```

## Sample Output
```text
different thresholds of charges
2
Enter the threshold length
4.0
Enter the threshold height
1.5
Enter the threshold width
1.8
Enter the threshold price per hour
50
Enter the threshold length
6.0
Enter the threshold height
2.5
Enter the threshold width
2.2
Enter the threshold price per hour
100
Enter the length of your vehicle
4.5
Enter the height of your vehicle
1.7
Enter the width of your vehicle
1.9
Enter the number of hours vehicle parked
3
amount to be paid - 300.0
```
