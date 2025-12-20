# Автоматическое тестирование

## Описание
Тестирование веб страниц и андроид приложений

## Требование
Требуется Java 21, Gradle, Android studio, appium.

### Начало
### Запуск appium
```shell
appium
```

### Для запуска эмулятора требуется список устройств
```shell
emulator -list-avds
```

### Пример запуска устройства
```shell
emulator -avd Medium_Phone_API_36.1 -no-window -no-audio -no-boot-anim
```

### Установка приложения
```bash
adb -s emulator-5554 install app-alpha-universal-release.apk
```

### Запуск веб тестов
```bash
./gradlew test --tests tests.WikipediaWebTests
```

### Запуск мобильных тестов
```bash
./gradlew test --tests tests.WikipediaMobileTests
```
### Результат
![img.png](img.png)