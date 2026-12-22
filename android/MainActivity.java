package app.nexiquar.suite;
import android.app.*; import android.content.*; import android.graphics.*; import android.graphics.drawable.*; import android.net.Uri; import android.os.*; import android.view.*; import android.widget.*;
import java.io.*; import java.net.*; import java.util.*; import java.util.regex.*;
public class MainActivity extends Activity {
 record App(String name,String desc,String icon,String repo,String pkg,String web,String pat){}
 static final List<App> APPS=List.of(
  new App("Nexiquar Drive","File cifrati NexiCloud","drive","Nexiquar-Drive-App","app.nexiquar.drive","https://nexicloud.netlify.app/drive",".*Android\\.apk"),
  new App("NexiWord Mini","Documenti","nexiword","NexiWord","app.nexiquar.nexiword.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiDeck Mini","Presentazioni","nexideck","NexiDeck","app.nexiquar.nexideck.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiGrid Mini","Fogli","nexigrid","NexiGrid","app.nexiquar.nexigrid.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("NexiPDF Mini","PDF","nexipdf","NexiPDF","app.nexiquar.nexipdf.mini","https://nexicloud.netlify.app/nexioffice.html",".*Mini.*Android\\.apk"),
  new App("Quar AI","AI Nexiquar","quar","Quar-AI-App","app.nexiquar.quar","https://quar-ai.netlify.app",".*Android\\.apk"),
  new App("NexiAgent","AI ufficiale Nexiquar","agent","Nexiquar-Web-Apps","app.nexiquar.agentweb","https://nexiagent-chat.netlify.app","NexiAgent-.*Android\\.apk"),
  new App("Orbli","Social Nexiquar","orbli","Nexiquar-Web-Apps","app.nexiquar.orbli","https://orbli.netlify.app","Orbli-.*Android\\.apk"),
  new App("LinkLoopChat","Chat Nexiquar","linkloop","Nexiquar-Web-Apps","app.nexiquar.linkloop","https://linkloopchat.netlify.app","LinkLoopChat-.*Android\\.apk"),
  new App("Nexiquar TV","TV e video Nexiquar","tv","Nexiquar-Web-Apps","app.nexiquar.tv","https://nexicloud.netlify.app/tv/","NexiquarTV-.*Android\\.apk"),
  new App("NexiMusic","Musica Nexiquar","music","Nexiquar-Web-Apps","app.nexiquar.music","https://nexicloud.netlify.app/music/","NexiMusic-.*Android\\.apk"),
  new App("NexiMail","Email Nexiquar","mail","Nexiquar-Web-Apps","app.nexiquar.mail","https://nexicloud.netlify.app/mail/","NexiMail-.*Android\\.apk"),
  new App("NexiMaps","Mappe Nexiquar","maps","Nexiquar-Web-Apps","app.nexiquar.maps","https://nexicloud.netlify.app/maps/","NexiMaps-.*Android\\.apk"),
  new App("NexiMeet","Videochiamate Nexiquar","meet","Nexiquar-Web-Apps","app.nexiquar.meet","https://nexicloud.netlify.app/meet/","NexiMeet-.*Android\\.apk"),
  new App("NexiWeather","Meteo Nexiquar","weather","Nexiquar-Web-Apps","app.nexiquar.weather","https://nexicloud.netlify.app/weather/","NexiWeather-.*Android\\.apk"),
  new App("NexiDev","Sviluppo Nexiquar","dev","Nexiquar-Web-Apps","app.nexiquar.dev","https://nexicloud.netlify.app/apps/dev/","NexiDev-.*Android\\.apk"),
  new App("NexiDocs","Documenti Nexiquar","docs","Nexiquar-Web-Apps","app.nexiquar.docs","https://nexicloud.netlify.app/docs/","NexiDocs-.*Android\\.apk"),
  new App("Nexibot","Caccia alle Orbite","nexibot","Nexiquar-Launcher","app.nexiquar.launcher","https://nexibot-game.netlify.app",".*Android\\.apk")
 );
 TextView status; SharedPreferences prefs;
 int dp(int v){return (int)(v*getResources().getDisplayMetrics().density);}
 GradientDrawable glass(int alpha){GradientDrawable d=new GradientDrawable();d.setColor(Color.argb(alpha,255,255,255));d.setCornerRadius(dp(24));d.setStroke(dp(1),Color.argb(190,255,255,255));return d;}
 protected void onCreate(Bundle b){super.onCreate(b);prefs=getSharedPreferences("suite",0);
  ScrollView sv=new ScrollView(this); LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(18),dp(24),dp(18),dp(24));
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{Color.rgb(88,28,135),Color.rgb(8,145,178)}); sv.setBackground(bg);
  TextView title=new TextView(this);title.setText("Nexiquar Suite\nTutte le app NX");title.setTextColor(Color.WHITE);title.setTextSize(30);title.setTypeface(Typeface.DEFAULT_BOLD);root.addView(title);
  status=new TextView(this);status.setText("Installa, aggiorna e apri le app Nexiquar");status.setTextColor(Color.WHITE);status.setPadding(0,dp(8),0,dp(14));root.addView(status);
  for(App a:APPS)root.addView(card(a));
  Button upd=new Button(this);upd.setText("⬆ Aggiorna Launcher");upd.setBackground(glass(90));upd.setTextColor(Color.WHITE);
  upd.setOnClickListener(v->install(new App("Launcher","","launcher","Nexiquar-Suite-Launcher","","","Nexiquar-Suite-Launcher-[0-9.]+-Android\\.apk"),upd));root.addView(upd);
  sv.addView(root);setContentView(sv);
 }
 View card(App a){
  LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(dp(14),dp(14),dp(14),dp(14));p.setBackground(glass(55));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=dp(12);p.setLayoutParams(lp);
  LinearLayout row=new LinearLayout(this);
  ImageView iv=new ImageView(this);try(var in=getAssets().open(a.icon()+".png")){iv.setImageBitmap(BitmapFactory.decodeStream(in));}catch(Exception ignored){}
  row.addView(iv,new LinearLayout.LayoutParams(dp(64),dp(64)));
  TextView t=new TextView(this);t.setText(a.name()+"\n"+a.desc()+"  "+prefs.getString(a.name(),""));t.setTextColor(Color.WHITE);t.setTextSize(17);t.setPadding(dp(12),0,0,0);row.addView(t);p.addView(row);
  LinearLayout btns=new LinearLayout(this);
  Button open=new Button(this);open.setText("Apri");open.setBackground(glass(100));open.setTextColor(Color.WHITE);open.setOnClickListener(v->open(a));btns.addView(open);
  if(!a.repo().isEmpty()){Button ins=new Button(this);ins.setText(prefs.contains(a.name())?"Aggiorna":"Installa");ins.setBackground(glass(100));ins.setTextColor(Color.WHITE);ins.setOnClickListener(v->install(a,ins));btns.addView(ins);}
  p.addView(btns);return p;
 }
 void open(App a){
  if(!a.pkg().isEmpty()){Intent i=getPackageManager().getLaunchIntentForPackage(a.pkg());if(i!=null){startActivity(i);return;}}
  startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(a.web())));
 }
 String http(String url)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setRequestProperty("User-Agent","NexiquarSuite/1.1.2");try(var in=c.getInputStream()){return new String(in.readAllBytes());}}
 void install(App a,Button btn){btn.setEnabled(false);status.setText("Controllo GitHub "+a.name()+"…");
  new Thread(()->{try{
   String tag="",name=null,url=null;
   try{
    String json=http("https://api.github.com/repos/Informatibotweb/"+a.repo()+"/releases/latest");
    Matcher tm=Pattern.compile("\"tag_name\"\\s*:\\s*\"([^\"]+)\"").matcher(json);tag=tm.find()?tm.group(1):"";
    // Match the filename inside each asset download URL. Pairing the first
    // "name" in the release JSON with the first URL paired the release title
    // with the Android asset and then skipped it (APK non trovato).
    Matcher m=Pattern.compile("\"browser_download_url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
    while(m.find()){String u=m.group(1).replace("\\/","/");String n=URLDecoder.decode(u.substring(u.lastIndexOf('/')+1),"UTF-8");if(n.matches(a.pat())){name=n;url=u;if(!name.contains("Mini-1.1"))break;}}
   }catch(Exception ignored){}
   if(url==null&&a.repo().equals("Nexiquar-Suite-Launcher")){name="Nexiquar-Suite-Launcher-Android.apk";url="https://github.com/Informatibotweb/Nexiquar-Suite-Launcher/releases/latest/download/"+name;tag="latest";}
   if(url==null)throw new IOException("APK non trovato in "+a.repo());
   File out=new File(getExternalFilesDir(null),name);
   final String fname=name;
   runOnUiThread(()->status.setText("Scarico "+fname+"…"));
   HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setRequestProperty("User-Agent","NexiquarSuite/1.1.2");
   try(var in=c.getInputStream();var o=new FileOutputStream(out)){in.transferTo(o);}
   final String ftag=tag; prefs.edit().putString(a.name(),ftag).apply();
   Uri uri=Uri.parse("content://app.nexiquar.suite.files/"+Uri.encode(name));
   Intent i=new Intent(Intent.ACTION_VIEW);i.setDataAndType(uri,"application/vnd.android.package-archive");i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_ACTIVITY_NEW_TASK);
   runOnUiThread(()->{status.setText("Installa "+a.name()+" "+ftag);btn.setEnabled(true);btn.setText("Aggiorna");startActivity(i);});
  }catch(Exception e){runOnUiThread(()->{status.setText("Errore: "+e.getMessage());btn.setEnabled(true);});}}).start();
 }
}
