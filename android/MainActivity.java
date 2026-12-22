package app.nexiquar.suite;
import android.app.*; import android.content.*; import android.graphics.*; import android.graphics.drawable.*;
import android.net.Uri; import android.os.*; import android.text.*; import android.view.*; import android.widget.*;
import java.io.*; import java.net.*; import java.util.*; import java.util.regex.*;

/** Nexiquar Store — store stile App Store per le app Nexiquar (ex Suite Launcher). */
public class MainActivity extends Activity {
 static final String VERSION="1.2.0";
 record App(String name,String desc,String longDesc,String category,double rating,String size,
            String icon,String repo,String pkg,String web,String pat){}
 static final List<String> CATEGORIES=List.of("Produttività","AI","Social","Media","Giochi","Utility");
 static final List<App> APPS=List.of(
  new App("Nexiquar Drive","File cifrati NexiCloud","Il tuo cloud Nexiquar nativo: file cifrati su Telegram Cloud, cartelle, ricerca, preferiti, cestino e anteprima di immagini, documenti, PDF, audio e video. Login con l'account Nexiquar e aggiornamenti dall'app.","Produttività",4.8,"48 MB","drive","Nexiquar-Drive-App","app.nexiquar.drive","https://nexicloud.netlify.app/drive",".*Android\\.apk"),
  new App("NexiWord Mini","Documenti NexiOffice","Editor di documenti NexiOffice in stile Liquid Glass: scrivi e salva in DOCX, apri i file da \"Apri con…\", salvataggio automatico su NexiDrive e sblocco con la password del tuo account Nexiquar.","Produttività",4.7,"18 MB","nexiword","NexiWord","app.nexiquar.nexiword.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiDeck Mini","Presentazioni NexiOffice","Presentazioni NexiOffice: diapositive e temi, file PPTX da \"Apri con…\", salvataggio automatico su NexiDrive con il tuo account Nexiquar.","Produttività",4.6,"18 MB","nexideck","NexiDeck","app.nexiquar.nexideck.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiGrid Mini","Fogli NexiOffice","Fogli di calcolo NexiOffice: formule e tabelle, file XLSX e CSV da \"Apri con…\", salvataggio automatico su NexiDrive e sblocco con la password dell'account Nexiquar.","Produttività",4.6,"18 MB","nexigrid","NexiGrid","app.nexiquar.nexigrid.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiPDF Mini","PDF NexiOffice","Leggi e annota i PDF con NexiOffice: anteprima veloce da \"Apri con…\", tutto sincronizzato su NexiDrive con il tuo account Nexiquar.","Produttività",4.7,"18 MB","nexipdf","NexiPDF","app.nexiquar.nexipdf.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("Quar AI","AI Nexiquar + NexiAgent","L'assistente AI di Nexiquar: chat con NexiAgent e altre AI gratuite, accesso con account Nexiquar o Telegram, picker dei file NexiDrive e interfaccia Liquid Glass.","AI",4.9,"20 MB","quar","Quar-AI-App","app.nexiquar.quar","https://quar-ai.netlify.app",".*Android\\.apk"),
  new App("NexiAgent","AI ufficiale Nexiquar","NexiAgent è il modello ufficiale Nexiquar: un ibrido con nucleo proprio che decide e moduli gratuiti per scrivere, programmare e creare immagini, audio e video. Sempre gratuito.","AI",4.8,"8 MB","agent","Nexiquar-Web-Apps","app.nexiquar.agentweb","https://nexiagent-chat.netlify.app","NexiAgent-.*Android\\.apk"),
  new App("Orbli","Social Nexiquar","Il social di Nexiquar: post, foto, video e stati salvati su Telegram Cloud, con un unico login Nexiquar per tutta la suite.","Social",4.7,"8 MB","orbli","Nexiquar-Web-Apps","app.nexiquar.orbli","https://orbli.netlify.app","Orbli-.*Android\\.apk"),
  new App("LinkLoopChat","Chat Nexiquar","Messaggistica Nexiquar: chat con gli amici con lo stesso account Nexiquar di tutta la suite, messaggi e immagini su Telegram Cloud.","Social",4.5,"8 MB","linkloop","Nexiquar-Web-Apps","app.nexiquar.linkloop","https://linkloopchat.netlify.app","LinkLoopChat-.*Android\\.apk"),
  new App("Nexiquar TV","TV e video Nexiquar","TV e video nella suite Nexiquar: canali e contenuti da guardare con il tuo account Nexiquar, in un'app leggera con anteprima offline.","Media",4.6,"8 MB","tv","Nexiquar-Web-Apps","app.nexiquar.tv","https://nexicloud.netlify.app/tv/","NexiquarTV-.*Android\\.apk"),
  new App("NexiMusic","Musica Nexiquar","La musica nella suite Nexiquar: ascolta e organizza i tuoi brani con il login unico Nexiquar.","Media",4.6,"8 MB","music","Nexiquar-Web-Apps","app.nexiquar.music","https://nexicloud.netlify.app/music/","NexiMusic-.*Android\\.apk"),
  new App("NexiMaps","Mappe Nexiquar","Mappe e luoghi nella suite Nexiquar: cerca posti, orientati e pianifica con il tuo account Nexiquar.","Utility",4.5,"8 MB","maps","Nexiquar-Web-Apps","app.nexiquar.maps","https://nexicloud.netlify.app/maps/","NexiMaps-.*Android\\.apk"),
  new App("NexiMeet","Videochiamate Nexiquar","Videochiamate con gli amici della suite Nexiquar: crea una stanza e parla faccia a faccia con il login unico Nexiquar.","Social",4.5,"8 MB","meet","Nexiquar-Web-Apps","app.nexiquar.meet","https://nexicloud.netlify.app/meet/","NexiMeet-.*Android\\.apk"),
  new App("NexiWeather","Meteo Nexiquar","Previsioni meteo chiare e veloci nella suite Nexiquar, con il tuo account e anteprima offline.","Utility",4.6,"8 MB","weather","Nexiquar-Web-Apps","app.nexiquar.weather","https://nexicloud.netlify.app/weather/","NexiWeather-.*Android\\.apk"),
  new App("NexiDev","Sviluppo Nexiquar","Strumenti per sviluppatori nella suite Nexiquar: progetti, codice e risorse dev con il login unico Nexiquar.","Utility",4.7,"8 MB","dev","Nexiquar-Web-Apps","app.nexiquar.dev","https://nexicloud.netlify.app/apps/dev/","NexiDev-.*Android\\.apk"),
  new App("NexiDocs","Documenti Nexiquar","Documenti nella suite Nexiquar: crea e modifica testi nel cloud, collegati a NexiDrive e al tuo account Nexiquar.","Produttività",4.6,"8 MB","docs","Nexiquar-Web-Apps","app.nexiquar.docs","https://nexicloud.netlify.app/docs/","NexiDocs-.*Android\\.apk"),
  new App("Nexibot","Caccia alle Orbite","Nexibot: Caccia alle Orbite — il gioco Nexiquar nella città manga di Piazza Nexiquar: storia, missioni, mini-giochi, battaglie e online con gli amici tramite codice stanza. Edizioni TOPPISSIMO e Ottimizzata con salvataggi condivisi.","Giochi",5.0,"180 MB","nexibot","Nexiquar-Launcher","app.nexiquar.launcher","https://nexibot-game.netlify.app",".*Android\\.apk")
 );
 /** Lo Store stesso, per l'auto-aggiornamento. Il pattern accetta sia il nuovo
     nome Nexiquar-Store-* sia il vecchio Nexiquar-Suite-Launcher-*. */
 static final App STORE=new App("Nexiquar Store","Tutte le app Nexiquar","Nexiquar Store: scopri, installa e aggiorna tutte le app Nexiquar da un unico posto, in stile App Store.","Utility",5.0,"3 MB","launcher","Nexiquar-Suite-Launcher","","",
   "(Nexiquar-Store|Nexiquar-Suite-Launcher)-[0-9.]+-Android\\.apk");

 static final int TEXT=Color.rgb(0x1D,0x1D,0x1F), SUB=Color.rgb(0x6E,0x6E,0x73),
   BLUE=Color.rgb(0x00,0x71,0xE3), PILL=Color.rgb(0xF0,0xF0,0xF5), LINE=Color.rgb(0xE3,0xE3,0xE8);
 TextView status; SharedPreferences prefs;
 LinearLayout contentBox; LinearLayout tabBar;
 String tab="scopri", selCategory=CATEGORIES.get(0), query="";
 App detailApp=null; String backTab="scopri";

 int dp(int v){return (int)(v*getResources().getDisplayMetrics().density);}
 GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
 TextView tv(String s,int size,int color,boolean bold){
   TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
   if(bold)t.setTypeface(Typeface.DEFAULT_BOLD);return t;
 }
 Button pill(String text,boolean solid){
   Button b=new Button(this);b.setText(text);b.setAllCaps(false);
   b.setTextSize(14);b.setTypeface(Typeface.DEFAULT_BOLD);
   b.setTextColor(solid?Color.WHITE:BLUE);
   b.setBackground(round(solid?BLUE:PILL,20));
   b.setPadding(dp(20),dp(6),dp(20),dp(6));b.setMinHeight(dp(34));b.setMinimumHeight(dp(34));
   return b;
 }
 ImageView iconView(App a,int sizeDp){
   ImageView iv=new ImageView(this);
   try(var in=getAssets().open(a.icon()+".png")){iv.setImageBitmap(BitmapFactory.decodeStream(in));}catch(Exception ignored){}
   iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
   iv.setClipToOutline(true);
   iv.setOutlineProvider(new ViewOutlineProvider(){
     public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(sizeDp)/4f);}
   });
   iv.setLayoutParams(new LinearLayout.LayoutParams(dp(sizeDp),dp(sizeDp)));
   return iv;
 }
 boolean installed(App a){
   if(a==STORE)return true;
   if(!a.pkg().isEmpty()&&getPackageManager().getLaunchIntentForPackage(a.pkg())!=null)return true;
   return prefs.contains(a.name());
 }
 String fmt(double r){return String.format(Locale.ITALIAN,"%.1f",r);}

 protected void onCreate(Bundle b){super.onCreate(b);prefs=getSharedPreferences("suite",0);
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);
  ScrollView sv=new ScrollView(this);sv.setFillViewport(true);
  contentBox=new LinearLayout(this);contentBox.setOrientation(1);
  contentBox.setPadding(dp(20),dp(28),dp(20),dp(24));
  sv.addView(contentBox);
  root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
  status=tv("Pronto",12,SUB,false);status.setPadding(dp(20),dp(4),dp(20),dp(4));
  root.addView(status);
  tabBar=new LinearLayout(this);tabBar.setBackgroundColor(Color.rgb(0xF9,0xF9,0xFB));
  tabBar.setPadding(0,dp(6),0,dp(10));
  String[][] tabs={{"scopri","⌂\nScopri"},{"categorie","▦\nCategorie"},{"aggiornamenti","⬆\nAggiornamenti"},{"cerca","⌕\nCerca"}};
  for(String[] t:tabs){
    Button btn=new Button(this);btn.setText(t[1]);btn.setAllCaps(false);btn.setTextSize(11);
    btn.setBackgroundColor(Color.TRANSPARENT);btn.setTag(t[0]);
    btn.setOnClickListener(v->{tab=t[0];detailApp=null;show();});
    tabBar.addView(btn,new LinearLayout.LayoutParams(0,-2,1));
  }
  root.addView(tabBar);
  setContentView(root);show();
 }
 void paintTabs(){
  for(int i=0;i<tabBar.getChildCount();i++){
    Button btn=(Button)tabBar.getChildAt(i);
    boolean sel=btn.getTag().equals(tab)||(tab.equals("dettaglio")&&btn.getTag().equals(backTab));
    btn.setTextColor(sel?BLUE:SUB);
  }
 }
 void show(){
  paintTabs();contentBox.removeAllViews();
  switch(tab){
    case "categorie"->categoriesView();
    case "aggiornamenti"->updatesView();
    case "cerca"->searchView();
    case "dettaglio"->detailView(detailApp);
    default->discoverView();
  }
  ((ScrollView)contentBox.getParent()).scrollTo(0,0);
 }
 void title(String t,String sub){
  contentBox.addView(tv(t,32,TEXT,true));
  if(sub!=null)contentBox.addView(tv(sub,14,SUB,false));
  View sep=new View(this);sep.setBackgroundColor(LINE);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(1));lp.topMargin=dp(12);lp.bottomMargin=dp(6);
  contentBox.addView(sep,lp);
 }
 void section(String t){
  TextView s=tv(t,20,TEXT,true);s.setPadding(0,dp(16),0,dp(4));contentBox.addView(s);
 }
 void discoverView(){
  title("Scopri","Le app Nexiquar in evidenza");
  App hero=APPS.stream().filter(a->a.name().equals("Nexibot")).findFirst().orElse(APPS.get(0));
  LinearLayout h=new LinearLayout(this);h.setOrientation(1);h.setPadding(dp(18),dp(18),dp(18),dp(18));
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,
    new int[]{Color.rgb(0x5E,0x35,0xB1),Color.rgb(0x00,0x89,0xC7)});
  bg.setCornerRadius(dp(20));h.setBackground(bg);
  h.addView(tv("IN EVIDENZA · GIOCHI",11,Color.argb(210,255,255,255),true));
  LinearLayout hr=new LinearLayout(this);hr.setGravity(Gravity.CENTER_VERTICAL);hr.setPadding(0,dp(8),0,0);
  LinearLayout ht=new LinearLayout(this);ht.setOrientation(1);
  ht.addView(tv(hero.name()+" — "+hero.desc(),21,Color.WHITE,true));
  ht.addView(tv("Storia, missioni e online con gli amici in Piazza Nexiquar.",13,Color.argb(230,255,255,255),false));
  hr.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
  hr.addView(iconView(hero,76));
  h.addView(hr);
  LinearLayout.LayoutParams hlp=new LinearLayout.LayoutParams(-1,-2);hlp.topMargin=dp(10);
  h.setLayoutParams(hlp);
  h.setOnClickListener(v->openDetail(hero));
  contentBox.addView(h);
  section("App Nexiquar");
  for(App a:APPS)contentBox.addView(row(a,false));
 }
 void categoriesView(){
  title("Categorie","Sfoglia le app per categoria");
  HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);
  LinearLayout chips=new LinearLayout(this);chips.setPadding(0,dp(8),0,dp(4));
  for(String c:CATEGORIES){
    Button b=pill(c,c.equals(selCategory));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.rightMargin=dp(8);
    b.setLayoutParams(lp);
    b.setOnClickListener(v->{selCategory=c;show();});
    chips.addView(b);
  }
  hsv.addView(chips);contentBox.addView(hsv);
  section(selCategory);
  boolean any=false;
  for(App a:APPS)if(a.category().equals(selCategory)){contentBox.addView(row(a,false));any=true;}
  if(!any)contentBox.addView(tv("Nessuna app in questa categoria.",14,SUB,false));
 }
 void updatesView(){
  title("Aggiornamenti","App installate e aggiornamento dello Store");
  contentBox.addView(row(STORE,true));
  List<App> inst=new ArrayList<>();
  for(App a:APPS)if(installed(a))inst.add(a);
  if(inst.isEmpty()){
    TextView e=tv("Nessuna app installata dallo Store su questo telefono.\nVai in Scopri e tocca Ottieni per installarne una.",14,SUB,false);
    e.setPadding(0,dp(16),0,0);contentBox.addView(e);
  }else{
    section("Installate");
    for(App a:inst)contentBox.addView(row(a,true));
  }
 }
 void searchView(){
  title("Cerca",null);
  EditText et=new EditText(this);et.setHint("App, categorie…");et.setSingleLine(true);
  et.setBackground(round(PILL,12));et.setPadding(dp(14),dp(10),dp(14),dp(10));et.setTextSize(16);
  et.setText(query);et.setSelection(query.length());
  LinearLayout results=new LinearLayout(this);results.setOrientation(1);
  Runnable fill=()->{
    results.removeAllViews();
    String q=query.toLowerCase(Locale.ITALIAN);boolean any=false;
    for(App a:APPS)if(q.isEmpty()||(a.name()+" "+a.desc()+" "+a.category()).toLowerCase(Locale.ITALIAN).contains(q)){
      results.addView(row(a,false));any=true;}
    if(!any)results.addView(tv("Nessuna app trovata.",14,SUB,false));
  };
  et.addTextChangedListener(new TextWatcher(){
    public void afterTextChanged(Editable s){query=s.toString().trim();fill.run();}
    public void beforeTextChanged(CharSequence s,int a,int b,int c){}
    public void onTextChanged(CharSequence s,int a,int b,int c){}
  });
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(10);lp.bottomMargin=dp(8);
  contentBox.addView(et,lp);contentBox.addView(results);fill.run();
 }
 void openDetail(App a){if(!tab.equals("dettaglio"))backTab=tab;detailApp=a;tab="dettaglio";show();}
 /** Riga stile iOS/App Store: icona, nome, sottotitolo, pillola Ottieni/Apri. */
 View row(App a,boolean updateMode){
  LinearLayout wrap=new LinearLayout(this);wrap.setOrientation(1);
  LinearLayout r=new LinearLayout(this);r.setGravity(Gravity.CENTER_VERTICAL);
  r.setPadding(0,dp(10),0,dp(10));
  r.addView(iconView(a,60));
  LinearLayout mid=new LinearLayout(this);mid.setOrientation(1);mid.setPadding(dp(12),0,dp(8),0);
  mid.addView(tv(a.name(),16,TEXT,true));
  String sub=a==STORE?"Versione "+VERSION+" installata":a.desc()+(prefs.contains(a.name())?"  ·  "+prefs.getString(a.name(),""):"");
  TextView d=tv(sub,13,SUB,false);d.setMaxLines(1);d.setEllipsize(TextUtils.TruncateAt.END);mid.addView(d);
  mid.addView(tv(a.category()+"  ·  ★ "+fmt(a.rating()),12,SUB,false));
  r.addView(mid,new LinearLayout.LayoutParams(0,-2,1));
  Button b;
  if(updateMode||a==STORE){b=pill("Aggiorna",false);b.setOnClickListener(v->install(a,b));}
  else if(installed(a)){b=pill("Apri",false);b.setOnClickListener(v->open(a));}
  else{b=pill("Ottieni",false);b.setOnClickListener(v->install(a,b));}
  r.addView(b);
  wrap.addView(r);
  View sep=new View(this);sep.setBackgroundColor(LINE);
  LinearLayout.LayoutParams slp=new LinearLayout.LayoutParams(-1,dp(1));slp.leftMargin=dp(72);
  wrap.addView(sep,slp);
  if(a!=STORE)wrap.setOnClickListener(v->openDetail(a));
  return wrap;
 }
 void detailView(App a){
  if(a==null){discoverView();return;}
  Button back=new Button(this);back.setText("‹  Indietro");back.setAllCaps(false);
  back.setTextColor(BLUE);back.setTextSize(16);back.setBackgroundColor(Color.TRANSPARENT);
  back.setGravity(Gravity.START);back.setPadding(0,0,0,dp(8));
  back.setOnClickListener(v->{tab=backTab;detailApp=null;show();});
  contentBox.addView(back,new LinearLayout.LayoutParams(-2,-2));
  LinearLayout head=new LinearLayout(this);head.setGravity(Gravity.CENTER_VERTICAL);
  head.addView(iconView(a,110));
  LinearLayout ht=new LinearLayout(this);ht.setOrientation(1);ht.setPadding(dp(16),0,0,0);
  ht.addView(tv(a.name(),24,TEXT,true));
  ht.addView(tv(a.desc(),15,SUB,false));
  ht.addView(tv("Nexiquar",14,BLUE,false));
  LinearLayout btns=new LinearLayout(this);btns.setPadding(0,dp(12),0,0);
  if(installed(a)){
    Button open=pill("Apri",true);open.setOnClickListener(v->open(a));btns.addView(open);
    Button up=pill("Aggiorna",false);up.setOnClickListener(v->install(a,up));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.leftMargin=dp(8);up.setLayoutParams(lp);
    btns.addView(up);
  }else{
    Button get=pill("Ottieni",true);get.setOnClickListener(v->install(a,get));btns.addView(get);
  }
  ht.addView(btns);
  head.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
  contentBox.addView(head);
  // Meta row stile App Store (scorrevole)
  HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);
  LinearLayout meta=new LinearLayout(this);meta.setPadding(0,dp(16),0,dp(16));
  meta.addView(metaCell(fmt(a.rating())+" ★","VALUTAZIONI"));
  meta.addView(metaCell("4+","ETÀ"));
  meta.addView(metaCell(a.category(),"CATEGORIA"));
  meta.addView(metaCell("Nexiquar","SVILUPPATORE"));
  meta.addView(metaCell("IT","LINGUA"));
  meta.addView(metaCell(a.size(),"DIMENSIONI"));
  hsv.addView(meta);
  LinearLayout.LayoutParams mlp=new LinearLayout.LayoutParams(-1,-2);mlp.topMargin=dp(14);
  contentBox.addView(hsv,mlp);
  View sep=new View(this);sep.setBackgroundColor(LINE);contentBox.addView(sep,new LinearLayout.LayoutParams(-1,dp(1)));
  section("Anteprima");
  HorizontalScrollView shsv=new HorizontalScrollView(this);shsv.setHorizontalScrollBarEnabled(false);
  LinearLayout shots=new LinearLayout(this);
  String[] caps={a.desc(),"Interfaccia Liquid Glass","Account Nexiquar unico"};
  for(int i=0;i<3;i++)shots.addView(shot(a,i,caps[i]));
  shsv.addView(shots);contentBox.addView(shsv);
  section("Descrizione");
  contentBox.addView(tv(a.longDesc(),15,TEXT,false));
  section("Informazioni");
  contentBox.addView(tv("Sviluppatore: Nexiquar\nCategoria: "+a.category()
    +"\nCompatibilità: Android, Linux, Windows\nLingua: Italiano\nClassificazione età: 4+\nPrezzo: Gratis",13,SUB,false));
 }
 View metaCell(String value,String label){
  LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setGravity(Gravity.CENTER);
  c.setPadding(dp(14),0,dp(14),0);
  TextView v=tv(value,16,TEXT,true);v.setGravity(Gravity.CENTER);c.addView(v);
  TextView l=tv(label,10,SUB,true);l.setGravity(Gravity.CENTER);c.addView(l);
  return c;
 }
 /** Screenshot generato: gradiente + icona + mock UI. */
 View shot(App a,int idx,String caption){
  int[][] cols={{0x5E35B1,0x0089C7},{0x0089C7,0xC2185B},{0xC2185B,0x5E35B1}};
  LinearLayout s=new LinearLayout(this);s.setOrientation(1);s.setGravity(Gravity.CENTER_HORIZONTAL);
  s.setPadding(dp(14),dp(14),dp(14),dp(14));
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,
    new int[]{0xFF000000|cols[idx%3][0],0xFF000000|cols[idx%3][1]});
  bg.setCornerRadius(dp(20));s.setBackground(bg);
  View bar=new View(this);bar.setBackground(round(Color.argb(70,255,255,255),10));
  s.addView(bar,new LinearLayout.LayoutParams(-1,dp(26)));
  ImageView iv=iconView(a,72);
  LinearLayout.LayoutParams ilp=new LinearLayout.LayoutParams(dp(72),dp(72));ilp.topMargin=dp(26);
  iv.setLayoutParams(ilp);s.addView(iv);
  TextView n=tv(a.name(),15,Color.WHITE,true);n.setGravity(Gravity.CENTER);n.setPadding(0,dp(12),0,0);s.addView(n);
  TextView c=tv(caption,11,Color.argb(235,255,255,255),false);c.setGravity(Gravity.CENTER);s.addView(c);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(dp(170),dp(300));lp.rightMargin=dp(12);
  s.setLayoutParams(lp);
  return s;
 }

 // ---------- Azioni (install da GitHub Releases, invariato) ----------
 void open(App a){
  if(!a.pkg().isEmpty()){Intent i=getPackageManager().getLaunchIntentForPackage(a.pkg());if(i!=null){startActivity(i);return;}}
  startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(a.web())));
 }
 String http(String url)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);try(var in=c.getInputStream()){return new String(in.readAllBytes());}}
 void install(App a,Button btn){btn.setEnabled(false);status.setText("Controllo GitHub "+a.name()+"…");
  new Thread(()->{try{
   String tag="",name=null,url=null;
   try{
    String json=http("https://api.github.com/repos/Informatibotweb/"+a.repo()+"/releases/latest");
    Matcher tm=Pattern.compile("\"tag_name\"\\s*:\\s*\"([^\"]+)\"").matcher(json);tag=tm.find()?tm.group(1):"";
    // Match the filename inside each asset download URL. Pairing the first
    // "name" in the release JSON with the first URL paired the release title
    // with the Android asset and then skipped it (APK non trovato).
    // Per lo Store preferisci il nuovo nome Nexiquar-Store-* se ci sono entrambi.
    Matcher m=Pattern.compile("\"browser_download_url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
    while(m.find()){String u=m.group(1).replace("\\/","/");String n=URLDecoder.decode(u.substring(u.lastIndexOf('/')+1),"UTF-8");
      if(n.matches(a.pat())){if(name==null||n.startsWith("Nexiquar-Store-")){name=n;url=u;}
        if(!name.contains("Mini-1.1")&&!name.startsWith("Nexiquar-Suite-Launcher-"))break;}}
   }catch(Exception ignored){}
   if(url==null&&a.repo().equals("Nexiquar-Suite-Launcher")){name="Nexiquar-Store-Android.apk";url="https://github.com/Informatibotweb/Nexiquar-Suite-Launcher/releases/latest/download/"+name;tag="latest";}
   if(url==null)throw new IOException("APK non trovato in "+a.repo());
   File out=new File(getExternalFilesDir(null),name);
   final String fname=name;
   runOnUiThread(()->status.setText("Scarico "+fname+"…"));
   HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var in=c.getInputStream();var o=new FileOutputStream(out)){in.transferTo(o);}
   final String ftag=tag;if(a!=STORE)prefs.edit().putString(a.name(),ftag).apply();
   Uri uri=Uri.parse("content://app.nexiquar.suite.files/"+Uri.encode(name));
   Intent i=new Intent(Intent.ACTION_VIEW);i.setDataAndType(uri,"application/vnd.android.package-archive");i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_ACTIVITY_NEW_TASK);
   runOnUiThread(()->{status.setText("Installa "+a.name()+" "+ftag);btn.setEnabled(true);show();startActivity(i);});
  }catch(Exception e){runOnUiThread(()->{status.setText("Errore: "+e.getMessage());btn.setEnabled(true);});}}).start();
 }
 public void onBackPressed(){
  if(tab.equals("dettaglio")){tab=backTab;detailApp=null;show();}
  else super.onBackPressed();
 }
}
