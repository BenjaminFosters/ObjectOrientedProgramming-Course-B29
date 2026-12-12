# Exercise Session 11 - Fleet Management

AI Declaration: GitHub Copilot Autocomplete (with GH Copilot JetBrains extension) and Claude Sonnet 5.5 for code
suggestions.

---

*This Part is Translated with Claude Sonnet 5.5*

# Case Study: Logistics Fleet Management System

**Complete this using Java.**

A logistics company has various operational vehicles for delivering goods. Each vehicle has a basic identity and
capacity, but also different additional operational capabilities (such as real-time GPS tracking and cargo temperature
control).

## Requirements

### 1. Interface `GPSTrack`

- Has a `String` constant `PROTOCOL = "GPS-v2.4"`.
- Has an abstract method `String getCoordinate()`.
- Has a default method named `showSignalStatus()` that prints:
  `[GPS-v2.4] Satellite signal active and stable.`

### 2. Interface `CargoCooler`

- Has an `int` constant `MAX_TEMP = 5` (in degrees Celsius).
- Has an abstract method `void setTemperature(int targetTemp)`.

### 3. Abstract Class `Fleet`

- Has the attributes `protected String plateNumber` and `protected double maxCapacityKg`.
- Has a constructor that initialises `plateNumber` and `maxCapacityKg`.
- Has a concrete method `void fleetInfo()` that prints in this format:
  `Fleet [plateNumber] - Maximum Capacity: [maxCapacityKg] kg.`
- Has an abstract method `double calcOperationalCost(double distanceKm)`.

### 4. Concrete Subclasses

#### `CourierMotorbike`

- Inherits `Fleet` and implements `GPSTrack`.
- Operational cost: `distanceKm * 1500`.
- Coordinate returns the string: `"-7.9666, 112.6326 (Inner City Area)"`.

#### `ColdTruck`

- Inherits `Fleet`, and implements both `GPSTrack` and `CargoCooler`.
- Operational cost: `(distanceKm * 5000) + 100000` (extra cost for cooling power).
- Coordinate returns the string: `"-7.2575, 112.7521 (Intercity Toll Road)"`.
- In `setTemperature(int targetTemp)`:
    - If `targetTemp > MAX_TEMP`, print `"Warning: Temperature exceeds the safe limit for cargo!"`.
    - If safe (`<= 5`), print `"Cargo temperature set to [targetTemp]°C."`.

#### `RegularBoxCar`

- Only inherits `Fleet` (equipped with neither GPS nor cooling).
- Operational cost: `distanceKm * 3000`.

### 5. Main Class (`Main`)

Create an array or `ArrayList` that holds the following three objects:

| # | Type               | Plate Number  | Capacity  |
|---|--------------------|---------------|-----------|
| 1 | `CourierMotorbike` | `"N 1234 AB"` | 50.0 kg   |
| 2 | `ColdTruck`        | `"N 8899 CD"` | 4000.0 kg |
| 3 | `RegularBoxCar`    | `"N 5566 EF"` | 1200.0 kg |

Loop through the fleet list with a simulated travel distance of **100.0 km** for each vehicle:

1. Call `fleetInfo()` and display its operational cost.
2. Use an `instanceof` check to see whether the vehicle supports `GPSTrack`.
   If yes, call `showSignalStatus()` and display `getCoordinate()`.
3. Use an `instanceof` check to see whether the vehicle supports `CargoCooler`.
   If yes, test it by calling `setTemperature(8)` and then `setTemperature(-2)`.

> **Translation note:** Class names, method names, and printed strings have been translated into English. If your
> lecturer or an auto-grader expects the original Indonesian names (`LacakGPS`, `PendinginKargo`, `Armada`,
> `MotorKurir`,
> `TrukPendingin`, `MobilBoxReguler`) or the exact Indonesian output text, keep those instead.