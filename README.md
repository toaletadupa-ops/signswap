# Sign Swap (Fabric, Minecraft 1.21.4)

Mod kliencki: podczas edycji tabliczki klawisz F zamienia przedmioty w rękach.
J otwiera menu (włącz/wyłącz, zmiana klawisza). Wymaga Fabric Loader i Fabric API.

## 1. Przygotowanie
Zainstaluj JDK 25 (np. Microsoft Build of OpenJDK) i Git. Załóż konto na GitHubie.
Sprawdź w terminalu: `java -version` oraz `git --version`.

## 2. Struktura projektu
    signswap/
      build.gradle, settings.gradle, gradle.properties
      gradlew, gradlew.bat, gradle/wrapper/
      .github/workflows/build.yml
      src/main/java/com/example/signswap/  (kod + mixin/)
      src/main/resources/  (fabric.mod.json, mixins, tłumaczenia)

## 3. Kompilacja lokalna
W folderze signswap:
- Windows (PowerShell): `.\gradlew.bat build`
- Linux/macOS: `./gradlew build`

Pierwszy raz trwa długo (pobieranie plików). Wynik: `build/libs/signswap-1.0.0.jar`.
Test w grze deweloperskiej: `.\gradlew.bat runClient` lub `./gradlew runClient`.
Na słabym laptopie możesz pominąć ten krok i kompilować na GitHubie (krok 5).

## 4. Wysłanie na GitHub
Na github.com: New repository, nazwa `signswap`, bez README i .gitignore.
Następnie w folderze projektu (podmień TWOJ_LOGIN):

    git init
    git add .
    git update-index --chmod=+x gradlew
    git commit -m "Pierwsza wersja Sign Swap"
    git branch -M main
    git remote add origin https://github.com/TWOJ_LOGIN/signswap.git
    git push -u origin main

Jeśli commit prosi o dane: `git config --global user.name "Nazwa"`
i `git config --global user.email "adres@example.com"`.
Git poprosi o zalogowanie (w przeglądarce albo tokenem, nie hasłem).
Uwaga: folder `.github` jest ukryty w niektórych systemach, ale musi trafić do repozytorium.

## 5. Kompilacja na GitHubie
Zakładka Actions -> ostatnie uruchomienie "build" -> Artifacts -> signswap-jar.
Pobrany ZIP zawiera plik JAR.

## 6. Publikacja wydania
    git tag v1.0.0
    git push origin v1.0.0

Workflow sam utworzy stronę w Releases i dołączy JAR.
Przy kolejnej wersji zmień `version` w gradle.properties i użyj nowego tagu.

## 7. Instalacja
Zainstaluj Fabric Loader dla 1.21.4 (fabricmc.net/use). Do `.minecraft/mods`
wrzuć Fabric API dla 1.21.4 oraz signswap-1.0.0.jar.

## 8. Test
- Stojąc z różnymi przedmiotami w obu rękach postaw tabliczkę i naciśnij F.
- Sprawdź, czy litera nie pojawiła się na tabliczce.
- J -> Wyłącz: F powinno znów normalnie pisać "f".

## Ograniczenie
Przy włączonym modzie nie wpiszesz na tabliczce małej litery przypisanej do zamiany.
Shift+F nadal daje "F". Możesz ustawić inny klawisz (np. F6) w menu J.
