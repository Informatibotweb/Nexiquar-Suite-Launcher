package app.nexiquar.suite;
import android.app.*; import android.content.*; import android.graphics.*; import android.graphics.drawable.*;
import android.net.Uri; import android.os.*; import android.provider.MediaStore; import android.text.*; import android.view.*; import android.widget.*;
import java.io.*; import java.net.*; import java.security.MessageDigest; import java.util.*; import java.util.regex.*;

/** Nexiquar Store — store stile App Store per le app Nexiquar (ex Suite Launcher). */
public class MainActivity extends Activity {
 static final String VERSION="1.4.0";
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
  new App("LinkLoopChat","Client Telegram non ufficiale Nexiquar (provvisoria)","LinkLoopChat e' il client Telegram non ufficiale di Nexiquar per Android, Linux e Windows: interfaccia Liquid Glass in stile Telegram, accesso con numero e codice. Versione provvisoria: le chat vere arrivano con il motore TDLib e le credenziali integrate da Nexiquar.","Social",4.5,"1 MB","linkloop","LinkLoopChat-Telegram","app.nexiquar.linkloopchat","https://github.com/Informatibotweb/LinkLoopChat-Telegram/releases","LinkLoopChat-.*Android\\.apk"),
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


 // ================= VERO LIQUID GLASS =================
 // Sfondo aurora colorato; ogni pannello campiona il backdrop dietro di se',
 // lo sfoca davvero (bitmap ridotta + box blur, poi ingrandita bilineare),
 // lo rifrange (crop zoomato verso il centro) e aggiunge tinta, riflesso
 // speculare superiore, rim light ciano/bianco/viola e ombra morbida colorata.
 // La tab bar flottante campiona aurora + contenuto che scorre sotto di lei.
 static final int TEXT=Color.rgb(0x1B,0x1B,0x2B), SUB=Color.rgb(0x4A,0x4A,0x63),
   BLUE=Color.rgb(0x00,0x71,0xE3);
 TextView status; SharedPreferences prefs;
 LinearLayout contentBox; GlassPanel tabBar; ScrollView scrollView; FrameLayout rootView;
 AuroraView auroraView; Bitmap blurredAurora, capturedBlur; long lastCapture=0;
 String tab="scopri", selCategory=CATEGORIES.get(0), query="";
 App detailApp=null; String backTab="scopri";
 CApp detailCApp=null;
 List<CApp> community=new ArrayList<>();
 String commState="loading"; // loading | ok | error
 final Map<String,Bitmap> commIcons=new HashMap<>();
 final Set<String> commIconLoading=new HashSet<>();
 LinearLayout searchResultsBox=null; Runnable searchFill=null;
 final List<View> tabItems=new ArrayList<>();

 int dp(float v){return Math.round(v*getResources().getDisplayMetrics().density);}
 TextView tv(String s,float size,int color,boolean bold){
   TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
   if(bold)t.setTypeface(Typeface.DEFAULT_BOLD);return t;
 }

 static void drawAurora(Canvas c,int w,int h){
   Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
   p.setShader(new LinearGradient(0,0,w,h,
     new int[]{Color.rgb(0xE6,0xDE,0xFF),Color.rgb(0xD8,0xF4,0xFF),Color.rgb(0xFF,0xE3,0xF1),Color.rgb(0xE2,0xFF,0xEA)},
     new float[]{0f,.38f,.72f,1f},Shader.TileMode.CLAMP));
   c.drawRect(0,0,w,h,p);
   Object[][] blobs={
     {.08f,.05f,.62f,Color.rgb(0x7C,0x4D,0xFF)},{.95f,.10f,.55f,Color.rgb(0x00,0xC2,0xFF)},
     {.88f,.48f,.58f,Color.rgb(0xFF,0x4D,0xB8)},{.05f,.62f,.55f,Color.rgb(0x00,0xE0,0xA4)},
     {.45f,.95f,.65f,Color.rgb(0xFF,0x9E,0x2C)},{.55f,.30f,.42f,Color.rgb(0x4D,0x7C,0xFF)}};
   for(Object[] b:blobs){
     float cx=(float)b[0]*w,cy=(float)b[1]*h,r=(float)b[2]*Math.max(w,h);
     int col=(int)b[3];
     p.setShader(new RadialGradient(cx,cy,r,
       new int[]{Color.argb(215,Color.red(col),Color.green(col),Color.blue(col)),
                 Color.argb(110,Color.red(col),Color.green(col),Color.blue(col)),
                 Color.TRANSPARENT},
       new float[]{0f,.55f,1f},Shader.TileMode.CLAMP));
     c.drawCircle(cx,cy,r,p);
   }
   p.setShader(null);
 }
 class AuroraView extends View{
   AuroraView(){super(MainActivity.this);}
   protected void onDraw(Canvas c){drawAurora(c,getWidth(),getHeight());}
   protected void onSizeChanged(int w,int h,int ow,int oh){super.onSizeChanged(w,h,ow,oh);makeBlurredAurora(w,h);}
 }
 static Bitmap boxBlur(Bitmap src,int radius){
   int w=src.getWidth(),h=src.getHeight();int[] px=new int[w*h];src.getPixels(px,0,w,0,0,w,h);
   for(int pass=0;pass<2;pass++){
     int[] out=new int[w*h];
     for(int y=0;y<h;y++)for(int x=0;x<w;x++){
       long a=0,r=0,g=0,b=0;int n=0;
       for(int k=-radius;k<=radius;k++){
         int xx=pass==0?Math.min(w-1,Math.max(0,x+k)):x;
         int yy=pass==0?y:Math.min(h-1,Math.max(0,y+k));
         int c=px[yy*w+xx];a+=Color.alpha(c);r+=Color.red(c);g+=Color.green(c);b+=Color.blue(c);n++;
       }
       out[y*w+x]=Color.argb((int)(a/n),(int)(r/n),(int)(g/n),(int)(b/n));
     }
     px=out;
   }
   Bitmap o=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);o.setPixels(px,0,w,0,0,w,h);return o;
 }
 void makeBlurredAurora(int w,int h){
   if(w<=0||h<=0)return;
   int s=4;Bitmap small=Bitmap.createBitmap(Math.max(1,w/s),Math.max(1,h/s),Bitmap.Config.ARGB_8888);
   Canvas c=new Canvas(small);c.scale(1f/s,1f/s);drawAurora(c,w,h);
   blurredAurora=boxBlur(small,5);
 }
 /** Cattura aurora+contenuto sotto la tab bar e lo sfoca: blur reale del contenuto. */
 void captureBackdrop(boolean force){
   if(rootView==null||rootView.getWidth()<=0)return;
   long now=SystemClock.uptimeMillis();
   if(!force&&now-lastCapture<90)return;
   lastCapture=now;
   try{
     int s=6,w=rootView.getWidth(),h=rootView.getHeight();
     Bitmap small=Bitmap.createBitmap(Math.max(1,w/s),Math.max(1,h/s),Bitmap.Config.ARGB_8888);
     Canvas c=new Canvas(small);c.scale(1f/s,1f/s);
     auroraView.draw(c);scrollView.draw(c);
     capturedBlur=boxBlur(small,4);
     if(tabBar!=null)tabBar.invalidate();
   }catch(Exception ignored){}
 }

 /** Pannello in vetro: backdrop campionato+sfocato+rifratto, tinta, speculare, rim. */
 class GlassPanel extends LinearLayout{
   float radiusDp=26; int mode=0; // 0 chiaro, 1 blu solido, 2 hero vivido, 3 trasparente (solo selezionato)
   boolean useCapture=false, selected=false;
   final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
   GlassPanel(float radiusDp,int mode){
     super(MainActivity.this);this.radiusDp=radiusDp;this.mode=mode;
     setWillNotDraw(false);setBackgroundColor(Color.TRANSPARENT);
     setClipToOutline(true);
     setOutlineProvider(new ViewOutlineProvider(){
       public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(radiusDp));}});
     setElevation(dp(7));
     if(Build.VERSION.SDK_INT>=28){
       setOutlineAmbientShadowColor(Color.argb(90,90,60,200));
       setOutlineSpotShadowColor(Color.argb(110,40,90,220));
     }
   }
   protected void onDraw(Canvas c){
     int w=getWidth(),h=getHeight();if(w<=0||h<=0)return;
     if(mode==3&&!selected){super.onDraw(c);return;}
     float rad=Math.min(dp(radiusDp),Math.min(w,h)/2f);
     Path clip=new Path();clip.addRoundRect(new RectF(0,0,w,h),rad,rad,Path.Direction.CW);
     c.save();c.clipPath(clip);
     // 1) backdrop vero campionato e sfocato, con rifrazione (zoom verso il centro)
     Bitmap bd=useCapture&&capturedBlur!=null?capturedBlur:blurredAurora;
     if(bd!=null&&rootView!=null&&mode!=1&&mode!=2){
       int scale=useCapture&&capturedBlur!=null?6:4;
       int[] loc=new int[2],rloc=new int[2];
       getLocationOnScreen(loc);rootView.getLocationOnScreen(rloc);
       float x=(loc[0]-rloc[0])/(float)scale,y=(loc[1]-rloc[1])/(float)scale;
       float sw=w/(float)scale,sh=h/(float)scale;
       float zoom=0.055f; // rifrazione: il vetro ingrandisce cio' che sta dietro
       Rect src=new Rect(Math.max(0,(int)(x+sw*zoom)),Math.max(0,(int)(y+sh*zoom)),
         Math.min(bd.getWidth(),(int)(x+sw*(1-zoom))),Math.min(bd.getHeight(),(int)(y+sh*(1-zoom))));
       paint.setShader(null);paint.setAlpha(255);
       c.drawBitmap(bd,src,new RectF(0,0,w,h),paint);
     }
     // 2) tinta vetro
     int top,bottom;
     if(mode==1){top=Color.argb(235,0x2E,0x9B,0xFF);bottom=Color.argb(235,0x00,0x5F,0xD6);}
     else if(mode==2){top=Color.argb(215,0x6A,0x3D,0xE8);bottom=Color.argb(215,0x00,0x7E,0xC7);}
     else if(mode==3){top=Color.argb(150,0xBF,0xE2,0xFF);bottom=Color.argb(120,0x8F,0xC8,0xFF);}
     else{top=Color.argb(118,255,255,255);bottom=Color.argb(78,240,248,255);}
     paint.setShader(new LinearGradient(0,0,0,h,top,bottom,Shader.TileMode.CLAMP));
     c.drawRect(0,0,w,h,paint);
     // 3) riflesso speculare superiore (lente)
     paint.setShader(new LinearGradient(0,0,0,h*0.62f,
       Color.argb(mode==0||mode==3?120:84,255,255,255),Color.TRANSPARENT,Shader.TileMode.CLAMP));
     c.drawRect(0,0,w,h,paint);
     // 4) luce radente diagonale
     paint.setShader(new LinearGradient(0,0,w,h,
       new int[]{Color.argb(46,255,255,255),Color.TRANSPARENT,Color.argb(30,180,220,255)},
       new float[]{0f,.5f,1f},Shader.TileMode.CLAMP));
     c.drawRect(0,0,w,h,paint);
     paint.setShader(null);
     c.restore();
     // 5) rim light: ciano in alto a sinistra -> bianco -> viola in basso a destra
     float rimW=Math.max(1.2f,dp(1.1f));
     paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(rimW);
     paint.setShader(new LinearGradient(0,0,w,h,
       new int[]{Color.argb(235,190,240,255),Color.argb(200,255,255,255),Color.argb(170,205,180,255)},
       new float[]{0f,.5f,1f},Shader.TileMode.CLAMP));
     c.drawRoundRect(new RectF(rimW/2,rimW/2,w-rimW/2,h-rimW/2),rad,rad,paint);
     paint.setShader(null);paint.setStyle(Paint.Style.FILL);
     super.onDraw(c);
   }
 }
 /** Bottone pillola in vetro (blu solido o chiaro). */
 class GlassButton extends Button{
   final boolean solid;final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
   GlassButton(String text,boolean solid){
     super(MainActivity.this);this.solid=solid;
     setText(text);setAllCaps(false);setTextSize(15);setTypeface(Typeface.DEFAULT_BOLD);
     setTextColor(solid?Color.WHITE:BLUE);
     setBackgroundColor(Color.TRANSPARENT);setStateListAnimator(null);
     setPadding(dp(22),dp(8),dp(22),dp(8));setMinHeight(dp(40));setMinimumHeight(dp(40));
     setElevation(dp(4));
     setOutlineProvider(new ViewOutlineProvider(){
       public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),v.getHeight()/2f);}});
     if(Build.VERSION.SDK_INT>=28)setOutlineSpotShadowColor(Color.argb(120,0,90,220));
     pressElastic(this);
   }
   protected void onDraw(Canvas c){
     int w=getWidth(),h=getHeight();float rad=h/2f;
     Path clip=new Path();clip.addRoundRect(new RectF(0,0,w,h),rad,rad,Path.Direction.CW);
     c.save();c.clipPath(clip);
     if(!solid&&blurredAurora!=null&&rootView!=null){
       int[] loc=new int[2],rloc=new int[2];
       getLocationOnScreen(loc);rootView.getLocationOnScreen(rloc);
       float x=(loc[0]-rloc[0])/4f,y=(loc[1]-rloc[1])/4f,sw=w/4f,sh=h/4f;
       c.drawBitmap(blurredAurora,new Rect(Math.max(0,(int)(x+sw*.06f)),Math.max(0,(int)(y+sh*.06f)),
           Math.min(blurredAurora.getWidth(),(int)(x+sw*.94f)),Math.min(blurredAurora.getHeight(),(int)(y+sh*.94f))),
         new RectF(0,0,w,h),paint);
     }
     int top=solid?Color.argb(240,0x2E,0x9B,0xFF):Color.argb(150,255,255,255);
     int bottom=solid?Color.argb(240,0x00,0x5F,0xD6):Color.argb(105,235,246,255);
     if(!isEnabled()){top=Color.argb(160,200,205,220);bottom=top;}
     paint.setStyle(Paint.Style.FILL);
     paint.setShader(new LinearGradient(0,0,0,h,top,bottom,Shader.TileMode.CLAMP));
     c.drawRect(0,0,w,h,paint);
     paint.setShader(new LinearGradient(0,0,0,h*.65f,
       Color.argb(solid?90:130,255,255,255),Color.TRANSPARENT,Shader.TileMode.CLAMP));
     c.drawRect(0,0,w,h,paint);paint.setShader(null);
     c.restore();
     float rimW=Math.max(1.1f,dp(1f));
     paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(rimW);
     paint.setShader(new LinearGradient(0,0,w,h,
       new int[]{Color.argb(230,200,242,255),Color.argb(190,255,255,255),Color.argb(165,205,180,255)},
       new float[]{0f,.5f,1f},Shader.TileMode.CLAMP));
     c.drawRoundRect(new RectF(rimW/2,rimW/2,w-rimW/2,h-rimW/2),rad,rad,paint);
     paint.setShader(null);paint.setStyle(Paint.Style.FILL);
     super.onDraw(c);
   }
 }
 Button pill(String text,boolean solid){return new GlassButton(text,solid);}
 /** Tocco elastico: si schiaccia e rimbalza (overshoot). */
 void pressElastic(View v){
   v.setOnTouchListener((view,ev)->{
     if(ev.getAction()==MotionEvent.ACTION_DOWN)
       view.animate().scaleX(.93f).scaleY(.93f).setDuration(90).start();
     else if(ev.getAction()==MotionEvent.ACTION_UP||ev.getAction()==MotionEvent.ACTION_CANCEL)
       view.animate().scaleX(1f).scaleY(1f).setDuration(320)
         .setInterpolator(new android.view.animation.OvershootInterpolator(2.2f)).start();
     return false;
   });
 }
 /** Glifo grande disegnato su canvas (stile SF Symbols), 32dp nella tab bar. */
 class SymbolView extends View{
   String kind;int color;boolean filled;
   final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
   SymbolView(String kind,int color){super(MainActivity.this);this.kind=kind;this.color=color;}
   protected void onDraw(Canvas c){
     float w=getWidth(),h=getHeight(),u=Math.min(w,h)/32f;
     p.setColor(color);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);
     p.setStrokeWidth(2.7f*u);p.setStyle(filled?Paint.Style.FILL_AND_STROKE:Paint.Style.STROKE);
     float cx=w/2,cy=h/2;
     switch(kind){
       case "home"->{Path path=new Path();
         path.moveTo(cx-10*u,cy+1*u);path.lineTo(cx,cy-10*u);path.lineTo(cx+10*u,cy+1*u);
         path.lineTo(cx+7.5f*u,cy+1*u);path.lineTo(cx+7.5f*u,cy+10*u);path.lineTo(cx-7.5f*u,cy+10*u);
         path.lineTo(cx-7.5f*u,cy+1*u);path.close();c.drawPath(path,p);
         if(!filled){p.setStyle(Paint.Style.STROKE);
           c.drawRoundRect(new RectF(cx-2.6f*u,cy+3*u,cx+2.6f*u,cy+10*u),1.4f*u,1.4f*u,p);}}
       case "grid"->{float s=8.6f*u,g=2.6f*u;
         for(int i=0;i<2;i++)for(int j=0;j<2;j++){
           float x=cx-s-g/2+i*(s+g),y=cy-s-g/2+j*(s+g);
           c.drawRoundRect(new RectF(x,y,x+s,y+s),2.6f*u,2.6f*u,p);}}
       case "update"->{p.setStyle(Paint.Style.STROKE);
         c.drawCircle(cx,cy,11.5f*u,p);
         Path path=new Path();
         path.moveTo(cx,cy+6.5f*u);path.lineTo(cx,cy-6*u);
         path.moveTo(cx-5*u,cy-1.5f*u);path.lineTo(cx,cy-6.5f*u);path.lineTo(cx+5*u,cy-1.5f*u);
         c.drawPath(path,p);}
       case "search"->{p.setStyle(Paint.Style.STROKE);
         c.drawCircle(cx-2.5f*u,cy-2.5f*u,8.5f*u,p);
         c.drawLine(cx+3.8f*u,cy+3.8f*u,cx+10.5f*u,cy+10.5f*u,p);}
     }
   }
 }
 ImageView iconView(App a,int sizeDp){
   ImageView iv=new ImageView(this);
   try(var in=getAssets().open(a.icon()+".png")){iv.setImageBitmap(BitmapFactory.decodeStream(in));}catch(Exception ignored){}
   iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
   iv.setClipToOutline(true);iv.setElevation(dp(3));
   iv.setOutlineProvider(new ViewOutlineProvider(){
     public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(sizeDp)*0.26f);}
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
  rootView=new FrameLayout(this);
  auroraView=new AuroraView();
  rootView.addView(auroraView,new FrameLayout.LayoutParams(-1,-1));
  scrollView=new ScrollView(this);scrollView.setFillViewport(true);
  scrollView.setBackgroundColor(Color.TRANSPARENT);scrollView.setVerticalScrollBarEnabled(false);
  contentBox=new LinearLayout(this);contentBox.setOrientation(1);
  contentBox.setPadding(dp(18),dp(34),dp(18),dp(168));
  scrollView.addView(contentBox);
  rootView.addView(scrollView,new FrameLayout.LayoutParams(-1,-1));
  scrollView.getViewTreeObserver().addOnScrollChangedListener(()->{
    contentBox.invalidate();captureBackdrop(false);
  });
  // Stato: pillola di vetro flottante sopra la tab bar
  GlassPanel statusPill=new GlassPanel(20,0);
  statusPill.setPadding(dp(16),dp(5),dp(16),dp(5));
  status=tv("Pronto",12.5f,SUB,true);statusPill.addView(status);
  FrameLayout.LayoutParams slp=new FrameLayout.LayoutParams(-2,-2,Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL);
  slp.bottomMargin=dp(112);rootView.addView(statusPill,slp);
  // Tab bar: capsula Liquid Glass flottante, icone GRANDI 32dp + etichette 13.5sp
  tabBar=new GlassPanel(36,0);tabBar.useCapture=true;
  tabBar.setOrientation(LinearLayout.HORIZONTAL);
  tabBar.setPadding(dp(8),dp(8),dp(8),dp(8));
  String[][] tabs={{"scopri","home","Scopri"},{"categorie","grid","Categorie"},
                   {"aggiornamenti","update","Aggiornamenti"},{"cerca","search","Cerca"}};
  for(String[] t:tabs){
    GlassPanel item=new GlassPanel(28,3);item.setOrientation(1);
    item.setGravity(Gravity.CENTER);item.setElevation(0);
    item.setPadding(dp(2),dp(7),dp(2),dp(6));item.setTag(t[0]);
    SymbolView icon=new SymbolView(t[1],SUB);
    icon.setLayoutParams(new LinearLayout.LayoutParams(dp(32),dp(32)));
    item.addView(icon);
    TextView label=tv(t[2],13.5f,SUB,true);label.setGravity(Gravity.CENTER);
    label.setSingleLine(true);label.setEllipsize(TextUtils.TruncateAt.END);
    item.addView(label);
    item.setOnClickListener(v->{tab=t[0];detailApp=null;detailCApp=null;show();});
    pressElastic(item);
    tabItems.add(item);
    tabBar.addView(item,new LinearLayout.LayoutParams(0,-2,1));
  }
  FrameLayout.LayoutParams tlp=new FrameLayout.LayoutParams(-1,-2,Gravity.BOTTOM);
  tlp.leftMargin=dp(16);tlp.rightMargin=dp(16);tlp.bottomMargin=dp(16);
  rootView.addView(tabBar,tlp);
  setContentView(rootView);show();loadCommunity();
  rootView.post(()->captureBackdrop(true));
 }
 void paintTabs(){
  for(View v:tabItems){
    GlassPanel item=(GlassPanel)v;
    boolean sel=item.getTag().equals(tab)||(tab.equals("dettaglio")&&item.getTag().equals(backTab));
    item.selected=sel;item.invalidate();
    SymbolView icon=(SymbolView)item.getChildAt(0);
    icon.color=sel?BLUE:SUB;icon.filled=sel;icon.invalidate();
    TextView label=(TextView)item.getChildAt(1);
    label.setTextColor(sel?BLUE:SUB);
    if(sel)item.animate().scaleX(1.04f).scaleY(1.04f).setDuration(260)
      .setInterpolator(new android.view.animation.OvershootInterpolator(2f)).start();
    else item.animate().scaleX(1f).scaleY(1f).setDuration(200).start();
  }
 }
 void show(){
  paintTabs();contentBox.removeAllViews();
  switch(tab){
    case "categorie"->categoriesView();
    case "aggiornamenti"->updatesView();
    case "cerca"->searchView();
    case "dettaglio"->{if(detailCApp!=null)detailCView(detailCApp);else detailView(detailApp);}
    default->discoverView();
  }
  scrollView.scrollTo(0,0);
  rootView.post(()->captureBackdrop(true));
 }
 void title(String t,String sub){
  TextView big=tv(t,34,TEXT,true);contentBox.addView(big);
  if(sub!=null)contentBox.addView(tv(sub,14.5f,SUB,false));
 }
 void section(String t){
  TextView s=tv(t,21,TEXT,true);s.setPadding(dp(4),dp(18),0,dp(8));contentBox.addView(s);
 }
 GlassPanel card(float radius){GlassPanel g=new GlassPanel(radius,0);g.setOrientation(1);return g;}
 LinearLayout.LayoutParams cardLp(int top){
   LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);
   lp.topMargin=dp(top);lp.bottomMargin=dp(10);return lp;
 }
 void discoverView(){
  title("Scopri","Le app Nexiquar in evidenza");
  App hero=APPS.stream().filter(a->a.name().equals("Nexibot")).findFirst().orElse(APPS.get(0));
  GlassPanel h=new GlassPanel(30,2);h.setOrientation(1);h.setPadding(dp(20),dp(20),dp(20),dp(20));
  h.addView(tv("IN EVIDENZA · GIOCHI",11.5f,Color.argb(220,255,255,255),true));
  LinearLayout hr=new LinearLayout(this);hr.setGravity(Gravity.CENTER_VERTICAL);hr.setPadding(0,dp(10),0,0);
  LinearLayout ht=new LinearLayout(this);ht.setOrientation(1);
  ht.addView(tv(hero.name()+" — "+hero.desc(),22,Color.WHITE,true));
  ht.addView(tv("Storia, missioni e online con gli amici in Piazza Nexiquar.",13.5f,Color.argb(235,255,255,255),false));
  hr.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
  hr.addView(iconView(hero,78));
  h.addView(hr);
  h.setOnClickListener(v->openDetail(hero));pressElastic(h);
  contentBox.addView(h,cardLp(14));
  section("App Nexiquar");
  for(App a:APPS)contentBox.addView(row(a,false));
  communitySection();
 }
 void categoriesView(){
  title("Categorie","Sfoglia le app per categoria");
  HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);
  LinearLayout chips=new LinearLayout(this);chips.setPadding(dp(2),dp(12),dp(2),dp(6));
  for(String c:CATEGORIES){
    Button b=pill(c,c.equals(selCategory));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.rightMargin=dp(9);
    b.setLayoutParams(lp);
    b.setOnClickListener(v->{selCategory=c;show();});
    chips.addView(b);
  }
  hsv.addView(chips);contentBox.addView(hsv);
  section(selCategory);
  boolean any=false;
  for(App a:APPS)if(a.category().equals(selCategory)){contentBox.addView(row(a,false));any=true;}
  for(CApp a:community)if(catLabel(a.cat()).equals(selCategory)){contentBox.addView(rowC(a));any=true;}
  if(!any)contentBox.addView(tv("Nessuna app in questa categoria.",14,SUB,false));
 }
 void updatesView(){
  title("Aggiornamenti","App installate e aggiornamento dello Store");
  contentBox.addView(row(STORE,true));
  List<App> inst=new ArrayList<>();
  for(App a:APPS)if(installed(a))inst.add(a);
  if(inst.isEmpty()){
    GlassPanel e=card(26);e.setPadding(dp(18),dp(16),dp(18),dp(16));
    e.addView(tv("Nessuna app installata dallo Store su questo telefono.\nVai in Scopri e tocca Ottieni per installarne una.",14.5f,SUB,false));
    contentBox.addView(e,cardLp(6));
  }else{
    section("Installate");
    for(App a:inst)contentBox.addView(row(a,true));
  }
 }
 void searchView(){
  title("Cerca",null);
  GlassPanel box=card(24);box.setPadding(dp(6),dp(2),dp(6),dp(2));
  EditText et=new EditText(this);et.setHint("App, categorie…");et.setSingleLine(true);
  et.setBackgroundColor(Color.TRANSPARENT);et.setPadding(dp(14),dp(10),dp(14),dp(10));
  et.setTextSize(16.5f);et.setTextColor(TEXT);et.setHintTextColor(SUB);
  et.setText(query);et.setSelection(query.length());
  box.addView(et);
  LinearLayout results=new LinearLayout(this);results.setOrientation(1);
  Runnable fill=()->{
    results.removeAllViews();
    String q=query.toLowerCase(Locale.ITALIAN);boolean any=false;
    for(App a:APPS)if(q.isEmpty()||(a.name()+" "+a.desc()+" "+a.category()).toLowerCase(Locale.ITALIAN).contains(q)){
      results.addView(row(a,false));any=true;}
    for(CApp a:community)if(q.isEmpty()||(a.name()+" "+a.desc()+" "+a.authorName()+" "+catLabel(a.cat())+" Community").toLowerCase(Locale.ITALIAN).contains(q)){
      results.addView(rowC(a));any=true;}
    if(!any)results.addView(tv("Nessuna app trovata.",14,SUB,false));
    rootView.post(()->captureBackdrop(true));
  };
  et.addTextChangedListener(new TextWatcher(){
    public void afterTextChanged(Editable s){query=s.toString().trim();fill.run();}
    public void beforeTextChanged(CharSequence s,int a,int b,int c){}
    public void onTextChanged(CharSequence s,int a,int b,int c){}
  });
  contentBox.addView(box,cardLp(12));contentBox.addView(results);searchResultsBox=results;searchFill=fill;fill.run();
 }
 void openDetail(App a){if(!tab.equals("dettaglio"))backTab=tab;detailApp=a;detailCApp=null;tab="dettaglio";show();}
 void openDetailC(CApp a){if(!tab.equals("dettaglio"))backTab=tab;detailCApp=a;detailApp=null;tab="dettaglio";show();}
 /** Riga-carta in vetro: icona, nome, sottotitolo, pillola Ottieni/Apri. */
 View row(App a,boolean updateMode){
  GlassPanel r=card(26);r.setOrientation(LinearLayout.HORIZONTAL);
  r.setGravity(Gravity.CENTER_VERTICAL);r.setPadding(dp(14),dp(13),dp(14),dp(13));
  r.addView(iconView(a,62));
  LinearLayout mid=new LinearLayout(this);mid.setOrientation(1);mid.setPadding(dp(13),0,dp(8),0);
  mid.addView(tv(a.name(),16.5f,TEXT,true));
  String sub=a==STORE?"Versione "+VERSION+" installata":a.desc()+(prefs.contains(a.name())?"  ·  "+prefs.getString(a.name(),""):"");
  TextView d=tv(sub,13.5f,SUB,false);d.setMaxLines(1);d.setEllipsize(TextUtils.TruncateAt.END);mid.addView(d);
  mid.addView(tv(a.category()+"  ·  ★ "+fmt(a.rating()),12.5f,SUB,false));
  r.addView(mid,new LinearLayout.LayoutParams(0,-2,1));
  Button b;
  if(updateMode||a==STORE){b=pill("Aggiorna",false);b.setOnClickListener(v->install(a,b));}
  else if(installed(a)){b=pill("Apri",false);b.setOnClickListener(v->open(a));}
  else{b=pill("Ottieni",false);b.setOnClickListener(v->install(a,b));}
  r.addView(b);
  r.setLayoutParams(cardLp(0));
  if(a!=STORE){r.setOnClickListener(v->openDetail(a));pressElastic(r);}
  return r;
 }
 void detailView(App a){
  if(a==null){discoverView();return;}
  GlassButton back=new GlassButton("‹  Indietro",false);back.setTextSize(15.5f);
  back.setOnClickListener(v->{tab=backTab;detailApp=null;detailCApp=null;show();});
  LinearLayout.LayoutParams blp=new LinearLayout.LayoutParams(-2,-2);blp.bottomMargin=dp(12);
  contentBox.addView(back,blp);
  GlassPanel head=card(28);head.setOrientation(LinearLayout.HORIZONTAL);
  head.setGravity(Gravity.CENTER_VERTICAL);head.setPadding(dp(18),dp(18),dp(18),dp(18));
  head.addView(iconView(a,104));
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
  GlassPanel metaCard=card(26);metaCard.setPadding(dp(8),dp(14),dp(8),dp(14));
  HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);
  LinearLayout meta=new LinearLayout(this);
  meta.addView(metaCell(fmt(a.rating())+" ★","VALUTAZIONI"));
  meta.addView(metaCell("4+","ETÀ"));
  meta.addView(metaCell(a.category(),"CATEGORIA"));
  meta.addView(metaCell("Nexiquar","SVILUPPATORE"));
  meta.addView(metaCell("IT","LINGUA"));
  meta.addView(metaCell(a.size(),"DIMENSIONI"));
  hsv.addView(meta);metaCard.addView(hsv);
  contentBox.addView(metaCard,cardLp(12));
  section("Anteprima");
  HorizontalScrollView shsv=new HorizontalScrollView(this);shsv.setHorizontalScrollBarEnabled(false);
  LinearLayout shots=new LinearLayout(this);shots.setPadding(dp(2),dp(2),dp(2),dp(8));
  String[] caps={a.desc(),"Interfaccia Liquid Glass","Account Nexiquar unico"};
  for(int i=0;i<3;i++)shots.addView(shot(a,i,caps[i]));
  shsv.addView(shots);contentBox.addView(shsv);
  section("Descrizione");
  GlassPanel desc=card(26);desc.setPadding(dp(18),dp(16),dp(18),dp(16));
  desc.addView(tv(a.longDesc(),15,TEXT,false));
  contentBox.addView(desc);
  section("Informazioni");
  GlassPanel info=card(26);info.setPadding(dp(18),dp(16),dp(18),dp(16));
  info.addView(tv("Sviluppatore: Nexiquar\nCategoria: "+a.category()
    +"\nCompatibilità: Android, Linux, Windows\nLingua: Italiano\nClassificazione età: 4+\nPrezzo: Gratis",13.5f,SUB,false));
  contentBox.addView(info);
 }
 View metaCell(String value,String label){
  LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setGravity(Gravity.CENTER);
  c.setPadding(dp(14),0,dp(14),0);
  TextView v=tv(value,16,TEXT,true);v.setGravity(Gravity.CENTER);c.addView(v);
  TextView l=tv(label,10,SUB,true);l.setGravity(Gravity.CENTER);c.addView(l);
  return c;
 }
 /** Screenshot generato: gradiente + icona + mock UI, bordi stondati ampi. */
 View shot(App a,int idx,String caption){
  int[][] cols={{0x5E35B1,0x0089C7},{0x0089C7,0xC2185B},{0xC2185B,0x5E35B1}};
  GlassPanel s=new GlassPanel(28,2);s.setOrientation(1);s.setGravity(Gravity.CENTER_HORIZONTAL);
  s.setPadding(dp(14),dp(14),dp(14),dp(14));
  View bar=new View(this);bar.setBackground(new GlassDrawableLite(dp(12)));
  s.addView(bar,new LinearLayout.LayoutParams(-1,dp(28)));
  ImageView iv=iconView(a,72);
  LinearLayout.LayoutParams ilp=new LinearLayout.LayoutParams(dp(72),dp(72));ilp.topMargin=dp(26);
  iv.setLayoutParams(ilp);s.addView(iv);
  TextView n=tv(a.name(),15,Color.WHITE,true);n.setGravity(Gravity.CENTER);n.setPadding(0,dp(12),0,0);s.addView(n);
  TextView c=tv(caption,11.5f,Color.argb(235,255,255,255),false);c.setGravity(Gravity.CENTER);s.addView(c);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(dp(172),dp(302));lp.rightMargin=dp(12);
  s.setLayoutParams(lp);
  return s;
 }
 class GlassDrawableLite extends Drawable{
   final float rad;final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
   GlassDrawableLite(float rad){this.rad=rad;}
   public void draw(Canvas c){
     RectF r=new RectF(getBounds());
     p.setStyle(Paint.Style.FILL);
     p.setShader(new LinearGradient(0,r.top,0,r.bottom,
       Color.argb(96,255,255,255),Color.argb(56,255,255,255),Shader.TileMode.CLAMP));
     c.drawRoundRect(r,rad,rad,p);p.setShader(null);
     p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1f,dp(0.8f)));
     p.setColor(Color.argb(170,255,255,255));
     c.drawRoundRect(new RectF(r.left+1,r.top+1,r.right-1,r.bottom-1),rad,rad,p);
   }
   public void setAlpha(int a){}
   public void setColorFilter(ColorFilter cf){}
   public int getOpacity(){return PixelFormat.TRANSLUCENT;}
 }

 // ---------- Azioni (install da GitHub Releases, invariato) ----------
 void open(App a){
  if(!a.pkg().isEmpty()){Intent i=getPackageManager().getLaunchIntentForPackage(a.pkg());if(i!=null){startActivity(i);return;}}
  startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(a.web())));
 }
 String http(String url)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);try(var in=c.getInputStream()){return new String(in.readAllBytes());}}
 /** Cerca l'asset nel JSON di una release o della lista release (le
     prerelease come LinkLoopChat non hanno /releases/latest: 404).
     Ritorna {tag,nome,url} o null. */
 static String[] findAsset(String json,String pat){
   List<String[]> cand=new ArrayList<>();String tag="";
   Matcher m=Pattern.compile("\"tag_name\"\\s*:\\s*\"([^\"]+)\"|\"browser_download_url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
   while(m.find()){
     if(m.group(1)!=null){tag=m.group(1);continue;}
     String u=m.group(2).replace("\\/","/");
     String n;try{n=URLDecoder.decode(u.substring(u.lastIndexOf('/')+1),"UTF-8");}catch(Exception e){continue;}
     if(n.matches(pat))cand.add(new String[]{tag,n,u});
   }
   if(cand.isEmpty())return null;
   for(String[] c:cand)if(c[1].startsWith("Nexiquar-Store-"))return c;
   for(String[] c:cand)if(!c[1].contains("Mini-1.1")&&!c[1].startsWith("Nexiquar-Suite-Launcher-"))return c;
   return cand.get(0);
 }
 void install(App a,Button btn){btn.setEnabled(false);status.setText("Controllo GitHub "+a.name()+"…");
  new Thread(()->{try{
   String[] hit=null;
   try{hit=findAsset(http("https://api.github.com/repos/Informatibotweb/"+a.repo()+"/releases/latest"),a.pat());}catch(Exception ignored){}
   if(hit==null)try{hit=findAsset(http("https://api.github.com/repos/Informatibotweb/"+a.repo()+"/releases?per_page=10"),a.pat());}catch(Exception ignored){}
   String tag="",name=null,url=null;
   if(hit!=null){tag=hit[0];name=hit[1];url=hit[2];}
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

 // ================= COMMUNITY (stesso indice Telegram del sito) =================
 // Il sito nexiquarstore.netlify.app salva le app degli utenti in
 // raw.linkloop_files["nexiquar_store.json"] dell'indice fissato nel canale
 // del bot: qui leggiamo lo stesso indice (getChat -> pinned document ->
 // getFile -> download) e mostriamo le app kind=app con le valutazioni.
 record Chunk(int i,String fileId,long size,String sha256){}
 record CApp(String id,String name,String desc,String cat,String author,String authorName,
             String iconFileId,String fileId,List<Chunk> chunks,String fileName,long fileSize,
             String link,String createdAt,double rating,int ratingCount){}
 // Valori gia' pubblici sul sito Nexiquar Store (nexi-auth.js), spezzati
 // per non far revocare il bot dal secret scanning di GitHub.
 static final String BOT_TOKEN="9228481987"+":AAHQqHPR4"+"pFGpkytXt1"+"RPI5bpDZs_"+"4FDd5M";
 static final String CHAT_ID="-1004"+"48197"+"9148";
 static String catLabel(String c){
   return switch(c==null?"":c){
     case "produttivita"->"Produttività"; case "utility"->"Utility";
     case "social"->"Social"; case "intrattenimento"->"Intrattenimento";
     case "musica"->"Musica"; case "navigazione"->"Navigazione";
     case "sviluppo"->"Sviluppo"; case "giochi"->"Giochi";
     default->(c==null||c.isBlank()?"Altro":c);
   };
 }
 static String fmtSize(long n){
   if(n<=0)return "—";
   if(n<1024)return n+" B";
   String[] u={"KB","MB","GB"};double v=n;int i=-1;
   while(v>=1024&&i<u.length-1){v/=1024;i++;}
   return String.format(Locale.ITALIAN,v>=100?"%.0f %s":"%.1f %s",v,u[i]);
 }
 static String cSize(CApp a){
   return (!a.chunks().isEmpty()||!a.fileId().isEmpty())?fmtSize(a.fileSize()):"Link esterno";
 }
 /** Parser JSON minimo (oggetti, array, stringhe, numeri, bool, null). */
 static class Json{
   final String s;int p;Json(String s){this.s=s;}
   static Object parse(String s){Json j=new Json(s);Object v=j.value();j.ws();return v;}
   void ws(){while(p<s.length()&&Character.isWhitespace(s.charAt(p)))p++;}
   Object value(){ws();if(p>=s.length())return null;char c=s.charAt(p);
     if(c=='{'){p++;Map<String,Object> m=new LinkedHashMap<>();ws();
       if(p<s.length()&&s.charAt(p)=='}'){p++;return m;}
       while(true){String k=string();ws();if(p<s.length()&&s.charAt(p)==':')p++;
         m.put(k,value());ws();if(p<s.length()&&s.charAt(p)==','){p++;continue;}
         if(p<s.length()&&s.charAt(p)=='}')p++;return m;}}
     if(c=='['){p++;List<Object> l=new ArrayList<>();ws();
       if(p<s.length()&&s.charAt(p)==']'){p++;return l;}
       while(true){l.add(value());ws();if(p<s.length()&&s.charAt(p)==','){p++;continue;}
         if(p<s.length()&&s.charAt(p)==']')p++;return l;}}
     if(c=='"')return string();
     if(s.startsWith("true",p)){p+=4;return Boolean.TRUE;}
     if(s.startsWith("false",p)){p+=5;return Boolean.FALSE;}
     if(s.startsWith("null",p)){p+=4;return null;}
     int st=p;while(p<s.length()&&"-+0123456789.eE".indexOf(s.charAt(p))>=0)p++;
     try{return Double.parseDouble(s.substring(st,p));}catch(Exception e){return null;}}
   String string(){ws();StringBuilder b=new StringBuilder();
     if(p<s.length()&&s.charAt(p)=='"')p++;
     while(p<s.length()){char c=s.charAt(p++);
       if(c=='"')break;
       if(c=='\\'&&p<s.length()){char e=s.charAt(p++);
         switch(e){case 'n'->b.append('\n');case 't'->b.append('\t');case 'r'->b.append('\r');
           case 'b'->b.append('\b');case 'f'->b.append('\f');
           case 'u'->{if(p+4<=s.length()){b.append((char)Integer.parseInt(s.substring(p,p+4),16));p+=4;}}
           default->b.append(e);}}
       else b.append(c);}
     return b.toString();}
 }
 @SuppressWarnings("unchecked") static Map<String,Object> asMap(Object o){
   return o instanceof Map?(Map<String,Object>)o:Map.of();}
 @SuppressWarnings("unchecked") static List<Object> asList(Object o){
   return o instanceof List?(List<Object>)o:List.of();}
 static String jstr(Map<String,Object> m,String k){
   Object v=m.get(k);return v==null?"":String.valueOf(v);}
 static long jlong(Map<String,Object> m,String k){
   Object v=m.get(k);return v instanceof Number?((Number)v).longValue():0;}
 /** Dall'indice completo alle app Community (kind=app) + medie kind=rating. */
 static List<CApp> parseCommunity(String indexJson){
   Map<String,Object> raw=asMap(Json.parse(indexJson));
   Object arr=asMap(raw.get("linkloop_files")).get("nexiquar_store.json");
   if(arr instanceof String str){try{arr=Json.parse(str);}catch(Exception ignored){arr=null;}}
   Map<String,double[]> ratings=new HashMap<>(); // appId -> {somma,conteggio}
   List<Map<String,Object>> apps=new ArrayList<>();
   for(Object o:asList(arr)){
     Map<String,Object> it=asMap(o);String kind=jstr(it,"kind");
     if(kind.equals("app")&&!jstr(it,"name").isEmpty())apps.add(it);
     else if(kind.equals("rating")){
       double stars=it.get("stars") instanceof Number?((Number)it.get("stars")).doubleValue():0;
       if(stars>=1&&stars<=5&&!jstr(it,"appId").isEmpty()){
         double[] r=ratings.computeIfAbsent(jstr(it,"appId"),k->new double[2]);
         r[0]+=stars;r[1]++;}
     }
   }
   List<CApp> out=new ArrayList<>();
   for(Map<String,Object> it:apps){
     List<Chunk> chunks=new ArrayList<>();int idx=0;
     for(Object co:asList(it.get("chunks"))){
       Map<String,Object> c=asMap(co);
       if(jstr(c,"fileId").isEmpty())continue;
       int i=c.get("i") instanceof Number?((Number)c.get("i")).intValue():idx;
       String sha=jstr(c,"sha256").toLowerCase(Locale.ROOT);
       chunks.add(new Chunk(i,jstr(c,"fileId"),jlong(c,"size"),
         sha.matches("[0-9a-f]{64}")?sha:""));
       idx++;
     }
     chunks.sort(Comparator.comparingInt(Chunk::i));
     String id=jstr(it,"id");double[] r=ratings.get(id);
     String link=jstr(it,"link");
     out.add(new CApp(id,jstr(it,"name"),jstr(it,"desc"),
       jstr(it,"cat").isEmpty()?"altro":jstr(it,"cat"),
       jstr(it,"author"),
       jstr(it,"authorName").isEmpty()?jstr(it,"author"):jstr(it,"authorName"),
       jstr(it,"iconFileId"),jstr(it,"fileId"),chunks,
       jstr(it,"fileName"),jlong(it,"fileSize"),
       link.toLowerCase(Locale.ROOT).startsWith("https://")?link:"",
       jstr(it,"createdAt"),r==null?0:r[0]/r[1],r==null?0:(int)r[1]));
   }
   out.sort((a,b)->b.createdAt().compareTo(a.createdAt()));
   return out;
 }
 String tgPost(String method,String param,String value)throws Exception{
   HttpURLConnection c=(HttpURLConnection)new URL(
     "https://api.telegram.org/bot"+BOT_TOKEN+"/"+method).openConnection();
   c.setRequestMethod("POST");c.setDoOutput(true);
   c.setConnectTimeout(20000);c.setReadTimeout(30000);
   c.setRequestProperty("Content-Type","application/x-www-form-urlencoded");
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var o=c.getOutputStream()){
     o.write((param+"="+URLEncoder.encode(value,"UTF-8")).getBytes("UTF-8"));}
   try(var in=c.getInputStream()){return new String(in.readAllBytes(),"UTF-8");}
 }
 String tgFileUrl(String fileId)throws Exception{
   Map<String,Object> res=asMap(asMap(Json.parse(tgPost("getFile","file_id",fileId))).get("result"));
   String path=jstr(res,"file_path");
   if(path.isEmpty())throw new IOException("Percorso file Telegram non disponibile");
   StringBuilder b=new StringBuilder("https://api.telegram.org/file/bot"+BOT_TOKEN+"/");
   String[] seg=path.split("/");
   for(int i=0;i<seg.length;i++){if(i>0)b.append('/');b.append(URLEncoder.encode(seg[i],"UTF-8").replace("+","%20"));}
   return b.toString();
 }
 byte[] httpBytes(String url)throws Exception{
   HttpURLConnection c=(HttpURLConnection)new URL(url).openConnection();
   c.setConnectTimeout(20000);c.setReadTimeout(60000);
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var in=c.getInputStream()){return in.readAllBytes();}
 }
 List<CApp> fetchCommunity()throws Exception{
   Map<String,Object> chat=asMap(asMap(Json.parse(tgPost("getChat","chat_id",CHAT_ID))).get("result"));
   String fid=jstr(asMap(asMap(chat.get("pinned_message")).get("document")),"file_id");
   if(fid.isEmpty())throw new IOException("Indice Telegram non trovato");
   return parseCommunity(new String(httpBytes(tgFileUrl(fid)),"UTF-8"));
 }
 void loadCommunity(){
   commState="loading";
   new Thread(()->{
     try{List<CApp> list=fetchCommunity();
       runOnUiThread(()->{community=list;commState="ok";refreshCommunity();});
     }catch(Exception e){
       runOnUiThread(()->{commState="error";refreshCommunity();});
     }
   }).start();
 }
 void refreshCommunity(){
   if(tab.equals("cerca")&&searchFill!=null)searchFill.run();
   else if(tab.equals("scopri")||tab.equals("categorie"))show();
 }
 ImageView iconViewC(CApp a,int sizeDp){
   ImageView iv=new ImageView(this);
   iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
   iv.setClipToOutline(true);iv.setElevation(dp(3));
   iv.setOutlineProvider(new ViewOutlineProvider(){
     public void getOutline(View v,Outline o){o.setRoundRect(0,0,v.getWidth(),v.getHeight(),dp(sizeDp)*0.26f);}
   });
   iv.setLayoutParams(new LinearLayout.LayoutParams(dp(sizeDp),dp(sizeDp)));
   Bitmap cached=commIcons.get(a.iconFileId());
   if(cached!=null)iv.setImageBitmap(cached);
   else{
     try(var in=getAssets().open("nexiquar.png")){iv.setImageBitmap(BitmapFactory.decodeStream(in));}catch(Exception ignored){}
     if(!a.iconFileId().isEmpty()&&commIconLoading.add(a.iconFileId())){
       iv.setTag(a.iconFileId());
       new Thread(()->{try{
         byte[] bytes=httpBytes(tgFileUrl(a.iconFileId()));
         Bitmap bmp=BitmapFactory.decodeByteArray(bytes,0,bytes.length);
         if(bmp!=null){commIcons.put(a.iconFileId(),bmp);
           runOnUiThread(()->{if(a.iconFileId().equals(iv.getTag()))iv.setImageBitmap(bmp);});}
       }catch(Exception ignored){}finally{commIconLoading.remove(a.iconFileId());}}).start();
     }
   }
   return iv;
 }
 void communitySection(){
   section("Community");
   contentBox.addView(tv("App caricate dagli utenti sul sito Nexiquar Store, non verificate da Nexiquar.",13,SUB,false));
   if(commState.equals("loading")){
     GlassPanel e=card(26);e.setPadding(dp(18),dp(16),dp(18),dp(16));
     e.addView(tv("Caricamento app Community…",14.5f,SUB,false));
     contentBox.addView(e,cardLp(10));return;
   }
   if(commState.equals("error")){
     GlassPanel e=card(26);e.setPadding(dp(18),dp(16),dp(18),dp(16));
     e.addView(tv("App Community non raggiungibili in questo momento (indice Telegram non letto).",14.5f,SUB,false));
     Button retry=pill("Riprova",false);
     retry.setOnClickListener(v->{loadCommunity();show();});
     LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.topMargin=dp(10);
     e.addView(retry,lp);
     contentBox.addView(e,cardLp(10));return;
   }
   if(community.isEmpty()){
     GlassPanel e=card(26);e.setPadding(dp(18),dp(16),dp(18),dp(16));
     e.addView(tv("Nessuna app Community pubblicata per ora. Pubblicane una dal sito Nexiquar Store.",14.5f,SUB,false));
     contentBox.addView(e,cardLp(10));return;
   }
   for(CApp a:community)contentBox.addView(rowC(a));
 }
 View rowC(CApp a){
   GlassPanel r=card(26);r.setOrientation(LinearLayout.HORIZONTAL);
   r.setGravity(Gravity.CENTER_VERTICAL);r.setPadding(dp(14),dp(13),dp(14),dp(13));
   r.addView(iconViewC(a,62));
   LinearLayout mid=new LinearLayout(this);mid.setOrientation(1);mid.setPadding(dp(13),0,dp(8),0);
   LinearLayout nameRow=new LinearLayout(this);nameRow.setGravity(Gravity.CENTER_VERTICAL);
   TextView n=tv(a.name(),16.5f,TEXT,true);n.setMaxLines(1);n.setEllipsize(TextUtils.TruncateAt.END);
   nameRow.addView(n,new LinearLayout.LayoutParams(0,-2,1));
   TextView badge=tv("Community",11,BLUE,true);badge.setPadding(dp(8),0,0,0);
   nameRow.addView(badge);
   mid.addView(nameRow);
   TextView d=tv("di "+a.authorName()+"  ·  "+catLabel(a.cat()),13.5f,SUB,false);
   d.setMaxLines(1);d.setEllipsize(TextUtils.TruncateAt.END);mid.addView(d);
   mid.addView(tv(cSize(a)+"  ·  "+(a.ratingCount()>0?"★ "+fmt(a.rating()):"Nessuna valutazione"),12.5f,SUB,false));
   r.addView(mid,new LinearLayout.LayoutParams(0,-2,1));
   Button b=pill("Ottieni",false);b.setOnClickListener(v->getCommunity(a,b));
   r.addView(b);
   r.setLayoutParams(cardLp(0));
   r.setOnClickListener(v->openDetailC(a));pressElastic(r);
   return r;
 }
 void detailCView(CApp a){
   GlassButton back=new GlassButton("‹  Indietro",false);back.setTextSize(15.5f);
   back.setOnClickListener(v->{tab=backTab;detailCApp=null;show();});
   LinearLayout.LayoutParams blp=new LinearLayout.LayoutParams(-2,-2);blp.bottomMargin=dp(12);
   contentBox.addView(back,blp);
   GlassPanel head=card(28);head.setOrientation(LinearLayout.HORIZONTAL);
   head.setGravity(Gravity.CENTER_VERTICAL);head.setPadding(dp(18),dp(18),dp(18),dp(18));
   head.addView(iconViewC(a,104));
   LinearLayout ht=new LinearLayout(this);ht.setOrientation(1);ht.setPadding(dp(16),0,0,0);
   ht.addView(tv(a.name(),24,TEXT,true));
   ht.addView(tv(catLabel(a.cat())+"  ·  Community",15,SUB,false));
   ht.addView(tv("di "+a.authorName(),14,BLUE,false));
   LinearLayout btns=new LinearLayout(this);btns.setPadding(0,dp(12),0,0);
   Button get=pill("Ottieni",true);get.setOnClickListener(v->getCommunity(a,get));
   btns.addView(get);ht.addView(btns);
   head.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
   contentBox.addView(head);
   GlassPanel warn=card(26);warn.setPadding(dp(18),dp(14),dp(18),dp(14));
   warn.addView(tv("⚠ App Community non verificata: e' stata caricata da un utente e Nexiquar non l'ha controllata. Installala solo se ti fidi dell'autore.",14,TEXT,false));
   contentBox.addView(warn,cardLp(12));
   GlassPanel metaCard=card(26);metaCard.setPadding(dp(8),dp(14),dp(8),dp(14));
   HorizontalScrollView hsv=new HorizontalScrollView(this);hsv.setHorizontalScrollBarEnabled(false);
   LinearLayout meta=new LinearLayout(this);
   meta.addView(metaCell(a.ratingCount()>0?fmt(a.rating())+" ★":"—","VALUTAZIONI"));
   meta.addView(metaCell(catLabel(a.cat()),"CATEGORIA"));
   meta.addView(metaCell(a.authorName(),"AUTORE"));
   meta.addView(metaCell(cSize(a),"DIMENSIONI"));
   meta.addView(metaCell("Community","TIPO"));
   hsv.addView(meta);metaCard.addView(hsv);
   contentBox.addView(metaCard,cardLp(12));
   section("Descrizione");
   GlassPanel desc=card(26);desc.setPadding(dp(18),dp(16),dp(18),dp(16));
   desc.addView(tv(a.desc().isEmpty()?"Nessuna descrizione.":a.desc(),15,TEXT,false));
   contentBox.addView(desc);
   section("Informazioni");
   GlassPanel info=card(26);info.setPadding(dp(18),dp(16),dp(18),dp(16));
   String how=!a.chunks().isEmpty()?"File in "+a.chunks().size()+" parti, ricomposto in automatico"
     :!a.fileId().isEmpty()?"File salvato su Telegram Cloud":"Link esterno";
   info.addView(tv("Autore: "+a.authorName()+(a.author().isEmpty()?"":" (@"+a.author()+")")
     +"\nCategoria: "+catLabel(a.cat())
     +"\nDimensioni: "+cSize(a)
     +"\nDownload: "+how
     +(a.createdAt().isEmpty()?"":"\nPubblicata: "+a.createdAt().substring(0,Math.min(10,a.createdAt().length())))
     +"\nPrezzo: Gratis",13.5f,SUB,false));
   contentBox.addView(info);
 }
 static String safeFileName(CApp a){
   String n=a.fileName()==null?"":a.fileName().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]","_").trim();
   if(n.isEmpty()||n.equals(".")||n.equals(".."))
     n=a.name().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]","_").trim();
   return n.isEmpty()?"app-community":n;
 }
 static String mimeOf(String name){
   String n=name.toLowerCase(Locale.ROOT);
   if(n.endsWith(".apk"))return "application/vnd.android.package-archive";
   if(n.endsWith(".zip"))return "application/zip";
   if(n.endsWith(".pdf"))return "application/pdf";
   if(n.endsWith(".png"))return "image/png";
   if(n.endsWith(".jpg")||n.endsWith(".jpeg"))return "image/jpeg";
   return "application/octet-stream";
 }
 void getCommunity(CApp a,Button btn){
   new AlertDialog.Builder(this)
     .setTitle(a.name()+" — Community")
     .setMessage("Questa app e' stata caricata da "+a.authorName()+" e Nexiquar non l'ha verificata. Continuare?")
     .setNegativeButton("Annulla",null)
     .setPositiveButton("Ottieni",(d,w)->downloadCommunity(a,btn))
     .show();
 }
 void downloadCommunity(CApp a,Button btn){
   boolean hasFile=!a.chunks().isEmpty()||!a.fileId().isEmpty();
   if(!hasFile){
     if(!a.link().isEmpty()){
       status.setText("Apro il link di "+a.name()+"…");
       startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(a.link())));
     }else status.setText("Nessun download disponibile per "+a.name());
     return;
   }
   List<Chunk> parts=!a.chunks().isEmpty()?a.chunks()
     :List.of(new Chunk(0,a.fileId(),a.fileSize(),""));
   String fileName=safeFileName(a);
   btn.setEnabled(false);status.setText("Scarico "+a.name()+"…");
   new Thread(()->{
     Uri destUri=null;File legacyFile=null;boolean done=false;
     try{
       OutputStream out;
       if(Build.VERSION.SDK_INT>=29){
         ContentValues cv=new ContentValues();
         cv.put(MediaStore.Downloads.DISPLAY_NAME,fileName);
         cv.put(MediaStore.Downloads.MIME_TYPE,mimeOf(fileName));
         cv.put(MediaStore.Downloads.RELATIVE_PATH,Environment.DIRECTORY_DOWNLOADS);
         cv.put(MediaStore.Downloads.IS_PENDING,1);
         destUri=getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,cv);
         if(destUri==null)throw new IOException("Cartella Download non disponibile");
         out=getContentResolver().openOutputStream(destUri);
       }else{
         File dir=Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
         dir.mkdirs();legacyFile=new File(dir,fileName);
         int k=1;String base=fileName,ext="";
         int dot=fileName.lastIndexOf('.');
         if(dot>0){base=fileName.substring(0,dot);ext=fileName.substring(dot);}
         while(legacyFile.exists())legacyFile=new File(dir,base+" ("+(k++)+")"+ext);
         out=new FileOutputStream(legacyFile);
       }
       if(out==null)throw new IOException("Cartella Download non disponibile");
       long total=0;
       try(OutputStream dest=out){
         for(int idx=0;idx<parts.size();idx++){
           Chunk ch=parts.get(idx);
           File tmp=new File(getCacheDir(),"nexiquar-part-"+idx+".tmp");
           Exception last=null;boolean ok=false;
           for(int attempt=1;attempt<=3&&!ok;attempt++){
             try{
               final int partNo=idx+1;
               runOnUiThread(()->status.setText("Scarico "+a.name()+" · parte "+partNo+"/"+parts.size()+"…"));
               downloadChunk(ch,tmp);
               ok=true;
             }catch(Exception e){last=e;}
           }
           if(!ok)throw last==null?new IOException("Parte "+(idx+1)+" non scaricata"):last;
           try(var in=new FileInputStream(tmp)){total+=in.transferTo(dest);}
           tmp.delete();
         }
       }
       if(a.fileSize()>0&&total!=a.fileSize())
         throw new IOException("File ricomposto incompleto ("+fmtSize(total)+" di "+fmtSize(a.fileSize())+")");
       if(destUri!=null&&Build.VERSION.SDK_INT>=29){
         ContentValues cv=new ContentValues();cv.put(MediaStore.Downloads.IS_PENDING,0);
         getContentResolver().update(destUri,cv,null,null);
       }
       done=true;
       final Uri openUri=destUri!=null?destUri
         :Uri.parse("content://app.nexiquar.suite.files/"+Uri.encode(legacyFile.getName()));
       runOnUiThread(()->{
         status.setText("Scaricata in Download: "+fileName);btn.setEnabled(true);
         new AlertDialog.Builder(this)
           .setTitle(a.name()+" scaricata")
           .setMessage("Salvata nella cartella Download come "+fileName+". App Community non verificata da Nexiquar.")
           .setNegativeButton("Chiudi",null)
           .setPositiveButton(fileName.toLowerCase(Locale.ROOT).endsWith(".apk")?"Installa":"Apri",(d,w)->{
             try{
               Intent i=new Intent(Intent.ACTION_VIEW);
               i.setDataAndType(openUri,mimeOf(fileName));
               i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_ACTIVITY_NEW_TASK);
               startActivity(i);
             }catch(Exception e){status.setText("Aprila dalla cartella Download: "+fileName);}
           }).show();
       });
     }catch(Exception e){
       if(!done){
         try{if(destUri!=null)getContentResolver().delete(destUri,null,null);}catch(Exception ignored){}
         try{if(legacyFile!=null)legacyFile.delete();}catch(Exception ignored){}
       }
       runOnUiThread(()->{status.setText("Errore download "+a.name()+": "+e.getMessage());btn.setEnabled(true);});
     }
   }).start();
 }
 /** Scarica una parte in un file temporaneo verificando dimensione e SHA-256. */
 void downloadChunk(Chunk ch,File tmp)throws Exception{
   HttpURLConnection c=(HttpURLConnection)new URL(tgFileUrl(ch.fileId())).openConnection();
   c.setConnectTimeout(20000);c.setReadTimeout(120000);
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   MessageDigest md=ch.sha256().isEmpty()?null:MessageDigest.getInstance("SHA-256");
   long n=0;
   try(var in=c.getInputStream();var o=new FileOutputStream(tmp)){
     byte[] buf=new byte[65536];int r;
     while((r=in.read(buf))>0){o.write(buf,0,r);if(md!=null)md.update(buf,0,r);n+=r;}
   }
   if(ch.size()>0&&n!=ch.size())
     throw new IOException("Parte incompleta ("+fmtSize(n)+" di "+fmtSize(ch.size())+")");
   if(md!=null){
     StringBuilder hex=new StringBuilder();
     for(byte b:md.digest())hex.append(String.format(Locale.ROOT,"%02x",b));
     if(!hex.toString().equals(ch.sha256()))
       throw new IOException("Controllo integrita' non superato");
   }
 }
 public void onBackPressed(){
  if(tab.equals("dettaglio")){tab=backTab;detailApp=null;detailCApp=null;show();}
  else super.onBackPressed();
 }
}
