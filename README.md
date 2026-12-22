# RiftTales: Thirst

Projekt moda Minecraft rozwijający system pragnienia dla RiftTales. Zawiera stan nawodnienia gracza, pasek HUD oraz elementy rozgrywki związane z pozyskiwaniem i przechowywaniem wody.

## Elementy projektu

- Stan nawodnienia oraz procedury jego odczytu i zmiany.
- Pasek pragnienia wyświetlany w grze.
- Bukłak na wodę.
- Filtr wody oraz elementy związane z gotowaniem i przechowywaniem wody.
- Modele, zasoby i workspace MCreatora.

## Wymagania

- Minecraft Forge 1.20.1 (47.4.22)
- Java 17
- Gradle Wrapper dołączony do projektu

## Uruchomienie środowiska deweloperskiego

W Windows PowerShell, w katalogu `RiftTales-Thirst` wewnątrz repozytorium:

```powershell
.\gradlew.bat runClient
```

Zbudowanie pliku moda:

```powershell
.\gradlew.bat build
```

Wyniki budowania trafiają do `build\libs`.

Projekt zawiera również plik workspace `.mcreator`. W MCreatorze otwórz workspace z katalogu `RiftTales-Thirst`, aby edytować elementy moda.
