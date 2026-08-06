# grimloregrok

Windows-first experiment fork of the **Grimlore rules engine and data**.

This repo is intentionally **not** the Android app. It ships only what a desktop/Windows client needs:

| Path | Contents |
|------|----------|
| `rules/` | Kotlin/JVM Pathfinder 1e rules engine (`engine/`), data models (`model/`), content corpus (`content/`), and packaged data under `src/main/resources/` |
| `fixtures/` | Sample characters and parity fixtures for smoke checks |

Source snapshot taken from [jarazix-star/Grimlore](https://github.com/jarazix-star/Grimlore) (`:rules` module + fixtures).

## Requirements

- JDK 17+
- Windows (or any JVM host)

## Build

```bat
gradlew.bat :rules:compileKotlin
gradlew.bat :rules:test
```

## Layout notes

- Package root remains `com.grimlore.app.*` so the engine can stay drop-in compatible with the mobile tree while UI is rebuilt for Windows.
- Compressed rules data lives in `rules/src/main/resources/` (`*.json.gz`, godling catalog, etc.).
- Most mechanical content is authored as Kotlin under `rules/src/main/kotlin/com/grimlore/app/content/`.
