# CustomFX (Fabric, Minecraft 26.4)

## 1. JAR bauen (im Browser, ohne Installation)
1. Auf github.com ein Konto und ein neues Repository anlegen.
2. ZIP entpacken. "Add file > Upload files": alles aus dem Ordner CustomFX hineinziehen.
3. Prüfen, ob `.github/workflows/build.yml` im Repository liegt. Falls nicht (versteckter Ordner):
   "Add file > Create new file", als Namen `.github/workflows/build.yml` eingeben, Inhalt hineinkopieren.
4. Reiter "Actions" > neuester Lauf "build" (falls keiner da ist: build > Run workflow).
5. Grüner Haken: unten "CustomFX-Mod" herunterladen und entpacken.
   Rotes Kreuz: die Fehlermeldung kopieren und im Chat schicken.

## 2. Installieren
Fabric Loader 0.20.1 oder neuer für 26.4, dazu Fabric API.
`customfx-1.0.0.jar` und Fabric API nach `.minecraft/mods`.

## 3. Benutzen
- **K** öffnet das Menü (änderbar in den Steuerungs-Einstellungen).
- Mace-Effekt, Form, Größe, Sound wirken sofort.
- Crystal/Totem: auswählen, "Texturen anwenden", dann **einmalig** unter
  Optionen > Ressourcenpakete das Paket **CustomFX** aktivieren.
- Eigene Bilder: `.minecraft/config/customfx/crystal.png` (Crystal-Layout, 64x32)
  und `totem.png` (quadratisch, z. B. 16x16 oder 64x64).

Alles ist nur für dich sichtbar. Schaden und Spielmechanik ändern sich nicht.
Die normalen Mace-Partikel bleiben, der Effekt kommt zusätzlich.
