#!/usr/bin/env python3
"""Pubblica Nexiquar Store 1.4.0 su GitHub Informatibotweb/Nexiquar-Suite-Launcher."""
import sys, pathlib, base64
sys.path.insert(0, str(pathlib.Path.home()/'workspace/custom-connectors/custom.github-releases/bin'))
from gh import req, upload_asset
OWNER = 'Informatibotweb'; REPO = 'Nexiquar-Suite-Launcher'
ROOT = pathlib.Path(__file__).resolve().parent.parent
OUT = pathlib.Path.home()/'workspace/your_files/nexiquar-store'
VERSION = '1.4.0'
for rel in ['README.md', 'android/MainActivity.java', 'android/FileProvider.java',
            'desktop/Main.java', 'tools/build.py', 'tools/publish.py']:
    st, j = req('GET', f'https://api.github.com/repos/{OWNER}/{REPO}/contents/{rel}')
    data = {'message': f'Nexiquar Store {VERSION}: LinkLoopChat nativa + app Community dal sito',
            'content': base64.b64encode((ROOT/rel).read_bytes()).decode()}
    if st == 200 and isinstance(j, dict) and 'sha' in j:
        data['sha'] = j['sha']
    st, j = req('PUT', f'https://api.github.com/repos/{OWNER}/{REPO}/contents/{rel}', data)
    print('put', rel, st); assert st in (200, 201), str(j)[:300]
tag = 'v' + VERSION
st, j = req('GET', f'https://api.github.com/repos/{OWNER}/{REPO}/releases/tags/{tag}')
if st == 200:
    rel = j
else:
    body = ("Nexiquar Store 1.4.0 per Android, Linux e Windows.\n\n"
            "- **LinkLoopChat nativa**: la scheda LinkLoopChat ora installa il client Telegram "
            "non ufficiale Nexiquar (provvisoria) da Informatibotweb/LinkLoopChat-Telegram "
            "(Android app.nexiquar.linkloopchat, Linux .deb, Windows zip), non piu' la vecchia "
            "web app. Lo Store gestisce anche le release prerelease.\n"
            "- **App Community**: le app caricate dagli utenti sul sito nexiquarstore.netlify.app "
            "compaiono ora anche nello Store: sezione Community in Scopri, ricerca, categorie e "
            "dettaglio con badge Community, autore e valutazioni. Ottieni apre i link https nel "
            "browser oppure scarica il file (anche a parti, ricomposto in ordine con verifica "
            "dimensione/SHA-256) nella cartella Download e propone apertura/installazione. "
            "Le app Community non sono verificate da Nexiquar: lo Store lo segnala prima del download.\n"
            "- Stesso package id Android app.nexiquar.suite: aggiornamento in place, alias "
            "Nexiquar-Suite-Launcher-* e senza versione inclusi per l'auto-aggiornamento.")
    st, j = req('POST', f'https://api.github.com/repos/{OWNER}/{REPO}/releases',
                {'tag_name': tag, 'name': f'Nexiquar Store {VERSION} — LinkLoopChat nativa + Community',
                 'body': body, 'draft': False, 'prerelease': False})
    print('release', st); assert st in (200, 201), str(j)[:300]; rel = j
existing = {a['name'] for a in rel.get('assets', [])}
assets = [f'Nexiquar-Store-{VERSION}-Android.apk', f'Nexiquar-Store-{VERSION}-Linux-x64.deb',
          f'Nexiquar-Store-{VERSION}-Linux-x64.tar.gz', f'Nexiquar-Store-{VERSION}-Windows-x64.zip',
          'Nexiquar-Store-Android.apk', 'Nexiquar-Store-Linux-x64.deb', 'Nexiquar-Store-Windows-x64.zip',
          f'Nexiquar-Suite-Launcher-{VERSION}-Android.apk', f'Nexiquar-Suite-Launcher-{VERSION}-Linux-x64.deb',
          f'Nexiquar-Suite-Launcher-{VERSION}-Linux-x64.tar.gz', f'Nexiquar-Suite-Launcher-{VERSION}-Windows-x64.zip',
          'screenshot-1.4.0-community-dettaglio.png', 'screenshot-1.4.0-community-cerca.png',
          'screenshot-1.4.0-scopri.png', 'SHA256SUMS.txt']
for name in assets:
    f = OUT/name
    if f.is_file() and name not in existing:
        st, j = upload_asset(rel['upload_url'], str(f), name)
        print('upload', name, st); assert st in (200, 201), str(j)[:300]
    elif not f.is_file():
        print('MISSING', name)
st, j = req('GET', f'https://api.github.com/repos/{OWNER}/{REPO}/releases/tags/{tag}')
print(j['html_url'], 'assets', len(j['assets']), 'prerelease', j['prerelease'])
for a in j['assets']:
    print(a['name'], a['size'], a['browser_download_url'])
