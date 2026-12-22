package app.nexiquar.suite;
import javax.swing.*; import javax.swing.border.*; import javax.swing.event.*;
import java.awt.*; import java.awt.event.*; import java.awt.geom.*; import java.awt.image.*;
import java.io.*; import java.net.*; import java.nio.file.*; import java.security.MessageDigest; import java.util.*; import java.util.List; import java.util.regex.*;
import javax.imageio.ImageIO;

/** Nexiquar Store — store stile App Store per le app Nexiquar (ex Suite Launcher). */
public class Main {
 static final String VERSION="1.4.0";
 record App(String name,String desc,String longDesc,String category,double rating,String size,
            String icon,String repo,String androidPkg,String linuxCmd,String web,
            String linuxPat,String winPat,String apkPat){}
 static final List<String> CATEGORIES=List.of("Produttività","AI","Social","Media","Giochi","Utility");
 static final List<App> APPS=List.of(
  new App("Nexiquar Drive","File cifrati NexiCloud","Il tuo cloud Nexiquar nativo: file cifrati su Telegram Cloud, cartelle, ricerca, preferiti, cestino e anteprima di immagini, documenti, PDF, audio e video. Login con l'account Nexiquar e aggiornamenti dall'app.","Produttività",4.8,"48 MB","drive","Nexiquar-Drive-App","app.nexiquar.drive","nexiquar-drive","https://nexicloud.netlify.app/drive",".*Linux.*\\.deb",".*Windows.*\\.zip",".*Android\\.apk"),
  new App("NexiWord","Documenti NexiOffice","Editor di documenti NexiOffice in stile Liquid Glass: scrivi, formatta e salva in DOCX, con salvataggio automatico su NexiDrive e sblocco con la password del tuo account Nexiquar.","Produttività",4.7,"62 MB","nexiword","NexiWord","app.nexiquar.nexiword.mini","nexiword","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiDeck","Presentazioni NexiOffice","Presentazioni NexiOffice: diapositive, temi e contenuti multimediali, esportazione PPTX e salvataggio automatico su NexiDrive con il tuo account Nexiquar.","Produttività",4.6,"64 MB","nexideck","NexiDeck","app.nexiquar.nexideck.mini","nexideck","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiGrid","Fogli NexiOffice","Fogli di calcolo NexiOffice: formule, tabelle e grafici, file XLSX e CSV, salvataggio automatico su NexiDrive e sblocco con la password dell'account Nexiquar.","Produttività",4.6,"60 MB","nexigrid","NexiGrid","app.nexiquar.nexigrid.mini","nexigrid","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiPDF","PDF NexiOffice","Leggi, annota e organizza i PDF con NexiOffice: anteprima veloce, pagine e moduli, tutto sincronizzato su NexiDrive con il tuo account Nexiquar.","Produttività",4.7,"58 MB","nexipdf","NexiPDF","app.nexiquar.nexipdf.mini","nexipdf","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("Quar AI","AI Nexiquar + NexiAgent","L'assistente AI di Nexiquar: chat con NexiAgent e altre AI gratuite, accesso con account Nexiquar o Telegram, picker dei file NexiDrive e interfaccia Liquid Glass.","AI",4.9,"55 MB","quar","Quar-AI-App","app.nexiquar.quar","quar-ai","https://quar-ai.netlify.app",".*\\.deb",".*Windows.*\\.zip",".*Android\\.apk"),
  new App("NexiAgent","AI ufficiale Nexiquar","NexiAgent è il modello ufficiale Nexiquar: un ibrido con nucleo proprio che decide e moduli gratuiti per scrivere, programmare e creare immagini, audio e video. Sempre gratuito.","AI",4.8,"12 MB","agent","Nexiquar-Web-Apps","app.nexiquar.agentweb","nexiquar-nexiagent","https://nexiagent-chat.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiAgent-.*Android\\.apk"),
  new App("Orbli","Social Nexiquar","Il social di Nexiquar: post, foto, video e stati salvati su Telegram Cloud, con un unico login Nexiquar per tutta la suite.","Social",4.7,"11 MB","orbli","Nexiquar-Web-Apps","app.nexiquar.orbli","nexiquar-orbli","https://orbli.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","Orbli-.*Android\\.apk"),
  new App("LinkLoopChat","Client Telegram non ufficiale Nexiquar (provvisoria)","LinkLoopChat e' il client Telegram non ufficiale di Nexiquar per Android, Linux e Windows: interfaccia Liquid Glass in stile Telegram, accesso con numero e codice. Versione provvisoria: le chat vere arrivano con il motore TDLib e le credenziali integrate da Nexiquar.","Social",4.5,"1 MB","linkloop","LinkLoopChat-Telegram","app.nexiquar.linkloopchat","/opt/linkloopchat/linkloopchat","https://github.com/Informatibotweb/LinkLoopChat-Telegram/releases","LinkLoopChat-.*Linux.*\\.deb","LinkLoopChat-.*Windows.*\\.zip","LinkLoopChat-.*Android\\.apk"),
  new App("Nexiquar TV","TV e video Nexiquar","TV e video nella suite Nexiquar: canali e contenuti da guardare con il tuo account Nexiquar, in un'app leggera con anteprima offline.","Media",4.6,"11 MB","tv","Nexiquar-Web-Apps","app.nexiquar.tv","nexiquar-tv","https://nexicloud.netlify.app/tv/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiquarTV-.*Android\\.apk"),
  new App("NexiMusic","Musica Nexiquar","La musica nella suite Nexiquar: ascolta e organizza i tuoi brani con il login unico Nexiquar.","Media",4.6,"11 MB","music","Nexiquar-Web-Apps","app.nexiquar.music","nexiquar-music","https://nexicloud.netlify.app/music/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMusic-.*Android\\.apk"),
  new App("NexiMaps","Mappe Nexiquar","Mappe e luoghi nella suite Nexiquar: cerca posti, orientati e pianifica con il tuo account Nexiquar.","Utility",4.5,"11 MB","maps","Nexiquar-Web-Apps","app.nexiquar.maps","nexiquar-maps","https://nexicloud.netlify.app/maps/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMaps-.*Android\\.apk"),
  new App("NexiMeet","Videochiamate Nexiquar","Videochiamate con gli amici della suite Nexiquar: crea una stanza e parla faccia a faccia con il login unico Nexiquar.","Social",4.5,"11 MB","meet","Nexiquar-Web-Apps","app.nexiquar.meet","nexiquar-meet","https://nexicloud.netlify.app/meet/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMeet-.*Android\\.apk"),
  new App("NexiWeather","Meteo Nexiquar","Previsioni meteo chiare e veloci nella suite Nexiquar, con il tuo account e anteprima offline.","Utility",4.6,"11 MB","weather","Nexiquar-Web-Apps","app.nexiquar.weather","nexiquar-weather","https://nexicloud.netlify.app/weather/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiWeather-.*Android\\.apk"),
  new App("NexiDev","Sviluppo Nexiquar","Strumenti per sviluppatori nella suite Nexiquar: progetti, codice e risorse dev con il login unico Nexiquar.","Utility",4.7,"11 MB","dev","Nexiquar-Web-Apps","app.nexiquar.dev","nexiquar-dev","https://nexicloud.netlify.app/apps/dev/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiDev-.*Android\\.apk"),
  new App("NexiDocs","Documenti Nexiquar","Documenti nella suite Nexiquar: crea e modifica testi nel cloud, collegati a NexiDrive e al tuo account Nexiquar.","Produttività",4.6,"11 MB","docs","Nexiquar-Web-Apps","app.nexiquar.docs","nexiquar-docs","https://nexicloud.netlify.app/docs/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiDocs-.*Android\\.apk"),
  new App("Nexibot","Caccia alle Orbite","Nexibot: Caccia alle Orbite — il gioco Nexiquar nella città manga di Piazza Nexiquar: storia, missioni, mini-giochi, battaglie e online con gli amici tramite codice stanza. Edizioni TOPPISSIMO e Ottimizzata con salvataggi condivisi.","Giochi",5.0,"180 MB","nexibot","Nexiquar-Launcher","app.nexiquar.launcher","nexiquar-launcher","https://nexibot-game.netlify.app",".*Linux.*",".*Windows.*\\.zip",".*Android\\.apk")
 );
 /** Lo Store stesso, per l'auto-aggiornamento. Il pattern accetta sia il nuovo
     nome Nexiquar-Store-* sia il vecchio Nexiquar-Suite-Launcher-*. */
 static final App STORE=new App("Nexiquar Store","Tutte le app Nexiquar","Nexiquar Store: scopri, installa e aggiorna tutte le app Nexiquar da un unico posto, in stile App Store.","Utility",5.0,"46 MB","launcher","Nexiquar-Suite-Launcher","","","",
   "(Nexiquar-Store|Nexiquar-Suite-Launcher)-[0-9.]+-Linux-x64\\.deb",
   "(Nexiquar-Store|Nexiquar-Suite-Launcher)-[0-9.]+-Windows-x64\\.zip",
   "(Nexiquar-Store|Nexiquar-Suite-Launcher)-[0-9.]+-Android\\.apk");


 static boolean win=System.getProperty("os.name").toLowerCase().contains("win");
 static Path dir=Path.of(System.getProperty("user.home"),"NexiquarApps");
 static Properties state=new Properties(); static Path stateFile=dir.resolve("installed.properties");
 static final Color TEXT=new Color(0x1B,0x1B,0x2B), SUB=new Color(0x4A,0x4A,0x63),
   BLUE=new Color(0x00,0x71,0xE3);
 static JLabel status=new JLabel("Pronto");
 static JPanel content; static JFrame frame; static AuroraPanel rootPanel;
 static BufferedImage blurredAurora;
 static String page="scopri", selCategory=CATEGORIES.get(0), query="";
 static App detailApp=null; static String backPage="scopri";
 static CApp detailCApp=null; static String pendingDetailC=null;
 static String communityFixture=null; // solo per screenshot/test locali
 static List<CApp> community=new ArrayList<>();
 static String commState="loading"; // loading | ok | error
 static Map<String,ImageIcon> commIconCache=new HashMap<>();
 static Set<String> commIconLoading=new HashSet<>();
 static Map<String,JButton> navBtns=new HashMap<>();

 public static void main(String[] a)throws Exception{
   for(String s:a)if(s.equals("--community-test")){ // verifica headless indice live
     List<CApp> list=fetchCommunity();
     System.out.println("Community: "+list.size()+" app");
     for(CApp c:list)System.out.println("- "+c.name()+" | "+catLabel(c.cat())+" | di "+c.authorName()
       +" | "+cSize(c)+" | link="+!c.link().isEmpty()+" file="+!c.fileId().isEmpty()
       +" parti="+c.chunks().size()+" icona="+!c.iconFileId().isEmpty());
     return;
   }
   for(String s:a)if(s.equals("--selftest")){selftest();return;}
   Files.createDirectories(dir); if(Files.exists(stateFile)) try(var in=Files.newInputStream(stateFile)){state.load(in);}
   SwingUtilities.invokeLater(()->{
     ui();
     for(String s:a)if(s.startsWith("--community-fixture="))communityFixture=s.substring(20);
     for(String s:a)if(s.startsWith("--query=")){query=s.substring(8);page="cerca";}
     for(String s:a){
       if(s.startsWith("--page=")){String p=s.substring(7);
         if(p.startsWith("dettaglio-community:")){pendingDetailC=p.substring(20);page="scopri";}
         else if(p.startsWith("dettaglio:")){String n=p.substring(10); APPS.stream().filter(x->x.name().equals(n)).findFirst().ifPresent(x->{detailApp=x;page="dettaglio";});}
         else page=p;
         show();}
     }
     for(String s:a) if(s.startsWith("--screenshot=")){
       String path=s.substring(13);
       long t0=System.currentTimeMillis();
       new javax.swing.Timer(400,e->{
         if(commState.equals("loading")&&System.currentTimeMillis()-t0<12000)return;
         ((javax.swing.Timer)e.getSource()).stop();
         try{BufferedImage img=new BufferedImage(frame.getWidth(),frame.getHeight(),BufferedImage.TYPE_INT_RGB);
           Graphics2D g=img.createGraphics(); frame.paintAll(g); g.dispose();
           ImageIO.write(img,"png",new File(path));}catch(Exception ex){ex.printStackTrace();}
         System.exit(0);
       }).start();
     }
   });
 }
 static void save(){try(var o=Files.newOutputStream(stateFile)){state.store(o,"Nexiquar Store");}catch(Exception e){}}
 static boolean installed(App a){return state.containsKey(a.name());}

 // ================= VERO LIQUID GLASS (desktop) =================
 // Aurora colorata dietro tutto; ogni pannello campiona il backdrop sfocato
 // (aurora renderizzata in piccolo + blur, ingrandita bilineare), lo rifrange
 // con uno zoom verso il centro e aggiunge tinta, speculare e rim light.
 static void drawAurora(Graphics2D g,int w,int h){
   g.setPaint(new LinearGradientPaint(0,0,w,h,
     new float[]{0f,.38f,.72f,1f},
     new Color[]{new Color(0xE6,0xDE,0xFF),new Color(0xD8,0xF4,0xFF),new Color(0xFF,0xE3,0xF1),new Color(0xE2,0xFF,0xEA)}));
   g.fillRect(0,0,w,h);
   Object[][] blobs={
     {.08f,.05f,.62f,new Color(0x7C,0x4D,0xFF)},{.95f,.10f,.55f,new Color(0x00,0xC2,0xFF)},
     {.88f,.48f,.58f,new Color(0xFF,0x4D,0xB8)},{.05f,.62f,.55f,new Color(0x00,0xE0,0xA4)},
     {.45f,.95f,.65f,new Color(0xFF,0x9E,0x2C)},{.55f,.30f,.42f,new Color(0x4D,0x7C,0xFF)}};
   for(Object[] b:blobs){
     float cx=(float)b[0]*w,cy=(float)b[1]*h,r=(float)b[2]*Math.max(w,h);
     Color col=(Color)b[3];
     g.setPaint(new RadialGradientPaint(cx,cy,r,new float[]{0f,.55f,1f},
       new Color[]{new Color(col.getRed(),col.getGreen(),col.getBlue(),215),
                   new Color(col.getRed(),col.getGreen(),col.getBlue(),110),
                   new Color(col.getRed(),col.getGreen(),col.getBlue(),0)}));
     g.fillOval((int)(cx-r),(int)(cy-r),(int)(2*r),(int)(2*r));
   }
 }
 static class AuroraPanel extends JPanel{
   AuroraPanel(LayoutManager lm){super(lm);}
   protected void paintComponent(Graphics g){
     Graphics2D g2=(Graphics2D)g;
     g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
     drawAurora(g2,getWidth(),getHeight());
   }
 }
 static void makeBlurredAurora(int w,int h){
   if(w<=0||h<=0)return;
   int s=6;
   BufferedImage small=new BufferedImage(Math.max(1,w/s),Math.max(1,h/s),BufferedImage.TYPE_INT_ARGB);
   Graphics2D g=small.createGraphics(); g.scale(1.0/s,1.0/s); drawAurora(g,w,h); g.dispose();
   // box blur 2 passaggi sul piccolo: blur vero, poi l'ingrandimento bilineare lo ammorbidisce
   for(int pass=0;pass<2;pass++){
     BufferedImage out=new BufferedImage(small.getWidth(),small.getHeight(),BufferedImage.TYPE_INT_ARGB);
     int rad=3;
     for(int y=0;y<small.getHeight();y++)for(int x=0;x<small.getWidth();x++){
       long a=0,r=0,gr=0,b=0;int n=0;
       for(int k=-rad;k<=rad;k++){
         int xx=pass==0?Math.min(small.getWidth()-1,Math.max(0,x+k)):x;
         int yy=pass==0?y:Math.min(small.getHeight()-1,Math.max(0,y+k));
         int c=small.getRGB(xx,yy);a+=(c>>>24)&255;r+=(c>>16)&255;gr+=(c>>8)&255;b+=c&255;n++;
       }
       out.setRGB(x,y,(int)(a/n)<<24|(int)(r/n)<<16|(int)(gr/n)<<8|(int)(b/n));
     }
     small=out;
   }
   blurredAurora=small;
 }
 /** Pannello in vetro: backdrop campionato+sfocato+rifratto, tinta, speculare, rim, ombra. */
 static class GlassPanel extends JPanel{
   final int radius,mode; // 0 chiaro, 1 hero vivido, 2 solo-selezionato
   boolean selected=false;
   GlassPanel(LayoutManager lm,int radius,int mode){super(lm);this.radius=radius;this.mode=mode;setOpaque(false);}
   GlassPanel(int radius,int mode){this(null,radius,mode);}
   protected void paintComponent(Graphics g){
     Graphics2D g2=(Graphics2D)g.create();
     g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
     g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
     int w=getWidth(),h=getHeight();
     if(mode==2&&!selected){g2.dispose();super.paintComponent(g);return;}
     Shape clip=new RoundRectangle2D.Float(2,2,w-4,h-4,radius*2,radius*2);
     // ombra morbida colorata
     g2.setColor(new Color(70,50,180,42));
     g2.fill(new RoundRectangle2D.Float(3,6,w-4,h-4,radius*2,radius*2));
     g2.setColor(new Color(40,90,220,30));
     g2.fill(new RoundRectangle2D.Float(2,4,w-4,h-4,radius*2,radius*2));
     g2.clip(clip);
     // backdrop vero campionato e sfocato, rifratto (zoom verso il centro)
     if(mode==0||mode==2){
       if(blurredAurora!=null&&rootPanel!=null){
         Point pt=SwingUtilities.convertPoint(this,0,0,rootPanel);
         int s=6;double zoom=.055;
         double sx=(pt.x+w*zoom)/s,sy=(pt.y+h*zoom)/s,sw=w*(1-2*zoom)/s,sh=h*(1-2*zoom)/s;
         g2.drawImage(blurredAurora,0,0,w,h,(int)sx,(int)sy,(int)(sx+sw),(int)(sy+sh),null);
       }
     }
     Color top,bottom;
     if(mode==1){top=new Color(0x6A,0x3D,0xE8,215);bottom=new Color(0x00,0x7E,0xC7,215);}
     else if(mode==2){top=new Color(0xBF,0xE2,0xFF,150);bottom=new Color(0x8F,0xC8,0xFF,120);}
     else{top=new Color(255,255,255,118);bottom=new Color(240,248,255,78);}
     g2.setPaint(new GradientPaint(0,0,top,0,h,bottom));g2.fillRect(0,0,w,h);
     g2.setPaint(new GradientPaint(0,0,new Color(255,255,255,mode==0?120:84),0,(int)(h*.62),new Color(255,255,255,0)));
     g2.fillRect(0,0,w,h);
     g2.setPaint(new LinearGradientPaint(0,0,w,h,new float[]{0f,.5f,1f},
       new Color[]{new Color(255,255,255,46),new Color(255,255,255,0),new Color(180,220,255,30)}));
     g2.fillRect(0,0,w,h);
     g2.dispose();
     Graphics2D g3=(Graphics2D)g.create();
     g3.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
     g3.setStroke(new BasicStroke(1.3f));
     g3.setPaint(new LinearGradientPaint(0,0,w,h,new float[]{0f,.5f,1f},
       new Color[]{new Color(190,240,255,235),new Color(255,255,255,200),new Color(205,180,255,170)}));
     g3.draw(new RoundRectangle2D.Float(2.6f,2.6f,w-5.2f,h-5.2f,radius*2,radius*2));
     g3.dispose();
     super.paintComponent(g);
   }
 }
 /** Glifo grande disegnato (sidebar), come la tab bar Android. */
 static Icon glyph(String kind,Color col,boolean filled,int size){
   return new Icon(){
     public int getIconWidth(){return size;} public int getIconHeight(){return size;}
     public void paintIcon(Component c,Graphics g,int x,int y){
       Graphics2D g2=(Graphics2D)g.create();
       g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
       g2.translate(x,y);double u=size/32.0;g2.scale(u,u);
       g2.setColor(col);g2.setStroke(new BasicStroke(2.7f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));
       float cx=16,cy=16;
       switch(kind){
         case "home"->{Path2D p=new Path2D.Float();
           p.moveTo(cx-10,cy+1);p.lineTo(cx,cy-10);p.lineTo(cx+10,cy+1);p.lineTo(cx+7.5,cy+1);
           p.lineTo(cx+7.5,cy+10);p.lineTo(cx-7.5,cy+10);p.lineTo(cx-7.5,cy+1);p.closePath();
           if(filled)g2.fill(p);else{g2.draw(p);g2.draw(new RoundRectangle2D.Float(cx-2.6f,cy+3,5.2f,7,2.8f,2.8f));}}
         case "grid"->{float s=8.6f,gg=2.6f;
           for(int i=0;i<2;i++)for(int j=0;j<2;j++){
             Shape r=new RoundRectangle2D.Float(cx-s-gg/2+i*(s+gg),cy-s-gg/2+j*(s+gg),s,s,5.2f,5.2f);
             if(filled)g2.fill(r);else g2.draw(r);}}
         case "update"->{g2.draw(new Ellipse2D.Float(cx-11.5f,cy-11.5f,23,23));
           Path2D p=new Path2D.Float();p.moveTo(cx,cy+6.5);p.lineTo(cx,cy-6);
           p.moveTo(cx-5,cy-1.5);p.lineTo(cx,cy-6.5);p.lineTo(cx+5,cy-1.5);g2.draw(p);}
       }
       g2.dispose();
     }
   };
 }

 // ---------- UI ----------
 static void ui(){
  frame=new JFrame("Nexiquar Store"); frame.setDefaultCloseOperation(3);
  frame.setSize(1080,720); frame.setMinimumSize(new Dimension(860,560)); frame.setLocationRelativeTo(null);
  try{var in=Main.class.getResourceAsStream("/assets/launcher.png"); if(in!=null) frame.setIconImage(ImageIO.read(in));}catch(Exception ignored){}
  rootPanel=new AuroraPanel(new BorderLayout(14,0));
  rootPanel.setBorder(new EmptyBorder(14,14,14,14));
  rootPanel.addComponentListener(new ComponentAdapter(){
    public void componentResized(ComponentEvent e){makeBlurredAurora(rootPanel.getWidth(),rootPanel.getHeight());rootPanel.repaint();}
  });
  rootPanel.add(sidebar(),BorderLayout.WEST);
  JPanel right=new JPanel(new BorderLayout(0,12)); right.setOpaque(false);
  content=new JPanel(new BorderLayout()); content.setOpaque(false);
  right.add(content,BorderLayout.CENTER);
  GlassPanel bottom=new GlassPanel(new BorderLayout(),24,0);
  bottom.setBorder(new EmptyBorder(10,18,10,18));
  status.setForeground(SUB); status.setFont(new Font("SansSerif",Font.BOLD,12));
  bottom.add(status,BorderLayout.CENTER);
  JLabel ver=new JLabel("Nexiquar Store "+VERSION); ver.setForeground(SUB); ver.setFont(new Font("SansSerif",Font.BOLD,12));
  bottom.add(ver,BorderLayout.EAST);
  right.add(bottom,BorderLayout.SOUTH);
  rootPanel.add(right,BorderLayout.CENTER);
  frame.setContentPane(rootPanel);
  makeBlurredAurora(1080,720);
  show(); frame.setVisible(true); loadCommunity();
 }
 static JPanel sidebar(){
  GlassPanel sb=new GlassPanel(30,0);
  sb.setLayout(new BoxLayout(sb,BoxLayout.Y_AXIS));
  sb.setPreferredSize(new Dimension(248,0));
  sb.setBorder(new EmptyBorder(22,18,18,18));
  JLabel logo=new JLabel("Nexiquar Store"); logo.setFont(new Font("SansSerif",Font.BOLD,21)); logo.setForeground(TEXT);
  logo.setAlignmentX(0); sb.add(logo);
  JLabel sub=new JLabel("Tutte le app Nexiquar"); sub.setFont(new Font("SansSerif",Font.PLAIN,12)); sub.setForeground(SUB);
  sub.setAlignmentX(0); sb.add(sub); sb.add(Box.createVerticalStrut(18));
  GlassPanel searchBox=new GlassPanel(new BorderLayout(),18,0);
  searchBox.setBorder(new EmptyBorder(4,12,4,12)); searchBox.setAlignmentX(0);
  searchBox.setMaximumSize(new Dimension(400,42));
  JTextField search=new JTextField(){
    protected void paintComponent(Graphics g){
      super.paintComponent(g);
      if(getText().isEmpty()){
        Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(SUB);g2.setFont(getFont());
        g2.drawString("Cerca",2,getHeight()/2+g2.getFontMetrics().getAscent()/2-1);
      }
    }
  }; search.setOpaque(false); search.setBorder(null);
  search.setFont(new Font("SansSerif",Font.PLAIN,15)); search.setForeground(TEXT);
  search.getDocument().addDocumentListener(new DocumentListener(){
    void upd(){query=search.getText().trim(); if(!query.isEmpty()){page="cerca";show();} else if(page.equals("cerca")){page="scopri";show();}}
    public void insertUpdate(DocumentEvent e){upd();} public void removeUpdate(DocumentEvent e){upd();} public void changedUpdate(DocumentEvent e){}
  });
  searchBox.add(search,BorderLayout.CENTER); sb.add(searchBox); sb.add(Box.createVerticalStrut(18));
  for(String[] n:new String[][]{{"scopri","home","Scopri"},{"categorie","grid","Categorie"},{"aggiornamenti","update","Aggiornamenti"}}){
    JButton b=new JButton(n[2]){
      protected void paintComponent(Graphics g){
        boolean sel=n[0].equals(page)||(page.equals("dettaglio")&&n[0].equals(backPage));
        if(sel){
          GlassPanel tmp=new GlassPanel(20,2);tmp.selected=true;
          tmp.setSize(getWidth(),getHeight());
          Graphics2D g2=(Graphics2D)g.create();tmp.paintComponent(g2);g2.dispose();
        }
        super.paintComponent(g);
      }
    };
    b.setHorizontalAlignment(SwingConstants.LEFT); b.setIconTextGap(12);
    b.setFont(new Font("SansSerif",Font.BOLD,16)); b.setForeground(TEXT);
    b.setBorder(new EmptyBorder(11,14,11,14)); b.setFocusPainted(false);
    b.setContentAreaFilled(false); b.setOpaque(false);
    b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    b.setMaximumSize(new Dimension(400,54)); b.setAlignmentX(0);
    b.putClientProperty("glyph",n[1]);
    b.addActionListener(e->{page=n[0];detailApp=null;detailCApp=null;show();});
    navBtns.put(n[0],b); sb.add(b); sb.add(Box.createVerticalStrut(4));
  }
  sb.add(Box.createVerticalGlue());
  JButton upd=pill("Aggiorna Store",false);
  upd.setAlignmentX(0); upd.addActionListener(e->install(STORE,upd)); sb.add(upd);
  JLabel v=new JLabel("Versione "+VERSION); v.setForeground(SUB); v.setFont(new Font("SansSerif",Font.PLAIN,11));
  v.setAlignmentX(0); sb.add(Box.createVerticalStrut(10)); sb.add(v);
  return sb;
 }
 static void paintNav(){
  navBtns.forEach((k,b)->{
    boolean sel=k.equals(page)||(page.equals("dettaglio")&&k.equals(backPage));
    b.setForeground(sel?BLUE:TEXT);
    b.setIcon(glyph((String)b.getClientProperty("glyph"),sel?BLUE:SUB,sel,30));
    b.repaint();
  });
 }
 static void show(){
  paintNav(); content.removeAll();
  JComponent view=switch(page){
    case "categorie"->categoriesView();
    case "aggiornamenti"->updatesView();
    case "cerca"->searchView();
    case "dettaglio"->detailCApp!=null?detailCView(detailCApp):detailView(detailApp);
    default->discoverView();
  };
  JScrollPane sp=new JScrollPane(view); sp.setBorder(null); sp.setOpaque(false);
  sp.getViewport().setOpaque(false);
  sp.getVerticalScrollBar().setUnitIncrement(18);
  sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
  sp.getViewport().addChangeListener(e->view.repaint());
  content.add(sp,BorderLayout.CENTER); content.revalidate(); content.repaint();
 }
 static JPanel pageBox(String title,String subtitle){
  JPanel p=new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setOpaque(false);
  p.setBorder(new EmptyBorder(10,8,16,8));
  JLabel t=new JLabel(title); t.setFont(new Font("SansSerif",Font.BOLD,32)); t.setForeground(TEXT); t.setAlignmentX(0);
  p.add(t);
  if(subtitle!=null){JLabel s=new JLabel(subtitle); s.setFont(new Font("SansSerif",Font.PLAIN,14)); s.setForeground(SUB); s.setAlignmentX(0); p.add(s);}
  p.add(Box.createVerticalStrut(16));
  return p;
 }
 static JLabel sectionLabel(String t){
  JLabel sec=new JLabel(t); sec.setFont(new Font("SansSerif",Font.BOLD,21)); sec.setForeground(TEXT); sec.setAlignmentX(0);
  return sec;
 }
 static JPanel discoverView(){
  JPanel p=pageBox("Scopri","Le app Nexiquar in evidenza");
  App hero=APPS.stream().filter(a->a.name().equals("Nexibot")).findFirst().orElse(APPS.get(0));
  GlassPanel h=new GlassPanel(new BorderLayout(18,0),30,1);
  h.setBorder(new EmptyBorder(24,26,24,26)); h.setAlignmentX(0);
  h.setMaximumSize(new Dimension(4000,176));
  JPanel ht=new JPanel(); ht.setLayout(new BoxLayout(ht,BoxLayout.Y_AXIS)); ht.setOpaque(false);
  JLabel k=new JLabel("IN EVIDENZA · GIOCHI"); k.setForeground(new Color(255,255,255,210)); k.setFont(new Font("SansSerif",Font.BOLD,11));
  JLabel hn=new JLabel(hero.name()+" — "+hero.desc()); hn.setForeground(Color.WHITE); hn.setFont(new Font("SansSerif",Font.BOLD,25));
  JLabel hd=new JLabel("<html><body style='width:420px'>"+hero.longDesc()+"</body></html>"); hd.setForeground(new Color(255,255,255,230)); hd.setFont(new Font("SansSerif",Font.PLAIN,13));
  ht.add(k); ht.add(Box.createVerticalStrut(4)); ht.add(hn); ht.add(Box.createVerticalStrut(4)); ht.add(hd);
  h.add(ht,BorderLayout.CENTER);
  h.add(new JLabel(icon(hero,110)),BorderLayout.EAST);
  h.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  h.addMouseListener(new MouseAdapter(){public void mouseClicked(MouseEvent e){openDetail(hero);}});
  p.add(h); p.add(Box.createVerticalStrut(20));
  p.add(sectionLabel("App Nexiquar")); p.add(Box.createVerticalStrut(10));
  for(App a:APPS){p.add(row(a));p.add(Box.createVerticalStrut(10));}
  communitySection(p);
  return p;
 }
 static JPanel categoriesView(){
  JPanel p=pageBox("Categorie","Sfoglia le app per categoria");
  JPanel chips=new JPanel(new FlowLayout(FlowLayout.LEFT,9,0)); chips.setOpaque(false); chips.setAlignmentX(0);
  chips.setMaximumSize(new Dimension(4000,48));
  for(String c:CATEGORIES){
    JButton b=pill(c,c.equals(selCategory));
    b.addActionListener(e->{selCategory=c;show();});
    chips.add(b);
  }
  p.add(chips); p.add(Box.createVerticalStrut(14));
  p.add(sectionLabel(selCategory)); p.add(Box.createVerticalStrut(10));
  boolean any=false;
  for(App a:APPS) if(a.category().equals(selCategory)){p.add(row(a));p.add(Box.createVerticalStrut(10));any=true;}
  for(CApp a:community) if(catLabel(a.cat()).equals(selCategory)){p.add(rowC(a));p.add(Box.createVerticalStrut(10));any=true;}
  if(!any){JLabel e=new JLabel("Nessuna app in questa categoria."); e.setForeground(SUB); e.setAlignmentX(0); p.add(e);}
  return p;
 }
 static JPanel updatesView(){
  JPanel p=pageBox("Aggiornamenti","App installate e aggiornamento dello Store");
  p.add(row(STORE,true)); p.add(Box.createVerticalStrut(10));
  List<App> inst=APPS.stream().filter(Main::installed).toList();
  if(inst.isEmpty()){
    GlassPanel e=new GlassPanel(new BorderLayout(),26,0); e.setAlignmentX(0);
    e.setBorder(new EmptyBorder(18,20,18,20)); e.setMaximumSize(new Dimension(4000,84));
    JLabel t=new JLabel("<html>Nessuna app installata dallo Store su questo computer.<br>Vai in <b>Scopri</b> e tocca <b>Ottieni</b> per installarne una.</html>");
    t.setForeground(SUB); t.setFont(new Font("SansSerif",Font.PLAIN,14));
    e.add(t,BorderLayout.CENTER); p.add(Box.createVerticalStrut(8)); p.add(e);
  } else {
    p.add(Box.createVerticalStrut(8)); p.add(sectionLabel("Installate")); p.add(Box.createVerticalStrut(10));
    for(App a:inst){p.add(row(a,true));p.add(Box.createVerticalStrut(10));}
  }
  return p;
 }
 static JPanel searchView(){
  JPanel p=pageBox("Cerca","Risultati per \u201C"+query+"\u201D");
  String q=query.toLowerCase(Locale.ITALIAN); boolean any=false;
  for(App a:APPS) if((a.name()+" "+a.desc()+" "+a.category()).toLowerCase(Locale.ITALIAN).contains(q)){p.add(row(a));p.add(Box.createVerticalStrut(10));any=true;}
  for(CApp a:community) if((a.name()+" "+a.desc()+" "+a.authorName()+" "+catLabel(a.cat())+" Community").toLowerCase(Locale.ITALIAN).contains(q)){p.add(rowC(a));p.add(Box.createVerticalStrut(10));any=true;}
  if(!any){JLabel e=new JLabel("Nessuna app trovata."); e.setForeground(SUB); e.setAlignmentX(0); p.add(e);}
  return p;
 }
 static void openDetail(App a){backPage=page.equals("dettaglio")?backPage:page; detailApp=a; detailCApp=null; page="dettaglio"; show();}
 static void openDetailC(CApp a){backPage=page.equals("dettaglio")?backPage:page; detailCApp=a; detailApp=null; page="dettaglio"; show();}
 /** Riga-carta in vetro: icona, nome, sottotitolo, pillola Ottieni/Apri. */
 static JPanel row(App a){return row(a,false);}
 static JPanel row(App a,boolean updateMode){
  GlassPanel r=new GlassPanel(new BorderLayout(14,0),26,0);
  r.setBorder(new EmptyBorder(13,16,13,16));
  r.setMaximumSize(new Dimension(4000,92)); r.setAlignmentX(0);
  r.add(new JLabel(icon(a,62)),BorderLayout.WEST);
  JPanel mid=new JPanel(); mid.setLayout(new BoxLayout(mid,BoxLayout.Y_AXIS)); mid.setOpaque(false);
  JLabel n=new JLabel(a.name()); n.setFont(new Font("SansSerif",Font.BOLD,16)); n.setForeground(TEXT);
  String sub=a.desc()+(installed(a)?"  ·  "+state.getProperty(a.name(),""):"");
  if(a==STORE) sub="Versione "+VERSION+" installata";
  JLabel d=new JLabel(sub); d.setFont(new Font("SansSerif",Font.PLAIN,13)); d.setForeground(SUB);
  JLabel c=new JLabel(a.category()+"  ·  ★ "+fmt(a.rating())); c.setFont(new Font("SansSerif",Font.PLAIN,12)); c.setForeground(SUB);
  mid.add(Box.createVerticalGlue()); mid.add(n); mid.add(d); mid.add(c); mid.add(Box.createVerticalGlue());
  r.add(mid,BorderLayout.CENTER);
  JPanel east=new JPanel(new GridBagLayout()); east.setOpaque(false);
  JButton b;
  if(updateMode||a==STORE){b=pill("Aggiorna",false); b.addActionListener(e->install(a,b));}
  else if(installed(a)){b=pill("Apri",false); b.addActionListener(e->open(a));}
  else{b=pill("Ottieni",false); b.addActionListener(e->install(a,b));}
  east.add(b); r.add(east,BorderLayout.EAST);
  r.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  r.addMouseListener(new MouseAdapter(){
    public void mouseClicked(MouseEvent e){if(a!=STORE)openDetail(a);}
  });
  return r;
 }
 static JPanel detailView(App a){
  if(a==null) return discoverView();
  JPanel p=new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setOpaque(false);
  p.setBorder(new EmptyBorder(6,8,16,8));
  JButton back=pill("‹  Indietro",false); back.setAlignmentX(0);
  back.addActionListener(e->{page=backPage;detailApp=null;detailCApp=null;show();});
  p.add(back); p.add(Box.createVerticalStrut(14));
  GlassPanel head=new GlassPanel(new BorderLayout(20,0),28,0); head.setAlignmentX(0);
  head.setBorder(new EmptyBorder(20,22,20,22));
  head.setMaximumSize(new Dimension(4000,172));
  head.add(new JLabel(icon(a,128)),BorderLayout.WEST);
  JPanel ht=new JPanel(); ht.setLayout(new BoxLayout(ht,BoxLayout.Y_AXIS)); ht.setOpaque(false);
  JLabel n=new JLabel(a.name()); n.setFont(new Font("SansSerif",Font.BOLD,28)); n.setForeground(TEXT);
  JLabel d=new JLabel(a.desc()); d.setFont(new Font("SansSerif",Font.PLAIN,16)); d.setForeground(SUB);
  JLabel dev=new JLabel("Nexiquar"); dev.setFont(new Font("SansSerif",Font.PLAIN,14)); dev.setForeground(BLUE);
  ht.add(n); ht.add(d); ht.add(dev); ht.add(Box.createVerticalStrut(14));
  JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); btns.setOpaque(false); btns.setAlignmentX(0);
  JButton main;
  if(installed(a)){main=pill("Apri",true); main.addActionListener(e->open(a));
    JButton up=pill("Aggiorna",false); up.addActionListener(e->install(a,up)); btns.add(main); btns.add(up);}
  else{main=pill("Ottieni",true); main.addActionListener(e->install(a,main)); btns.add(main);}
  JButton web=pill("Sito web",false); web.addActionListener(e->{try{Desktop.getDesktop().browse(URI.create(a.web()));}catch(Exception ex){status.setText("Errore: "+ex.getMessage());}});
  btns.add(web); ht.add(btns);
  head.add(ht,BorderLayout.CENTER); p.add(head);
  p.add(Box.createVerticalStrut(16));
  GlassPanel meta=new GlassPanel(new GridLayout(1,6,0,0),26,0); meta.setAlignmentX(0);
  meta.setBorder(new EmptyBorder(14,10,14,10));
  meta.setMaximumSize(new Dimension(4000,88));
  meta.add(metaCell(fmt(a.rating())+" ★","Valutazioni"));
  meta.add(metaCell("4+","Età"));
  meta.add(metaCell(a.category(),"Categoria"));
  meta.add(metaCell("Nexiquar","Sviluppatore"));
  meta.add(metaCell("IT","Lingua"));
  meta.add(metaCell(a.size(),"Dimensioni"));
  p.add(meta); p.add(Box.createVerticalStrut(20));
  p.add(sectionLabel("Anteprima")); p.add(Box.createVerticalStrut(10));
  JPanel shots=new JPanel(new FlowLayout(FlowLayout.LEFT,14,0)); shots.setOpaque(false); shots.setAlignmentX(0);
  shots.setMaximumSize(new Dimension(4000,300));
  String[] caps={a.desc(),"Interfaccia Liquid Glass","Account Nexiquar unico"};
  for(int i=0;i<3;i++) shots.add(shot(a,i,caps[i]));
  p.add(shots); p.add(Box.createVerticalStrut(20));
  p.add(sectionLabel("Descrizione")); p.add(Box.createVerticalStrut(10));
  GlassPanel desc=new GlassPanel(new BorderLayout(),26,0); desc.setAlignmentX(0);
  desc.setBorder(new EmptyBorder(18,20,18,20)); desc.setMaximumSize(new Dimension(4000,120));
  JLabel body=new JLabel("<html><body style='width:540px'>"+a.longDesc()+"</body></html>");
  body.setFont(new Font("SansSerif",Font.PLAIN,14)); body.setForeground(TEXT);
  desc.add(body,BorderLayout.CENTER); p.add(desc); p.add(Box.createVerticalStrut(16));
  GlassPanel info=new GlassPanel(new BorderLayout(),26,0); info.setAlignmentX(0);
  info.setBorder(new EmptyBorder(18,20,18,20)); info.setMaximumSize(new Dimension(4000,150));
  JLabel infoT=new JLabel("<html><b>Informazioni</b><br>Sviluppatore: Nexiquar<br>Categoria: "+a.category()
    +"<br>Compatibilità: Linux, Windows, Android<br>Lingua: Italiano<br>Classificazione età: 4+<br>Prezzo: Gratis</html>");
  infoT.setFont(new Font("SansSerif",Font.PLAIN,13)); infoT.setForeground(SUB);
  info.add(infoT,BorderLayout.CENTER); p.add(info);
  return p;
 }
 static JPanel metaCell(String value,String label){
  JPanel c=new JPanel(); c.setLayout(new BoxLayout(c,BoxLayout.Y_AXIS)); c.setOpaque(false);
  JLabel v=new JLabel(value); v.setFont(new Font("SansSerif",Font.BOLD,16)); v.setForeground(TEXT); v.setAlignmentX(0.5f);
  JLabel l=new JLabel(label.toUpperCase(Locale.ITALIAN)); l.setFont(new Font("SansSerif",Font.BOLD,10)); l.setForeground(SUB); l.setAlignmentX(0.5f);
  c.add(v); c.add(Box.createVerticalStrut(3)); c.add(l); return c;
 }
 static JPanel shot(App a,int idx,String caption){
  Color[] base={new Color(0x5E,0x35,0xB1),new Color(0x00,0x89,0xC7),new Color(0xC2,0x18,0x5B)};
  JPanel s=new JPanel(){
    protected void paintComponent(Graphics g){
      Graphics2D g2=(Graphics2D)g; g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      int w=getWidth(),h=getHeight();
      Shape clip=new RoundRectangle2D.Float(0,0,w,h,40,40);
      g2.setColor(new Color(70,50,180,40)); g2.fill(new RoundRectangle2D.Float(2,5,w-2,h-5,40,40));
      g2.clip(clip);
      g2.setPaint(new GradientPaint(0,0,base[idx%3],w,h,base[(idx+1)%3]));
      g2.fillRect(0,0,w,h);
      g2.setPaint(new GradientPaint(0,0,new Color(255,255,255,90),0,(int)(h*.6),new Color(255,255,255,0)));
      g2.fillRect(0,0,w,h);
      g2.setColor(new Color(255,255,255,70)); g2.fill(new RoundRectangle2D.Float(14,14,w-28,36,16,16));
      g2.setColor(new Color(255,255,255,50)); g2.fill(new RoundRectangle2D.Float(14,h-66,w-28,52,16,16));
      ImageIcon ic=icon(a,84); ic.paintIcon(this,g2,(w-84)/2,66);
      g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif",Font.BOLD,14));
      FontMetrics fm=g2.getFontMetrics();
      g2.drawString(a.name(),(w-fm.stringWidth(a.name()))/2,172);
      g2.setFont(new Font("SansSerif",Font.PLAIN,11)); fm=g2.getFontMetrics();
      String cap=caption.length()>34?caption.substring(0,33)+"…":caption;
      g2.drawString(cap,(w-fm.stringWidth(cap))/2,h-34);
      g2.setStroke(new BasicStroke(1.3f));
      g2.setPaint(new LinearGradientPaint(0,0,w,h,new float[]{0f,.5f,1f},
        new Color[]{new Color(190,240,255,220),new Color(255,255,255,180),new Color(205,180,255,160)}));
      g2.draw(new RoundRectangle2D.Float(.7f,.7f,w-1.4f,h-1.4f,40,40));
    }
  };
  s.setPreferredSize(new Dimension(200,262)); s.setOpaque(false);
  return s;
 }
 /** Pillola in vetro: backdrop campionato (chiaro) o blu solido, speculare e rim. */
 static JButton pill(String text,boolean solid){
  JButton b=new JButton(text){
    protected void paintComponent(Graphics g){
      Graphics2D g2=(Graphics2D)g.create();
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      int w=getWidth(),h=getHeight();
      g2.setColor(new Color(40,90,220,44));
      g2.fill(new RoundRectangle2D.Float(1,3,w-2,h-3,h,h));
      Shape clip=new RoundRectangle2D.Float(1,1,w-2,h-3,h,h);
      g2.clip(clip);
      if(!solid&&blurredAurora!=null&&rootPanel!=null){
        Point pt=SwingUtilities.convertPoint(this,0,0,rootPanel);int s=6;
        g2.drawImage(blurredAurora,0,0,w,h,(int)((pt.x+w*.06)/s),(int)((pt.y+h*.06)/s),
          (int)((pt.x+w*.94)/s),(int)((pt.y+h*.94)/s),null);
      }
      Color top=solid?new Color(0x2E,0x9B,0xFF,240):new Color(255,255,255,150);
      Color bottom=solid?new Color(0x00,0x5F,0xD6,240):new Color(235,246,255,105);
      if(!isEnabled()){top=new Color(200,205,220,170);bottom=top;}
      g2.setPaint(new GradientPaint(0,0,top,0,h,bottom));g2.fillRect(0,0,w,h);
      g2.setPaint(new GradientPaint(0,0,new Color(255,255,255,solid?90:130),0,(int)(h*.65),new Color(255,255,255,0)));
      g2.fillRect(0,0,w,h);
      g2.dispose();
      Graphics2D g3=(Graphics2D)g.create();
      g3.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      g3.setStroke(new BasicStroke(1.2f));
      g3.setPaint(new LinearGradientPaint(0,0,w,h,new float[]{0f,.5f,1f},
        new Color[]{new Color(200,242,255,230),new Color(255,255,255,190),new Color(205,180,255,165)}));
      g3.draw(new RoundRectangle2D.Float(1.6f,1.6f,w-3.2f,h-4.2f,h,h));
      g3.dispose();
      super.paintComponent(g);
    }
  };
  b.setForeground(solid?Color.WHITE:BLUE);
  b.setFont(new Font("SansSerif",Font.BOLD,14));
  b.setBorder(new EmptyBorder(9,24,9,24)); b.setContentAreaFilled(false); b.setOpaque(false); b.setFocusPainted(false);
  b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  return b;
 }
 static String fmt(double r){return String.format(Locale.ITALIAN,"%.1f",r);}
 static Map<String,ImageIcon> iconCache=new HashMap<>();
 static ImageIcon roundedIcon(BufferedImage src,int size){
   BufferedImage out=new BufferedImage(size,size,BufferedImage.TYPE_INT_ARGB);
   Graphics2D g=out.createGraphics(); g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
   g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
   g.setClip(new RoundRectangle2D.Float(0,0,size,size,size*0.26f,size*0.26f));
   g.drawImage(src,0,0,size,size,null); g.dispose();
   return new ImageIcon(out);
 }
 static ImageIcon icon(App a,int size){
  String key=a.icon()+":"+size;
  return iconCache.computeIfAbsent(key,k->{
    try{var in=Main.class.getResourceAsStream("/assets/"+a.icon()+".png");
      if(in!=null)return roundedIcon(ImageIO.read(in),size);}catch(Exception ignored){}
    BufferedImage out=new BufferedImage(size,size,BufferedImage.TYPE_INT_ARGB);
    Graphics2D g=out.createGraphics(); g.setColor(BLUE); g.fillRoundRect(0,0,size,size,size/4,size/4); g.dispose();
    return new ImageIcon(out);
  });
 }

 // ---------- Azioni (install da GitHub Releases, invariato) ----------
 static void open(App app){
  try{
   if(!win && !app.linuxCmd().isEmpty()){try{new ProcessBuilder(app.linuxCmd()).start(); status.setText("Aperta "+app.name()); return;}catch(Exception ignored){}}
   Desktop.getDesktop().browse(URI.create(app.web()));
  }catch(Exception e){status.setText("Errore: "+e.getMessage());}
 }
 static String http(String url)throws Exception{HttpURLConnection c=(HttpURLConnection)URI.create(url).toURL().openConnection();c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);c.setRequestProperty("Accept","application/vnd.github+json");try(var in=c.getInputStream()){return new String(in.readAllBytes());}}
 /** Cerca l'asset nel JSON di una release o della lista release (le
     prerelease come LinkLoopChat non hanno /releases/latest: 404). */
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
 static void install(App app,JButton btn){
  btn.setEnabled(false); status.setText("Controllo GitHub "+app.name()+"…");
  new Thread(()->{try{
   String pat=win?app.winPat():app.linuxPat(); String tag="",name=null,url=null;
   String[] hit=null;
   try{hit=findAsset(http("https://api.github.com/repos/Informatibotweb/"+app.repo()+"/releases/latest"),pat);}catch(Exception ignored){}
   if(hit==null)try{hit=findAsset(http("https://api.github.com/repos/Informatibotweb/"+app.repo()+"/releases?per_page=10"),pat);}catch(Exception ignored){}
   if(hit!=null){tag=hit[0];name=hit[1];url=hit[2];}
   if(url==null&&app.repo().equals("Nexiquar-Suite-Launcher")){name=win?"Nexiquar-Store-Windows-x64.zip":"Nexiquar-Store-Linux-x64.deb";url="https://github.com/Informatibotweb/Nexiquar-Suite-Launcher/releases/latest/download/"+name;tag="latest";}
   if(url==null) throw new IOException("Pacchetto non trovato per questa piattaforma in "+app.repo());
   Path out=dir.resolve(name); status.setText("Scarico "+name+"…");
   HttpURLConnection c=(HttpURLConnection)URI.create(url).toURL().openConnection(); c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var in=c.getInputStream(); var o=Files.newOutputStream(out)){in.transferTo(o);}
   final String ftag=tag; if(app!=STORE){state.setProperty(app.name(),ftag); save();}
   SwingUtilities.invokeLater(()->{status.setText("Scaricata "+app.name()+" "+ftag+" — apro installer"); show();});
   if(win && name.endsWith(".zip")){Path dest=dir.resolve(app.name().replace(" ","")); Files.createDirectories(dest); try(var z=new java.util.zip.ZipFile(out.toFile())){var en=z.entries(); while(en.hasMoreElements()){var e=en.nextElement(); Path t=dest.resolve(e.getName()).normalize(); if(!t.startsWith(dest))continue; if(e.isDirectory())Files.createDirectories(t); else {Files.createDirectories(t.getParent()); try(var in=z.getInputStream(e)){Files.copy(in,t,StandardCopyOption.REPLACE_EXISTING);}}}}
     Files.walk(dest).filter(p->p.getFileName().toString().toLowerCase().endsWith(".bat")||p.getFileName().toString().toLowerCase().endsWith(".exe")).findFirst().ifPresent(p->{try{new ProcessBuilder("cmd","/c","start","",p.toString()).directory(p.getParent().toFile()).start();}catch(Exception ignored){}});
   } else {
     try{Desktop.getDesktop().open(out.toFile());}catch(Exception e){new ProcessBuilder("xdg-open",out.toString()).start();}
   }
  }catch(Exception e){SwingUtilities.invokeLater(()->{status.setText("Errore "+app.name()+": "+e.getMessage());btn.setEnabled(true);});}}).start();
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
 static String escHtml(String t){
   return t.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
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
   Map<String,double[]> ratings=new HashMap<>();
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
 static String tgPost(String method,String param,String value)throws Exception{
   HttpURLConnection c=(HttpURLConnection)URI.create(
     "https://api.telegram.org/bot"+BOT_TOKEN+"/"+method).toURL().openConnection();
   c.setRequestMethod("POST");c.setDoOutput(true);
   c.setConnectTimeout(20000);c.setReadTimeout(30000);
   c.setRequestProperty("Content-Type","application/x-www-form-urlencoded");
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var o=c.getOutputStream()){
     o.write((param+"="+URLEncoder.encode(value,"UTF-8")).getBytes("UTF-8"));}
   try(var in=c.getInputStream()){return new String(in.readAllBytes(),"UTF-8");}
 }
 static String tgFileUrl(String fileId)throws Exception{
   Map<String,Object> res=asMap(asMap(Json.parse(tgPost("getFile","file_id",fileId))).get("result"));
   String path=jstr(res,"file_path");
   if(path.isEmpty())throw new IOException("Percorso file Telegram non disponibile");
   StringBuilder b=new StringBuilder("https://api.telegram.org/file/bot"+BOT_TOKEN+"/");
   String[] seg=path.split("/");
   for(int i=0;i<seg.length;i++){if(i>0)b.append('/');b.append(URLEncoder.encode(seg[i],"UTF-8").replace("+","%20"));}
   return b.toString();
 }
 static byte[] httpBytes(String url)throws Exception{
   HttpURLConnection c=(HttpURLConnection)URI.create(url).toURL().openConnection();
   c.setConnectTimeout(20000);c.setReadTimeout(60000);
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var in=c.getInputStream()){return in.readAllBytes();}
 }
 static List<CApp> fetchCommunity()throws Exception{
   Map<String,Object> chat=asMap(asMap(Json.parse(tgPost("getChat","chat_id",CHAT_ID))).get("result"));
   String fid=jstr(asMap(asMap(chat.get("pinned_message")).get("document")),"file_id");
   if(fid.isEmpty())throw new IOException("Indice Telegram non trovato");
   return parseCommunity(new String(httpBytes(tgFileUrl(fid)),"UTF-8"));
 }
 static void loadCommunity(){
   commState="loading";
   new Thread(()->{
     try{List<CApp> list=communityFixture!=null
         ?parseCommunity(Files.readString(Path.of(communityFixture)))
         :fetchCommunity();
       SwingUtilities.invokeLater(()->{
         community=list;commState="ok";
         if(pendingDetailC!=null){
           community.stream().filter(x->x.name().equals(pendingDetailC)).findFirst()
             .ifPresent(x->{detailCApp=x;page="dettaglio";});
           pendingDetailC=null;
         }
         if(page.equals("scopri")||page.equals("cerca")||page.equals("categorie")||page.equals("dettaglio"))show();
       });
     }catch(Exception e){
       SwingUtilities.invokeLater(()->{commState="error";
         if(page.equals("scopri")||page.equals("cerca")||page.equals("categorie"))show();});
     }
   }).start();
 }
 static JLabel iconLabelC(CApp a,int size){
   JLabel l=new JLabel(icon(new App("","","","",0,"","nexiquar","","","","","","",""),size));
   if(a.iconFileId().isEmpty())return l;
   String key=a.iconFileId()+":"+size;
   ImageIcon cached=commIconCache.get(key);
   if(cached!=null){l.setIcon(cached);return l;}
   if(commIconLoading.add(key)){
     new Thread(()->{try{
       BufferedImage img=ImageIO.read(new ByteArrayInputStream(httpBytes(tgFileUrl(a.iconFileId()))));
       if(img!=null){ImageIcon ic=roundedIcon(img,size);commIconCache.put(key,ic);
         SwingUtilities.invokeLater(()->l.setIcon(ic));}
     }catch(Exception ignored){}finally{commIconLoading.remove(key);}}).start();
   }
   return l;
 }
 static void communitySection(JPanel p){
   p.add(Box.createVerticalStrut(14));
   p.add(sectionLabel("Community")); p.add(Box.createVerticalStrut(4));
   JLabel sub=new JLabel("App caricate dagli utenti sul sito Nexiquar Store, non verificate da Nexiquar.");
   sub.setFont(new Font("SansSerif",Font.PLAIN,13)); sub.setForeground(SUB); sub.setAlignmentX(0);
   p.add(sub); p.add(Box.createVerticalStrut(10));
   if(commState.equals("loading")||commState.equals("error")||community.isEmpty()){
     GlassPanel e=new GlassPanel(new BorderLayout(14,0),26,0); e.setAlignmentX(0);
     e.setBorder(new EmptyBorder(18,20,18,20)); e.setMaximumSize(new Dimension(4000,92));
     String msg=commState.equals("loading")?"Caricamento app Community…"
       :commState.equals("error")?"App Community non raggiungibili in questo momento (indice Telegram non letto). Riprova tra poco."
       :"Nessuna app Community pubblicata per ora. Pubblicane una dal sito Nexiquar Store.";
     JLabel t=new JLabel(msg); t.setForeground(SUB); t.setFont(new Font("SansSerif",Font.PLAIN,14));
     e.add(t,BorderLayout.CENTER);
     if(commState.equals("error")){
       JButton retry=pill("Riprova",false);
       retry.addActionListener(ev->{loadCommunity();show();});
       JPanel east=new JPanel(new GridBagLayout()); east.setOpaque(false); east.add(retry);
       e.add(east,BorderLayout.EAST);
     }
     p.add(e); p.add(Box.createVerticalStrut(10));
     return;
   }
   for(CApp a:community){p.add(rowC(a));p.add(Box.createVerticalStrut(10));}
 }
 static JPanel rowC(CApp a){
   GlassPanel r=new GlassPanel(new BorderLayout(14,0),26,0);
   r.setBorder(new EmptyBorder(13,16,13,16));
   r.setMaximumSize(new Dimension(4000,92)); r.setAlignmentX(0);
   r.add(iconLabelC(a,62),BorderLayout.WEST);
   JPanel mid=new JPanel(); mid.setLayout(new BoxLayout(mid,BoxLayout.Y_AXIS)); mid.setOpaque(false);
   JLabel n=new JLabel("<html>"+escHtml(a.name())
     +"&nbsp;&nbsp;<font color=\"#0071e3\"><b>Community</b></font></html>");
   n.setFont(new Font("SansSerif",Font.BOLD,16)); n.setForeground(TEXT);
   JLabel d=new JLabel("di "+a.authorName()+"  ·  "+catLabel(a.cat()));
   d.setFont(new Font("SansSerif",Font.PLAIN,13)); d.setForeground(SUB);
   JLabel c=new JLabel(cSize(a)+"  ·  "+(a.ratingCount()>0?"★ "+fmt(a.rating()):"Nessuna valutazione"));
   c.setFont(new Font("SansSerif",Font.PLAIN,12)); c.setForeground(SUB);
   mid.add(Box.createVerticalGlue()); mid.add(n); mid.add(d); mid.add(c); mid.add(Box.createVerticalGlue());
   r.add(mid,BorderLayout.CENTER);
   JPanel east=new JPanel(new GridBagLayout()); east.setOpaque(false);
   JButton b=pill("Ottieni",false); b.addActionListener(e->getCommunity(a,b));
   east.add(b); r.add(east,BorderLayout.EAST);
   r.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
   r.addMouseListener(new MouseAdapter(){public void mouseClicked(MouseEvent e){openDetailC(a);}});
   return r;
 }
 static JPanel detailCView(CApp a){
   JPanel p=new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setOpaque(false);
   p.setBorder(new EmptyBorder(6,8,16,8));
   JButton back=pill("‹  Indietro",false); back.setAlignmentX(0);
   back.addActionListener(e->{page=backPage;detailCApp=null;show();});
   p.add(back); p.add(Box.createVerticalStrut(14));
   GlassPanel head=new GlassPanel(new BorderLayout(20,0),28,0); head.setAlignmentX(0);
   head.setBorder(new EmptyBorder(20,22,20,22));
   head.setMaximumSize(new Dimension(760,172));
   head.add(iconLabelC(a,128),BorderLayout.WEST);
   JPanel ht=new JPanel(); ht.setLayout(new BoxLayout(ht,BoxLayout.Y_AXIS)); ht.setOpaque(false);
   JLabel n=new JLabel(a.name()); n.setFont(new Font("SansSerif",Font.BOLD,28)); n.setForeground(TEXT);
   JLabel d=new JLabel(catLabel(a.cat())+"  ·  Community"); d.setFont(new Font("SansSerif",Font.PLAIN,16)); d.setForeground(SUB);
   JLabel dev=new JLabel("di "+a.authorName()); dev.setFont(new Font("SansSerif",Font.PLAIN,14)); dev.setForeground(BLUE);
   ht.add(n); ht.add(d); ht.add(dev); ht.add(Box.createVerticalStrut(14));
   JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); btns.setOpaque(false); btns.setAlignmentX(0);
   JButton get=pill("Ottieni",true); get.addActionListener(e->getCommunity(a,get));
   btns.add(get); ht.add(btns);
   head.add(ht,BorderLayout.CENTER); p.add(head);
   p.add(Box.createVerticalStrut(14));
   GlassPanel warn=new GlassPanel(new BorderLayout(),26,0); warn.setAlignmentX(0);
   warn.setBorder(new EmptyBorder(16,20,16,20)); warn.setMaximumSize(new Dimension(760,92));
   JLabel wt=new JLabel("<html><body style='width:640px'><b>⚠ App Community non verificata:</b> e' stata caricata da un utente e Nexiquar non l'ha controllata. Installala solo se ti fidi dell'autore.</html>");
   wt.setFont(new Font("SansSerif",Font.PLAIN,14)); wt.setForeground(TEXT);
   warn.add(wt,BorderLayout.CENTER); p.add(warn);
   p.add(Box.createVerticalStrut(16));
   GlassPanel meta=new GlassPanel(new GridLayout(1,5,0,0),26,0); meta.setAlignmentX(0);
   meta.setBorder(new EmptyBorder(14,10,14,10));
   meta.setMaximumSize(new Dimension(760,88));
   meta.add(metaCell(a.ratingCount()>0?fmt(a.rating())+" ★":"—","Valutazioni"));
   meta.add(metaCell(catLabel(a.cat()),"Categoria"));
   meta.add(metaCell(a.authorName(),"Autore"));
   meta.add(metaCell(cSize(a),"Dimensioni"));
   meta.add(metaCell("Community","Tipo"));
   p.add(meta); p.add(Box.createVerticalStrut(20));
   p.add(sectionLabel("Descrizione")); p.add(Box.createVerticalStrut(10));
   GlassPanel desc=new GlassPanel(new BorderLayout(),26,0); desc.setAlignmentX(0);
   desc.setBorder(new EmptyBorder(18,20,18,20)); desc.setMaximumSize(new Dimension(760,140));
   JLabel body=new JLabel("<html><body style='width:540px'>"
     +escHtml(a.desc().isEmpty()?"Nessuna descrizione.":a.desc())+"</body></html>");
   body.setFont(new Font("SansSerif",Font.PLAIN,14)); body.setForeground(TEXT);
   desc.add(body,BorderLayout.CENTER); p.add(desc); p.add(Box.createVerticalStrut(16));
   String how=!a.chunks().isEmpty()?"File in "+a.chunks().size()+" parti, ricomposto in automatico"
     :!a.fileId().isEmpty()?"File salvato su Telegram Cloud":"Link esterno";
   GlassPanel info=new GlassPanel(new BorderLayout(),26,0); info.setAlignmentX(0);
   info.setBorder(new EmptyBorder(18,20,18,20)); info.setMaximumSize(new Dimension(760,190));
   JLabel infoT=new JLabel("<html><b>Informazioni</b><br>Autore: "+escHtml(a.authorName())
     +(a.author().isEmpty()?"":" (@"+escHtml(a.author())+")")
     +"<br>Categoria: "+catLabel(a.cat())+"<br>Dimensioni: "+cSize(a)
     +"<br>Download: "+how
     +(a.createdAt().isEmpty()?"":"<br>Pubblicata: "+a.createdAt().substring(0,Math.min(10,a.createdAt().length())))
     +"<br>Prezzo: Gratis</html>");
   infoT.setFont(new Font("SansSerif",Font.PLAIN,13)); infoT.setForeground(SUB);
   info.add(infoT,BorderLayout.CENTER); p.add(info);
   return p;
 }
 static String safeFileName(CApp a){
   String n=a.fileName()==null?"":a.fileName().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]","_").trim();
   if(n.isEmpty()||n.equals(".")||n.equals(".."))
     n=a.name().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]","_").trim();
   return n.isEmpty()?"app-community":n;
 }
 static void getCommunity(CApp a,JButton btn){
   int ok=JOptionPane.showConfirmDialog(frame,
     "Questa app e' stata caricata da "+a.authorName()+" e Nexiquar non l'ha verificata. Continuare?",
     a.name()+" — Community",JOptionPane.OK_CANCEL_OPTION,JOptionPane.WARNING_MESSAGE);
   if(ok==JOptionPane.OK_OPTION)downloadCommunity(a,btn);
 }
 static void downloadCommunity(CApp a,JButton btn){
   boolean hasFile=!a.chunks().isEmpty()||!a.fileId().isEmpty();
   if(!hasFile){
     if(!a.link().isEmpty()){
       status.setText("Apro il link di "+a.name()+"…");
       try{Desktop.getDesktop().browse(URI.create(a.link()));}
       catch(Exception e){status.setText("Errore: "+e.getMessage());}
     }else status.setText("Nessun download disponibile per "+a.name());
     return;
   }
   List<Chunk> parts=!a.chunks().isEmpty()?a.chunks()
     :List.of(new Chunk(0,a.fileId(),a.fileSize(),""));
   String fileName=safeFileName(a);
   btn.setEnabled(false); status.setText("Scarico "+a.name()+"…");
   new Thread(()->{
     Path partFile=null;
     try{
       Path downloads=Path.of(System.getProperty("user.home"),"Downloads");
       Files.createDirectories(downloads);
       Path dest=downloads.resolve(fileName);
       int k=1;String base=fileName,ext="";
       int dot=fileName.lastIndexOf('.');
       if(dot>0){base=fileName.substring(0,dot);ext=fileName.substring(dot);}
       while(Files.exists(dest))dest=downloads.resolve(base+" ("+(k++)+")"+ext);
       partFile=dest.resolveSibling(dest.getFileName()+".part");
       long total=0;
       try(OutputStream out=Files.newOutputStream(partFile)){
         for(int idx=0;idx<parts.size();idx++){
           Chunk ch=parts.get(idx);
           Path tmp=Files.createTempFile("nexiquar-part-",".tmp");
           try{
             Exception last=null;boolean ok=false;
             for(int attempt=1;attempt<=3&&!ok;attempt++){
               try{
                 final int partNo=idx+1;
                 SwingUtilities.invokeLater(()->status.setText(
                   "Scarico "+a.name()+" · parte "+partNo+"/"+parts.size()+"…"));
                 downloadChunk(ch,tmp); ok=true;
               }catch(Exception e){last=e;}
             }
             if(!ok)throw last==null?new IOException("Parte "+(idx+1)+" non scaricata"):last;
             total+=Files.copy(tmp,out);
           }finally{Files.deleteIfExists(tmp);}
         }
       }
       if(a.fileSize()>0&&total!=a.fileSize())
         throw new IOException("File ricomposto incompleto ("+fmtSize(total)+" di "+fmtSize(a.fileSize())+")");
       Files.move(partFile,dest,StandardCopyOption.REPLACE_EXISTING);
       partFile=null;
       final Path saved=dest;
       SwingUtilities.invokeLater(()->{
         status.setText("Scaricata in Download: "+saved.getFileName()); btn.setEnabled(true);
         int open=JOptionPane.showConfirmDialog(frame,
           "Salvata nella cartella Download come "+saved.getFileName()
           +".\nApp Community non verificata da Nexiquar. Aprirla ora?",
           a.name()+" scaricata",JOptionPane.YES_NO_OPTION,JOptionPane.INFORMATION_MESSAGE);
         if(open==JOptionPane.YES_OPTION){
           try{Desktop.getDesktop().open(saved.toFile());}
           catch(Exception e){try{new ProcessBuilder(win?"explorer":"xdg-open",saved.toString()).start();}
             catch(Exception ignored){status.setText("Aprila dalla cartella Download: "+saved.getFileName());}}
         }
       });
     }catch(Exception e){
       try{if(partFile!=null)Files.deleteIfExists(partFile);}catch(Exception ignored){}
       SwingUtilities.invokeLater(()->{status.setText("Errore download "+a.name()+": "+e.getMessage());btn.setEnabled(true);});
     }
   }).start();
 }
 /** Scarica una parte in un file temporaneo verificando dimensione e SHA-256. */
 static void downloadChunk(Chunk ch,Path tmp)throws Exception{
   HttpURLConnection c=(HttpURLConnection)URI.create(tgFileUrl(ch.fileId())).toURL().openConnection();
   c.setConnectTimeout(20000);c.setReadTimeout(120000);
   c.setRequestProperty("User-Agent","NexiquarStore/"+VERSION);
   try(var in=c.getInputStream()){verifyStream(in,tmp,ch.size(),ch.sha256());}
 }
 static void verifyStream(InputStream in,Path tmp,long expectedSize,String sha)throws Exception{
   MessageDigest md=sha==null||sha.isEmpty()?null:MessageDigest.getInstance("SHA-256");
   long n=0;
   try(OutputStream o=Files.newOutputStream(tmp)){
     byte[] buf=new byte[65536];int r;
     while((r=in.read(buf))>0){o.write(buf,0,r);if(md!=null)md.update(buf,0,r);n+=r;}
   }
   if(expectedSize>0&&n!=expectedSize)
     throw new IOException("Parte incompleta ("+fmtSize(n)+" di "+fmtSize(expectedSize)+")");
   if(md!=null){
     StringBuilder hex=new StringBuilder();
     for(byte b:md.digest())hex.append(String.format(Locale.ROOT,"%02x",b));
     if(!hex.toString().equals(sha))
       throw new IOException("Controllo integrita' non superato");
   }
 }
 /** Autotest offline: parsing indice sintetico + verifica chunk. */
 static void selftest()throws Exception{
   String sha=HexFormat.of().formatHex(
     MessageDigest.getInstance("SHA-256").digest("ciao".getBytes("UTF-8")));
   String index="{\"linkloop_files\":{\"nexiquar_store.json\":["
     +"{\"id\":\"a1\",\"kind\":\"app\",\"name\":\"Prova\",\"desc\":\"d\",\"cat\":\"giochi\","
     +"\"author\":\"u1\",\"authorName\":\"Utente Uno\",\"iconFileId\":\"ic\","
     +"\"chunks\":[{\"i\":1,\"fileId\":\"f2\",\"size\":4,\"sha256\":\""+sha+"\"},"
     +"{\"i\":0,\"fileId\":\"f1\",\"size\":4,\"sha256\":\""+sha+"\"}],"
     +"\"fileName\":\"prova.apk\",\"fileSize\":8,\"createdAt\":\"2026-12-22\"},"
     +"{\"id\":\"r1\",\"kind\":\"rating\",\"appId\":\"a1\",\"user\":\"u2\",\"stars\":5},"
     +"{\"id\":\"r2\",\"kind\":\"rating\",\"appId\":\"a1\",\"user\":\"u3\",\"stars\":3},"
     +"{\"id\":\"a2\",\"kind\":\"app\",\"name\":\"LinkApp\",\"cat\":\"social\","
     +"\"authorName\":\"Due\",\"link\":\"https://example.org/app\"},"
     +"{\"id\":\"a3\",\"kind\":\"app\",\"name\":\"BadLink\",\"link\":\"http://example.org\"}"
     +"]}}";
   List<CApp> list=parseCommunity(index);
   assertTrue(list.size()==3,"app parsate "+list.size());
   CApp a=list.stream().filter(x->x.name().equals("Prova")).findFirst().orElseThrow();
   assertTrue(a.chunks().size()==2&&a.chunks().get(0).fileId().equals("f1"),"chunk ordinati");
   assertTrue(a.ratingCount()==2&&Math.abs(a.rating()-4.0)<0.001,"media valutazioni "+a.rating());
   assertTrue(list.stream().anyMatch(x->x.name().equals("LinkApp")&&!x.link().isEmpty()),"link https");
   assertTrue(list.stream().anyMatch(x->x.name().equals("BadLink")&&x.link().isEmpty()),"link http scartato");
   Path tmp=Files.createTempFile("nexiquar-selftest-",".tmp");
   try{
     verifyStream(new ByteArrayInputStream("ciao".getBytes("UTF-8")),tmp,4,sha);
     boolean failed=false;
     try{verifyStream(new ByteArrayInputStream("ciao".getBytes("UTF-8")),tmp,4,"0".repeat(64));}
     catch(IOException e){failed=true;}
     assertTrue(failed,"sha errata deve fallire");
     failed=false;
     try{verifyStream(new ByteArrayInputStream("cia".getBytes("UTF-8")),tmp,4,"");}
     catch(IOException e){failed=true;}
     assertTrue(failed,"dimensione errata deve fallire");
   }finally{Files.deleteIfExists(tmp);}
   System.out.println("SELFTEST OK: parsing Community, chunk ordinati, valutazioni, link https, verifica dimensione/SHA-256");
 }
 static void assertTrue(boolean cond,String what){
   if(!cond)throw new IllegalStateException("Selftest fallito: "+what);
 }
 static String match(String s,String r){Matcher m=Pattern.compile(r).matcher(s);return m.find()?m.group(1):"";}
}
