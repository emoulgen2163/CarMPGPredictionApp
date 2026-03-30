# Car MPG Prediction App

An Android application that predicts a car's fuel efficiency (MPG — Miles Per Gallon) using an on-device TensorFlow Lite machine learning model. After predicting, the app recommends real-world cars that match the predicted efficiency profile and lets you explore detailed specs and photos for each one.

---

## Features

- **On-device ML inference** — a TFLite model trained on the classic Auto MPG dataset predicts fuel efficiency from nine input features, with no internet connection required for prediction
- **Input validation** — every field is checked against the training data range before inference runs, with clear inline error messages
- **Car recommendations** — after prediction, three matching real-world cars are suggested based on the predicted MPG tier and the selected region of origin (American / European / Japanese)
- **Car detail screen** — tap any recommended car to see its full profile: hero image, brand, model year range, origin badge, engine specs, and a short description
- **Prediction history** — all predictions are persisted locally with Room so your results are always available (infrastructure ready for display)
- **Material 3 UI** — Jetpack Compose with dynamic colour support (Android 12+), edge-to-edge layout, and a linear gradient surface

---

## ML Model

| Property | Value |
|---|---|
| Dataset | UCI Auto MPG (1970–1982 model years) |
| Framework | TensorFlow → exported as `.tflite` |
| Input features | 9 (see table below) |
| Output | Predicted MPG (single float) |
| Preprocessing | Standard scaling (z-score) applied to every feature before inference |

### Input Features

| Feature | Range | Default |
|---|---|---|
| Cylinders | 3 – 8 | 6 |
| Displacement (cc) | 68 – 455 | 155 |
| Horsepower | 46 – 230 | 93 |
| Weight (lbs) | 1613 – 5140 | 2500 |
| Acceleration (0-60s) | 8 – 25 | 15 |
| Model Year | 70 – 82 | 70 |
| Origin — American | 0 or 1 | 1 |
| Origin — European | 0 or 1 | 0 |
| Origin — Japanese | 0 or 1 | 0 |

### MPG Efficiency Tiers

| Rating | MPG |
|---|---|
| Excellent | > 25 |
| Good | 21 – 25 |
| Average | 16 – 20 |
| Poor | ≤ 15 |

---

## Architecture

The project follows **Clean Architecture** with three layers:

```
app/
└── src/main/java/com/emoulgen/carmpgpredictionapp/
    ├── data/
    │   ├── local/          # Room database, DAO, PredictionRecord entity
    │   ├── source/         # CarMileagePredictor (TFLite bridge), CarRegistry (45 cars)
    │   └── repository/     # CarRepositoryImpl, MileagePredictorRepositoryImpl,
    │                       #   PredictionRepositoryImpl
    ├── domain/
    │   ├── model/          # CarDetail, CarRecommendation, Features, ValidateResults
    │   └── repository/     # CarRepository, MileagePredictorRepository,
    │                       #   PredictionRepository  (interfaces)
    └── presentation/
        ├── navigation/     # AppNavigation — Screen sealed class
        ├── theme/          # Color, Type, Theme (Material 3)
        └── screens/        # Composables + CarMileagePredictorViewModel
```

### Layer responsibilities

| Layer | Responsibility |
|---|---|
| **domain** | Pure Kotlin — models and repository interfaces; no Android / framework imports |
| **data** | Implements the interfaces: Room for persistence, TFLite for inference, in-memory registry for car data |
| **presentation** | Jetpack Compose UI; `CarMileagePredictorViewModel` (AndroidViewModel) owns all prediction state and delegates to repositories; composables are stateless |

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary language |
| Jetpack Compose + Material 3 | Declarative UI |
| TensorFlow Lite | On-device ML inference |
| Room | Local prediction history persistence |
| Coil 3 + OkHttp | Async image loading for car photos |
| Jetpack Navigation Compose | In-app navigation |
| AndroidViewModel + viewModelScope | State management & coroutines |
| KSP | Compile-time annotation processing for Room |

---

## Requirements

- Android Studio Hedgehog or newer
- Android SDK 24+ (minSdk) / targets SDK 36
- Java 17 toolchain
- Internet permission (for car images only — ML inference is fully offline)

---

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Let Gradle sync and download dependencies
4. Run on a device or emulator (API 24+)

> The TFLite model (`car_mpg_prediction.tflite`) is bundled in `app/src/main/assets/` and requires no additional setup.

---

## Project Structure — Key Files

| File | Description |
|---|---|
| `data/source/CarMileagePredictor.kt` | Loads the TFLite model, applies z-score scaling, runs inference, validates input ranges |
| `data/source/CarRegistry.kt` | In-memory catalogue of 45 real cars with specs, descriptions, and Wikipedia image URLs |
| `data/repository/CarRepositoryImpl.kt` | Recommendation engine — maps predicted MPG + origin to a curated list of matching cars |
| `domain/model/Features.kt` | Input data class for the 9 model features |
| `presentation/screens/CarMileagePredictorViewModel.kt` | AndroidViewModel — owns `features`, `validationErrors`, `predictionResult`, `isLoading` state; exposes `updateFeatures()` and `predict()` |
| `presentation/screens/CarMileagePredictorScreen.kt` | Main screen composable — form, predict button, result card, recommendation card |
| `presentation/screens/CarDetailScreen.kt` | Detail screen — hero image, specs chips, origin badge, description |
| `App.kt` | Application class — registers Coil's OkHttp image loader with a custom User-Agent |
