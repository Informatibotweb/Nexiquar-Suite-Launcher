# Nexiquar Suite Launcher

Launcher nativo per **Linux, Android e Windows** con tutte le app Nexiquar Cloud / suite NX.

## App nel catalogo
- Nexiquar Drive, NexiWord, NexiDeck, NexiGrid, NexiPDF, Quar AI: **Installa / Aggiorna / Apri** da GitHub Releases (`Informatibotweb/*`, Quar AI da `Informatibotweb/Quar-AI-App`), pacchetto giusto per piattaforma (Linux `.deb`, Windows zip, Android APK Mini/Drive/Quar). Se l'app nativa non è installata, Apri usa il sito web come fallback.
- NexiAgent, Orbli, LinkLoopChat: apertura web. NexiCloud web non è nel catalogo: è duplicato dalle app installabili Drive/NexiOffice.
- Nexibot: installazione launcher gioco da GitHub + sito.

## Funzioni
- Loghi Liquid Glass senza sfondo nero, UI vetro su gradiente viola/ciano.
- Controllo ultima release GitHub, download pacchetto piattaforma, apertura installer (Linux `.deb`, Windows estrazione+avvio, Android installer di sistema con consenso).
- Versione installata ricordata, pulsante Aggiorna; auto-aggiornamento del Launcher stesso.
- Desktop Java Swing con runtime Temurin incluso (Linux `.deb` con icona nel menu + tar.gz con `install.sh`; Windows zip con `.bat`). Android Activity nativa, nessun WebView.

## Build
```sh
python3 tools/build.py
```
Pacchetti in `~/workspace/your_files/nexiquar-suite-launcher/`.
