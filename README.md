# Nexiquar Store

Store nativo in **stile Apple App Store** per **Linux, Android e Windows** con tutte le app Nexiquar Cloud / suite NX. È l'evoluzione del Nexiquar Suite Launcher (stesso package id Android `app.nexiquar.suite`, aggiornamento in place dalla 1.1.5).

## Interfaccia
- **Desktop**: sidebar sinistra con ricerca e sezioni **Scopri / Categorie / Aggiornamenti**; liste di app con icona, nome, sottotitolo e pillola **Ottieni/Apri**; dettaglio app con icona grande, pulsante **Ottieni** blu, valutazioni, classificazione 4+, categoria, sviluppatore, lingua, dimensioni, anteprime e descrizione.
- **Android**: tab in basso **Scopri / Categorie / Aggiornamenti / Cerca**, liste stile iOS e stesso dettaglio app.
- Categorie: Produttività, AI, Social, Media, Giochi, Utility. Ogni app ha categoria, descrizione lunga, valutazione e dimensione stimata.

## App nel catalogo
- Nexiquar Drive, NexiWord, NexiDeck, NexiGrid, NexiPDF, Quar AI: **Ottieni / Aggiorna / Apri** da GitHub Releases (`Informatibotweb/*`, Quar AI da `Informatibotweb/Quar-AI-App`), pacchetto giusto per piattaforma (Linux `.deb`, Windows zip, Android APK Mini/Drive/Quar). Se l'app nativa non è installata, Apri usa il sito web come fallback.
- LinkLoopChat: client Telegram non ufficiale Nexiquar (provvisoria, in attesa del motore TDLib), pacchetti nativi da `Informatibotweb/LinkLoopChat-Telegram` (Android `app.nexiquar.linkloopchat`, Linux `.deb`, Windows zip). Le sue release sono prerelease: lo Store ripiega sulla lista release quando `/releases/latest` non esiste.
- NexiAgent, Orbli, Nexiquar TV, NexiMusic, NexiMaps, NexiMeet, NexiWeather, NexiDev, NexiDocs: app web installabili da `Informatibotweb/Nexiquar-Web-Apps` + apertura web. NexiCloud web non è nel catalogo: è duplicato dalle app installabili Drive/NexiOffice.
- **Community** (1.4.0): le app caricate dagli utenti sul sito https://nexiquarstore.netlify.app compaiono anche nello Store (sezione Community in Scopri, ricerca, categorie, dettaglio con badge/autore/valutazioni). Lo Store legge lo stesso indice Telegram del sito (`linkloop_files["nexiquar_store.json"]` nell'indice fissato del bot). Ottieni: link https nel browser, oppure file (singolo o a parti) scaricato in Download con ricomposizione in ordine e verifica dimensione/SHA-256, poi proposta di apertura/installazione. Avviso esplicito: app Community non verificate da Nexiquar.
- Nexibot: installazione launcher gioco da GitHub + sito.

## Funzioni
- Loghi Liquid Glass senza sfondo nero, interfaccia chiara stile App Store.
- Controllo ultima release GitHub, download pacchetto piattaforma, apertura installer (Linux `.deb`, Windows estrazione+avvio, Android installer di sistema con consenso).
- Versione installata ricordata, sezione Aggiornamenti; auto-aggiornamento dello Store stesso.
- Auto-update compatibile col vecchio nome: il pattern accetta sia `Nexiquar-Store-*` sia `Nexiquar-Suite-Launcher-*`, e ogni release include alias con entrambi i nomi (più alias senza versione per il fallback `releases/latest/download/Nexiquar-Store-*`), così chi aggiorna dalla 1.1.5 trova il pacchetto.
- Desktop Java Swing con runtime Temurin incluso (Linux `.deb` con icona nel menu + tar.gz con `install.sh`; Windows zip con `Nexiquar-Store.bat`). Android Activity nativa, nessun WebView.

## Build
```sh
python3 tools/build.py
```
Pacchetti `Nexiquar-Store-<versione>-*` (più alias di compatibilità) in `~/workspace/your_files/nexiquar-store/`.
