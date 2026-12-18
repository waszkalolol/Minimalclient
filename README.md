# MinimalClient — Fabric 1.21.4

Wymagania:
- Minecraft 1.21.4
- Fabric Loader
- Fabric API dla 1.21.4
- Java 21
- Gradle 8.10+ (albo wrapper dodany przez IDE)

## Budowanie
W katalogu projektu uruchom:
- Windows: `gradle build`
- Linux/macOS: `gradle build`

Gotowy JAR będzie w `build/libs/`.

## Sterowanie
- `P` — otwiera minimalistyczne GUI.
- GUI zapisuje ustawienia do `config/minimalclient.json`.

## Ważne: stan prototypu
To jest szkielet projektu z działającym keybindem, ekranem ustawień i zapisem konfiguracji.
Przełącznik FastPlace oraz pola obrazu są na razie elementami GUI — nie zmieniają jeszcze mechaniki gry.
Nie ma jeszcze gotowego bloku obrazu ani synchronizacji serwerowej. Żeby obraz rzeczywiście zatrzymywał Ender Pearle, blok musi istnieć i mieć kolizję po stronie serwera; sam mod klienta nie może narzucić tego na obcym serwerze.

Nie włączaj automatycznego stawiania na serwerach, które tego zabraniają.
