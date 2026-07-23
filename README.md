# MyApplication3

Android-приложение на Kotlin с Jetpack Compose. Показывает список контактов с деталями и текущую погоду (Open-Meteo API).

## Стек

- Kotlin, Jetpack Compose, Material 3
- Navigation Compose
- Retrofit2 + Gson (сеть)
- ViewModel + Coroutines
- Open-Meteo API (без ключа)

## Структура

```
app/src/main/java/com/example/myapplication/
├── model/       # модели данных (Contact, WeatherResponse)
├── network/     # Retrofit client и API-интерфейс
├── ui/screen/   # экраны Compose
├── ui/theme/    # тема приложения
└── viewmodel/   # ViewModel'и
```

## Сборка

```bash
./gradlew assembleDebug
```

Требуется Android SDK (minSdk 24, targetSdk/compileSdk 36) и заполненный локально `local.properties` (не входит в репозиторий, генерируется Android Studio).
