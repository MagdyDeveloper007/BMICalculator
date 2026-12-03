# BMI Calculator

A lightweight native Android application that calculates Body Mass Index (BMI) based on user-provided weight and height.

This project demonstrates Android input handling, form validation, separation of responsibilities, and displaying dynamic results using Kotlin and traditional Android Views.

## Features

- **BMI Calculation:** Calculates Body Mass Index using weight (kg) and height (cm).
- **Input Validation:** Handles empty, invalid, and non-positive numeric inputs.
- **BMI Classification:** Categorizes results into four standard BMI categories:
  - Underweight
  - Normal weight
  - Overweight
  - Obese
- **Dynamic Results:** Displays the calculated BMI with one decimal place.
- **Visual Feedback:** Uses category-specific colors to distinguish BMI results.
- **Locale-independent Formatting:** Ensures consistent decimal formatting regardless of the device locale.

## Tech Stack

| Technology | Usage |
|---|---|
| Kotlin | Primary programming language |
| Android SDK | Native Android development |
| XML | UI layouts |
| View Binding | Type-safe view references |
| AndroidX AppCompat | Activity compatibility |
| Material Components | UI components |
| ConstraintLayout | Responsive UI layout |
| Gradle Kotlin DSL | Build configuration |

## Architecture & Code Organization

The project follows a simple separation of responsibilities to keep the implementation readable and maintainable.

- **MainActivity:** Handles user interactions, input validation, and UI updates.
- **BmiCalculator:** Encapsulates the BMI calculation logic.
- **BmiCategory:** Defines BMI categories and their corresponding resources.

### BMI Formula

BMI is calculated using the following formula:

\[
BMI = \frac{Weight\ (kg)}{Height\ (m)^2}
\]

Height is converted from centimeters to meters before performing the calculation.

### BMI Categories

| BMI Range | Category |
|---|---|
| Below 18.5 | Underweight |
| 18.5 – 24.9 | Normal weight |
| 25.0 – 29.9 | Overweight |
| 30.0 or above | Obese |

## Input Validation

The application applies basic input validation before performing calculations:

- Trims unnecessary whitespace.
- Parses numeric input safely using `toDoubleOrNull()`.
- Rejects empty or invalid values.
- Rejects zero and negative values.
- Displays user feedback when the input is invalid.

## Requirements

- Android Studio
- Kotlin
- Android SDK 26 or higher
- JDK 18 or compatible configured Gradle environment

## Getting Started

Clone the repository:

```bash
git clone https://github.com/MagdyDeveloper007/BMICalculator.git
```

Open the project in Android Studio, allow Gradle to synchronize, and run the application on an Android emulator or a physical device.

Alternatively, build the debug APK using:

```bash
./gradlew assembleDebug
```

On Windows:

```bash
gradlew.bat assembleDebug
```

## Project Goals

This project is intended as a practical example of fundamental Android development concepts, including:

- Handling user input in Android applications.
- Implementing basic form validation.
- Separating business logic from UI responsibilities.
- Working with Android resources and localized strings.
- Updating UI components dynamically.
- Writing reusable and
