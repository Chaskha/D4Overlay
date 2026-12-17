# Visuels du Play Store

- `icone-512.png` : icône de la fiche (512 × 512, carré plein ; Google arrondit lui-même les coins).
  Tirée de `app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.png` (centre agrandi, fond `#4D101F`).
- `presentation-1024x500.png` : image de présentation, rendue depuis `presentation-1024x500.html` :

```powershell
& "C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe" --headless=new --disable-gpu --hide-scrollbars --window-size=1024,500 --screenshot="D:\DEV\workspace\D4Overlay\android\play\visuels\presentation-1024x500.png" "file:///D:/DEV/workspace/D4Overlay/android/play/visuels/presentation-1024x500.html"
```

Captures : `../captures/fr/` (1344 × 2688, émulateur Pixel 8 Pro sous Android 16, barre d'état et barre de navigation retirées pour respecter le rapport 2:1 maximum de Google).
