#!/usr/bin/env python3
"""Build Nexiquar Store (ex Nexiquar Suite Launcher) 1.2.0.

Pacchetti: Nexiquar-Store-<versione>-{Android.apk,Linux-x64.deb,Linux-x64.tar.gz,Windows-x64.zip}
Alias pubblicati nella stessa release, per l'auto-aggiornamento:
- Nexiquar-Suite-Launcher-<versione>-* : stessi file col vecchio nome, cosi chi
  e ancora sulla 1.1.5 (che cerca solo quel pattern) trova l'aggiornamento.
- Nexiquar-Store-{Android.apk,Linux-x64.deb,Windows-x64.zip} senza versione:
  target del fallback releases/latest/download/<nome> nel codice.
Package id Android (app.nexiquar.suite) e nome pacchetto .deb
(nexiquar-suite-launcher) restano invariati: l'aggiornamento avviene in place.
"""
import os,pathlib,shutil,subprocess,tarfile,zipfile,hashlib
from PIL import Image
ROOT=pathlib.Path(__file__).resolve().parent.parent; WS=ROOT.parent
OUT=WS/'your_files'/'nexiquar-store'; BUILD=ROOT/'build'; VERSION='1.2.0'; VERSION_CODE='10'
JDK=pathlib.Path.home()/'tools'/'jdk17'/'bin'; SDK=pathlib.Path.home()/'tools'/'android-sdk'; BT=SDK/'build-tools'/'35.0.0'; AJ=SDK/'platforms'/'android-35'/'android.jar'
def run(c):
 print('+',' '.join(map(str,c))); env=dict(os.environ);env['JAVA_HOME']=str(JDK.parent);env['PATH']=str(JDK)+os.pathsep+env.get('PATH','')
 subprocess.run([str(x) for x in c],check=True,env=env)

def adaptive(logo,canvas):
 from PIL import ImageFilter
 # sfondo: logo ingrandito e sfocato, continua i colori fino ai bordi della maschera
 bg=logo.resize((int(canvas*1.25),int(canvas*1.25))).filter(ImageFilter.GaussianBlur(canvas*0.06))
 bg=bg.crop(((bg.width-canvas)//2,(bg.height-canvas)//2,(bg.width+canvas)//2,(bg.height+canvas)//2)).convert('RGBA')
 # foreground: logo intero dentro la safe zone 66/108, niente crop/zoom
 fg=Image.new('RGBA',(canvas,canvas),(0,0,0,0));art=logo.resize((int(canvas*0.64),int(canvas*0.64)))
 fg.alpha_composite(art,((canvas-art.width)//2,(canvas-art.height)//2))
 return bg,fg
def jre(name):
 base=WS/'nexiquar-drive-app'/'build'/'jre'/name; roots=[p for p in base.iterdir() if p.is_dir()]; return roots[0]
def main():
 if BUILD.exists():shutil.rmtree(BUILD)
 BUILD.mkdir(parents=True);OUT.mkdir(parents=True,exist_ok=True)
 # desktop jar
 cls=BUILD/'classes';cls.mkdir();run([JDK/'javac','-encoding','UTF-8','-d',cls,ROOT/'desktop'/'Main.java'])
 jar_dir=BUILD/'jar';shutil.copytree(cls,jar_dir);shutil.copytree(ROOT/'assets',jar_dir/'assets')
 mf=BUILD/'MANIFEST.MF';mf.write_text('Main-Class: app.nexiquar.suite.Main\n')
 jar=BUILD/'nexiquar-store.jar';run([JDK/'jar','--create','--file',jar,'--manifest',mf,'-C',jar_dir,'.'])
 # linux stage
 stage=BUILD/'linux'/'Nexiquar-Store';stage.mkdir(parents=True)
 shutil.copytree(jre('linux-x64'),stage/'runtime',symlinks=True);shutil.copy(jar,stage/'nexiquar-store.jar');shutil.copy(ROOT/'assets'/'launcher.png',stage/'icon.png')
 sh=stage/'nexiquar-store';sh.write_text('#!/bin/sh\nSELF="$(readlink -f "$0" 2>/dev/null || echo "$0")"\nDIR="$(CDPATH= cd -- "$(dirname -- "$SELF")" && pwd)"\nexec "$DIR/runtime/bin/java" -jar "$DIR/nexiquar-store.jar" "$@"\n');sh.chmod(0o755)
 (stage/'install.sh').write_text('#!/bin/sh\nset -e\nSRC="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"\nDEST="$HOME/.local/opt/nexiquar-store"\nmkdir -p "$DEST" "$HOME/.local/share/applications" "$HOME/.local/share/icons/hicolor/512x512/apps"\ncp -r "$SRC/." "$DEST/"\ncp "$DEST/icon.png" "$HOME/.local/share/icons/hicolor/512x512/apps/nexiquar-store.png"\nprintf "[Desktop Entry]\\nType=Application\\nName=Nexiquar Store\\nComment=Scopri installa e aggiorna le app Nexiquar\\nExec=%s/nexiquar-store\\nIcon=nexiquar-store\\nTerminal=false\\nCategories=Utility;Network;\\n" "$DEST" > "$HOME/.local/share/applications/nexiquar-store.desktop"\nrm -f "$HOME/.local/share/applications/nexiquar-suite-launcher.desktop"\nchmod 755 "$DEST/nexiquar-store" "$DEST/runtime/bin/java"\necho Installato nel menu applicazioni come Nexiquar Store\n');(stage/'install.sh').chmod(0o755)
 (stage/'LEGGIMI.txt').write_text('Nexiquar Store per Linux\nInstallazione nel menu: ./install.sh\nOppure avvio diretto: ./nexiquar-store (runtime incluso).\n')
 tar=OUT/f'Nexiquar-Store-{VERSION}-Linux-x64.tar.gz'
 with tarfile.open(tar,'w:gz') as t:t.add(stage,arcname='Nexiquar-Store')
 # deb (nome pacchetto invariato per aggiornare in place dalla 1.1.5)
 deb=BUILD/'deb';opt=deb/'opt'/'nexiquar-store';shutil.copytree(stage,opt)
 apps=deb/'usr'/'share'/'applications';apps.mkdir(parents=True)
 (apps/'nexiquar-store.desktop').write_text('[Desktop Entry]\nType=Application\nName=Nexiquar Store\nComment=Scopri installa e aggiorna le app Nexiquar\nExec=/opt/nexiquar-store/nexiquar-store\nIcon=nexiquar-store\nTerminal=false\nCategories=Utility;Network;\n')
 icons=deb/'usr'/'share'/'icons'/'hicolor'/'512x512'/'apps';icons.mkdir(parents=True);shutil.copy(ROOT/'assets'/'launcher.png',icons/'nexiquar-store.png')
 (deb/'usr'/'local'/'bin').mkdir(parents=True)
 os.symlink('/opt/nexiquar-store/nexiquar-store',deb/'usr'/'local'/'bin'/'nexiquar-store')
 os.symlink('/opt/nexiquar-store/nexiquar-store',deb/'usr'/'local'/'bin'/'nexiquar-suite-launcher')
 (deb/'DEBIAN').mkdir();kb=sum(p.stat().st_size for p in deb.rglob('*') if p.is_file() and not p.is_symlink())//1024
 (deb/'DEBIAN'/'control').write_text(f'Package: nexiquar-suite-launcher\nVersion: {VERSION}\nSection: utils\nPriority: optional\nArchitecture: amd64\nInstalled-Size: {kb}\nMaintainer: Nexiquar\nDescription: Nexiquar Store - tutte le app Nexiquar\n Scopri installa e aggiorna Drive NexiOffice Quar AI e servizi Nexiquar,\n in stile App Store. Ex Nexiquar Suite Launcher.\n')
 for p in deb.rglob('*'):
  if p.is_symlink():continue
  p.chmod(0o755 if p.is_dir() or os.access(p,os.X_OK) else 0o644)
 run(['dpkg-deb','--build','--root-owner-group',deb,OUT/f'Nexiquar-Store-{VERSION}-Linux-x64.deb'])
 # windows
 wst=BUILD/'windows'/'Nexiquar-Store';wst.mkdir(parents=True)
 shutil.copytree(jre('windows-x64'),wst/'runtime',symlinks=True);shutil.copy(jar,wst/'nexiquar-store.jar');shutil.copy(ROOT/'assets'/'launcher.png',wst/'icon.png')
 (wst/'Nexiquar-Store.bat').write_text('@echo off\r\nstart "" "%~dp0runtime\\bin\\javaw.exe" -jar "%~dp0nexiquar-store.jar"\r\n')
 (wst/'LEGGIMI.txt').write_text('Nexiquar Store per Windows\r\nDoppio clic su Nexiquar-Store.bat. Runtime incluso.\r\nScopri, installa e aggiorna tutte le app Nexiquar.\r\n')
 wz=OUT/f'Nexiquar-Store-{VERSION}-Windows-x64.zip'
 with zipfile.ZipFile(wz,'w',zipfile.ZIP_DEFLATED) as z:
  for p in wst.rglob('*'):
   if p.is_file():z.write(p,p.relative_to(wst.parent))
 # android (package id invariato app.nexiquar.suite, label Nexiquar Store)
 out=BUILD/'android';out.mkdir();cls2=out/'classes';cls2.mkdir()
 run([JDK/'javac','-encoding','UTF-8','-cp',AJ,'-d',cls2,ROOT/'android'/'MainActivity.java',ROOT/'android'/'FileProvider.java'])
 cjar=out/'classes.jar';run([JDK/'jar','--create','--file',cjar,'-C',cls2,'.'])
 run([BT/'d8','--lib',AJ,'--min-api','26','--output',out,cjar])
 res=out/'res';logo=Image.open(ROOT/'assets'/'launcher.png').convert('RGBA')
 for name,px in {'mdpi':48,'hdpi':72,'xhdpi':96,'xxhdpi':144,'xxxhdpi':192}.items():
  d=res/f'mipmap-{name}';d.mkdir(parents=True);canvas=int(px*108/48)
  bg,fg=adaptive(logo,canvas);bg.save(d/'ic_launcher_background.png');fg.save(d/'ic_launcher_foreground.png')
  logo.resize((px,px)).save(d/'ic_launcher.png');logo.resize((px,px)).save(d/'ic_launcher_round.png')
 anyd=res/'mipmap-anydpi-v26';anyd.mkdir(parents=True)
 xml='<?xml version="1.0" encoding="utf-8"?>\n<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android"><background android:drawable="@mipmap/ic_launcher_background"/><foreground android:drawable="@mipmap/ic_launcher_foreground"/></adaptive-icon>\n'
 (anyd/'ic_launcher.xml').write_text(xml);(anyd/'ic_launcher_round.xml').write_text(xml)
 manifest=out/'AndroidManifest.xml';manifest.write_text('''<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="app.nexiquar.suite">
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.REQUEST_INSTALL_PACKAGES"/>
<queries><intent><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent></queries>
<application android:label="Nexiquar Store" android:icon="@mipmap/ic_launcher" android:roundIcon="@mipmap/ic_launcher_round" android:theme="@android:style/Theme.Material.NoActionBar" android:allowBackup="false">
<activity android:name="app.nexiquar.suite.MainActivity" android:exported="true"><intent-filter><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent-filter></activity>
<provider android:name="app.nexiquar.suite.FileProvider" android:authorities="app.nexiquar.suite.files" android:exported="false" android:grantUriPermissions="true"/>
</application></manifest>''')
 run([BT/'aapt2','compile','--dir',res,'-o',out/'res.zip'])
 unsigned=out/'unsigned.apk';run([BT/'aapt2','link','-o',unsigned,'-I',AJ,'--manifest',manifest,'--min-sdk-version','26','--target-sdk-version','35','--version-code',VERSION_CODE,'--version-name',VERSION,out/'res.zip'])
 with zipfile.ZipFile(unsigned,'a',zipfile.ZIP_DEFLATED) as z:
  z.write(out/'classes.dex','classes.dex')
  for p in sorted((ROOT/'assets').glob('*.png')):z.write(p,'assets/'+p.name)
 aligned=out/'aligned.apk';run([BT/'zipalign','-f','4',unsigned,aligned])
 apk=OUT/f'Nexiquar-Store-{VERSION}-Android.apk'
 ks=WS/'nexiquar-drive-app'/'build'/'nexiquar-drive.keystore'
 run([BT/'apksigner','sign','--ks',ks,'--ks-pass','pass:nexiquar-drive','--key-pass','pass:nexiquar-drive','--out',apk,aligned])
 run([BT/'apksigner','verify','--print-certs',apk])
 idsig=OUT/(apk.name+'.idsig')
 if idsig.exists():idsig.unlink()
 # alias per auto-aggiornamento (vedi docstring)
 mains=[apk,OUT/f'Nexiquar-Store-{VERSION}-Linux-x64.deb',tar,wz]
 aliases=[]
 for p in mains:
  old=OUT/p.name.replace('Nexiquar-Store-','Nexiquar-Suite-Launcher-',1)
  shutil.copyfile(p,old);aliases.append(old)
 for p in [apk,OUT/f'Nexiquar-Store-{VERSION}-Linux-x64.deb',wz]:
  plain=OUT/p.name.replace(f'Nexiquar-Store-{VERSION}-','Nexiquar-Store-',1)
  shutil.copyfile(p,plain);aliases.append(plain)
 # sums
 lines=[]
 for p in sorted(mains+aliases,key=lambda x:x.name):
  lines.append(f"{hashlib.sha256(p.read_bytes()).hexdigest()}  {p.name}")
 (OUT/'SHA256SUMS.txt').write_text('\n'.join(lines)+'\n')
 print('\n'.join(lines))
if __name__=='__main__':main()
