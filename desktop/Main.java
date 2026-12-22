package app.nexiquar.suite;
import javax.swing.*; import javax.swing.border.*; import javax.swing.event.*;
import java.awt.*; import java.awt.event.*; import java.awt.geom.*; import java.awt.image.*;
import java.io.*; import java.net.*; import java.nio.file.*; import java.util.*; import java.util.List; import java.util.regex.*;
import javax.imageio.ImageIO;

/** Nexiquar Store — store stile App Store per le app Nexiquar (ex Suite Launcher). */
public class Main {
 static final String VERSION="1.2.0";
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
  new App("LinkLoopChat","Chat Nexiquar","Messaggistica Nexiquar: chat con gli amici con lo stesso account Nexiquar di tutta la suite, messaggi e immagini su Telegram Cloud.","Social",4.5,"11 MB","linkloop","Nexiquar-Web-Apps","app.nexiquar.linkloop","nexiquar-linkloop","https://linkloopchat.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","LinkLoopChat-.*Android\\.apk"),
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
 static final Color TEXT=new Color(0x1D,0x1D,0x1F), SUB=new Color(0x6E,0x6E,0x73),
   BLUE=new Color(0x00,0x71,0xE3), PILL=new Color(0xF0,0xF0,0xF5),
   SIDEBAR=new Color(0xF5,0xF5,0xF7), LINE=new Color(0xE3,0xE3,0xE8), HOVER=new Color(0xF5,0xF5,0xF7);
 static JLabel status=new JLabel("Pronto");
 static JPanel content; static JFrame frame;
 static String page="scopri", selCategory=CATEGORIES.get(0), query="";
 static App detailApp=null; static String backPage="scopri";
 static Map<String,JButton> navBtns=new HashMap<>();

 public static void main(String[] a)throws Exception{
   Files.createDirectories(dir); if(Files.exists(stateFile)) try(var in=Files.newInputStream(stateFile)){state.load(in);}
   SwingUtilities.invokeLater(()->{
     ui();
     // Solo per verifiche/screenshot: --page=scopri|categorie|aggiornamenti|dettaglio:Nome --screenshot=path.png
     for(String s:a){
       if(s.startsWith("--page=")){String p=s.substring(7);
         if(p.startsWith("dettaglio:")){String n=p.substring(10); APPS.stream().filter(x->x.name().equals(n)).findFirst().ifPresent(x->{detailApp=x;page="dettaglio";});}
         else page=p;
         show();}
     }
     for(String s:a) if(s.startsWith("--screenshot=")){
       String path=s.substring(13);
       new javax.swing.Timer(900,e->{
         try{BufferedImage img=new BufferedImage(frame.getWidth(),frame.getHeight(),BufferedImage.TYPE_INT_RGB);
           Graphics2D g=img.createGraphics(); frame.paintAll(g); g.dispose();
           ImageIO.write(img,"png",new File(path));}catch(Exception ex){ex.printStackTrace();}
         System.exit(0);
       }){{setRepeats(false);}}.start();
     }
   });
 }
 static void save(){try(var o=Files.newOutputStream(stateFile)){state.store(o,"Nexiquar Store");}catch(Exception e){}}
 static boolean installed(App a){return state.containsKey(a.name());}

 // ---------- UI ----------
 static void ui(){
  frame=new JFrame("Nexiquar Store"); frame.setDefaultCloseOperation(3);
  frame.setSize(1080,720); frame.setMinimumSize(new Dimension(860,560)); frame.setLocationRelativeTo(null);
  try{var in=Main.class.getResourceAsStream("/assets/launcher.png"); if(in!=null) frame.setIconImage(ImageIO.read(in));}catch(Exception ignored){}
  JPanel root=new JPanel(new BorderLayout()); root.setBackground(Color.WHITE);
  root.add(sidebar(),BorderLayout.WEST);
  JPanel right=new JPanel(new BorderLayout()); right.setBackground(Color.WHITE);
  content=new JPanel(new BorderLayout()); content.setBackground(Color.WHITE);
  right.add(content,BorderLayout.CENTER);
  JPanel bottom=new JPanel(new BorderLayout()); bottom.setBackground(SIDEBAR);
  bottom.setBorder(new EmptyBorder(6,16,6,16));
  status.setForeground(SUB); status.setFont(new Font("SansSerif",Font.PLAIN,12));
  bottom.add(status,BorderLayout.CENTER);
  JLabel ver=new JLabel("Nexiquar Store "+VERSION); ver.setForeground(SUB); ver.setFont(new Font("SansSerif",Font.PLAIN,12));
  bottom.add(ver,BorderLayout.EAST);
  right.add(bottom,BorderLayout.SOUTH);
  root.add(right,BorderLayout.CENTER);
  frame.setContentPane(root); show(); frame.setVisible(true);
 }
 static JPanel sidebar(){
  JPanel sb=new JPanel(); sb.setLayout(new BoxLayout(sb,BoxLayout.Y_AXIS));
  sb.setBackground(SIDEBAR); sb.setPreferredSize(new Dimension(230,0));
  sb.setBorder(new CompoundBorder(new MatteBorder(0,0,0,1,LINE),new EmptyBorder(18,16,16,16)));
  JLabel logo=new JLabel("Nexiquar Store"); logo.setFont(new Font("SansSerif",Font.BOLD,20)); logo.setForeground(TEXT);
  logo.setAlignmentX(0); sb.add(logo);
  JLabel sub=new JLabel("Tutte le app Nexiquar"); sub.setFont(new Font("SansSerif",Font.PLAIN,12)); sub.setForeground(SUB);
  sub.setAlignmentX(0); sb.add(sub); sb.add(Box.createVerticalStrut(16));
  JLabel cercaLbl=new JLabel("Cerca"); cercaLbl.setFont(new Font("SansSerif",Font.BOLD,12)); cercaLbl.setForeground(SUB); cercaLbl.setAlignmentX(0); sb.add(cercaLbl); sb.add(Box.createVerticalStrut(4));
  JTextField search=new JTextField(); search.setMaximumSize(new Dimension(400,32));
  search.putClientProperty("JTextField.placeholderText","Cerca");
  search.setFont(new Font("SansSerif",Font.PLAIN,14)); search.setAlignmentX(0);
  search.getDocument().addDocumentListener(new DocumentListener(){
    void upd(){query=search.getText().trim(); if(!query.isEmpty()){page="cerca";show();} else if(page.equals("cerca")){page="scopri";show();}}
    public void insertUpdate(DocumentEvent e){upd();} public void removeUpdate(DocumentEvent e){upd();} public void changedUpdate(DocumentEvent e){}
  });
  sb.add(search); sb.add(Box.createVerticalStrut(18));
  for(String[] n:new String[][]{{"scopri","⌂  Scopri"},{"categorie","▦  Categorie"},{"aggiornamenti","⬆  Aggiornamenti"}}){
    JButton b=new JButton(n[1]); b.setHorizontalAlignment(SwingConstants.LEFT);
    b.setFont(new Font("SansSerif",Font.PLAIN,15)); b.setForeground(TEXT);
    b.setBorder(new EmptyBorder(8,10,8,10)); b.setFocusPainted(false); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    b.setMaximumSize(new Dimension(400,38)); b.setAlignmentX(0);
    b.addActionListener(e->{page=n[0];detailApp=null;show();});
    navBtns.put(n[0],b); sb.add(b); sb.add(Box.createVerticalStrut(2));
  }
  sb.add(Box.createVerticalGlue());
  JButton upd=pill("Aggiorna Store",false);
  upd.setAlignmentX(0); upd.addActionListener(e->install(STORE,upd)); sb.add(upd);
  JLabel v=new JLabel("Versione "+VERSION); v.setForeground(SUB); v.setFont(new Font("SansSerif",Font.PLAIN,11));
  v.setAlignmentX(0); sb.add(Box.createVerticalStrut(8)); sb.add(v);
  return sb;
 }
 static void paintNav(){
  navBtns.forEach((k,b)->{
    boolean sel=k.equals(page)||(page.equals("dettaglio")&&k.equals(backPage));
    b.setOpaque(sel); b.setContentAreaFilled(sel);
    b.setBackground(sel?new Color(0xE8,0xE8,0xED):SIDEBAR);
    b.setForeground(sel?BLUE:TEXT);
    b.setFont(new Font("SansSerif",sel?Font.BOLD:Font.PLAIN,15));
  });
 }
 static void show(){
  paintNav(); content.removeAll();
  JComponent view=switch(page){
    case "categorie"->categoriesView();
    case "aggiornamenti"->updatesView();
    case "cerca"->searchView();
    case "dettaglio"->detailView(detailApp);
    default->discoverView();
  };
  JScrollPane sp=new JScrollPane(view); sp.setBorder(null); sp.setBackground(Color.WHITE);
  sp.getViewport().setBackground(Color.WHITE);
  sp.getVerticalScrollBar().setUnitIncrement(18);
  sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
  content.add(sp,BorderLayout.CENTER); content.revalidate(); content.repaint();
 }
 static JPanel pageBox(String title,String subtitle){
  JPanel p=new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setBackground(Color.WHITE);
  p.setBorder(new EmptyBorder(22,30,30,30));
  JLabel t=new JLabel(title); t.setFont(new Font("SansSerif",Font.BOLD,30)); t.setForeground(TEXT); t.setAlignmentX(0);
  p.add(t);
  if(subtitle!=null){JLabel s=new JLabel(subtitle); s.setFont(new Font("SansSerif",Font.PLAIN,14)); s.setForeground(SUB); s.setAlignmentX(0); p.add(s);}
  p.add(Box.createVerticalStrut(14));
  JSeparator sep=new JSeparator(); sep.setForeground(LINE); sep.setMaximumSize(new Dimension(4000,1)); sep.setAlignmentX(0); p.add(sep);
  p.add(Box.createVerticalStrut(8));
  return p;
 }
 static JPanel discoverView(){
  JPanel p=pageBox("Scopri","Le app Nexiquar in evidenza");
  // Hero
  App hero=APPS.stream().filter(a->a.name().equals("Nexibot")).findFirst().orElse(APPS.get(0));
  JPanel h=new JPanel(new BorderLayout(18,0)){
    protected void paintComponent(Graphics g){Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setPaint(new GradientPaint(0,0,new Color(0x5E,0x35,0xB1),getWidth(),getHeight(),new Color(0x00,0x89,0xC7)));
      g2.fillRoundRect(0,0,getWidth(),getHeight(),22,22);}
  };
  h.setOpaque(false); h.setBorder(new EmptyBorder(22,24,22,24)); h.setAlignmentX(0);
  h.setMaximumSize(new Dimension(4000,170));
  JPanel ht=new JPanel(); ht.setLayout(new BoxLayout(ht,BoxLayout.Y_AXIS)); ht.setOpaque(false);
  JLabel k=new JLabel("IN EVIDENZA · GIOCHI"); k.setForeground(new Color(255,255,255,200)); k.setFont(new Font("SansSerif",Font.BOLD,11));
  JLabel hn=new JLabel(hero.name()+" — "+hero.desc()); hn.setForeground(Color.WHITE); hn.setFont(new Font("SansSerif",Font.BOLD,24));
  JLabel hd=new JLabel("<html><body style='width:420px'>"+hero.longDesc()+"</body></html>"); hd.setForeground(new Color(255,255,255,225)); hd.setFont(new Font("SansSerif",Font.PLAIN,13));
  ht.add(k); ht.add(Box.createVerticalStrut(4)); ht.add(hn); ht.add(Box.createVerticalStrut(4)); ht.add(hd);
  h.add(ht,BorderLayout.CENTER);
  JLabel hi=new JLabel(icon(hero,110)); h.add(hi,BorderLayout.EAST);
  h.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  h.addMouseListener(new MouseAdapter(){public void mouseClicked(MouseEvent e){openDetail(hero);}});
  p.add(h); p.add(Box.createVerticalStrut(18));
  JLabel sec=new JLabel("App Nexiquar"); sec.setFont(new Font("SansSerif",Font.BOLD,20)); sec.setForeground(TEXT); sec.setAlignmentX(0);
  p.add(sec); p.add(Box.createVerticalStrut(6));
  for(App a:APPS) p.add(row(a));
  return p;
 }
 static JPanel categoriesView(){
  JPanel p=pageBox("Categorie","Sfoglia le app per categoria");
  JPanel chips=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0)); chips.setBackground(Color.WHITE); chips.setAlignmentX(0);
  chips.setMaximumSize(new Dimension(4000,44));
  for(String c:CATEGORIES){
    JButton b=pill(c,c.equals(selCategory));
    b.addActionListener(e->{selCategory=c;show();});
    chips.add(b);
  }
  p.add(chips); p.add(Box.createVerticalStrut(10));
  JLabel sec=new JLabel(selCategory); sec.setFont(new Font("SansSerif",Font.BOLD,20)); sec.setForeground(TEXT); sec.setAlignmentX(0);
  p.add(sec); p.add(Box.createVerticalStrut(6));
  boolean any=false;
  for(App a:APPS) if(a.category().equals(selCategory)){p.add(row(a));any=true;}
  if(!any){JLabel e=new JLabel("Nessuna app in questa categoria."); e.setForeground(SUB); e.setAlignmentX(0); p.add(e);}
  return p;
 }
 static JPanel updatesView(){
  JPanel p=pageBox("Aggiornamenti","App installate e aggiornamento dello Store");
  p.add(row(STORE,true));
  List<App> inst=APPS.stream().filter(Main::installed).toList();
  if(inst.isEmpty()){
    JLabel e=new JLabel("<html>Nessuna app installata dallo Store su questo computer.<br>Vai in <b>Scopri</b> e tocca <b>Ottieni</b> per installarne una.</html>");
    e.setForeground(SUB); e.setFont(new Font("SansSerif",Font.PLAIN,14)); e.setAlignmentX(0);
    p.add(Box.createVerticalStrut(16)); p.add(e);
  } else {
    JLabel sec=new JLabel("Installate"); sec.setFont(new Font("SansSerif",Font.BOLD,20)); sec.setForeground(TEXT); sec.setAlignmentX(0);
    p.add(Box.createVerticalStrut(14)); p.add(sec); p.add(Box.createVerticalStrut(6));
    for(App a:inst) p.add(row(a,true));
  }
  return p;
 }
 static JPanel searchView(){
  JPanel p=pageBox("Cerca","Risultati per \u201C"+query+"\u201D");
  String q=query.toLowerCase(Locale.ITALIAN); boolean any=false;
  for(App a:APPS) if((a.name()+" "+a.desc()+" "+a.category()).toLowerCase(Locale.ITALIAN).contains(q)){p.add(row(a));any=true;}
  if(!any){JLabel e=new JLabel("Nessuna app trovata."); e.setForeground(SUB); e.setAlignmentX(0); p.add(e);}
  return p;
 }
 static void openDetail(App a){backPage=page.equals("dettaglio")?backPage:page; detailApp=a; page="dettaglio"; show();}
 /** Riga stile App Store: icona, nome, sottotitolo, pillola Ottieni/Apri. */
 static JPanel row(App a){return row(a,false);}
 static JPanel row(App a,boolean updateMode){
  JPanel r=new JPanel(new BorderLayout(14,0)); r.setBackground(Color.WHITE);
  r.setBorder(new CompoundBorder(new MatteBorder(0,0,1,0,LINE),new EmptyBorder(10,6,10,6)));
  r.setMaximumSize(new Dimension(4000,86)); r.setAlignmentX(0);
  r.add(new JLabel(icon(a,60)),BorderLayout.WEST);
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
    public void mouseEntered(MouseEvent e){r.setBackground(HOVER);}
    public void mouseExited(MouseEvent e){r.setBackground(Color.WHITE);}
  });
  return r;
 }
 static JPanel detailView(App a){
  if(a==null) return discoverView();
  JPanel p=new JPanel(); p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS)); p.setBackground(Color.WHITE);
  p.setBorder(new EmptyBorder(16,30,30,30));
  JButton back=new JButton("‹  Indietro"); back.setForeground(BLUE); back.setFont(new Font("SansSerif",Font.PLAIN,15));
  back.setBorder(new EmptyBorder(4,0,10,0)); back.setContentAreaFilled(false); back.setFocusPainted(false);
  back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); back.setAlignmentX(0);
  back.addActionListener(e->{page=backPage;detailApp=null;show();});
  p.add(back);
  JPanel head=new JPanel(new BorderLayout(20,0)); head.setBackground(Color.WHITE); head.setAlignmentX(0);
  head.setMaximumSize(new Dimension(4000,150));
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
  p.add(Box.createVerticalStrut(20));
  // Meta row stile App Store
  JPanel meta=new JPanel(new GridLayout(1,6,0,0)); meta.setBackground(Color.WHITE); meta.setAlignmentX(0);
  meta.setBorder(new CompoundBorder(new MatteBorder(1,0,1,0,LINE),new EmptyBorder(12,0,12,0)));
  meta.setMaximumSize(new Dimension(4000,86));
  meta.add(metaCell(fmt(a.rating())+" ★","Valutazioni"));
  meta.add(metaCell("4+","Età"));
  meta.add(metaCell(a.category(),"Categoria"));
  meta.add(metaCell("Nexiquar","Sviluppatore"));
  meta.add(metaCell("IT","Lingua"));
  meta.add(metaCell(a.size(),"Dimensioni"));
  p.add(meta); p.add(Box.createVerticalStrut(20));
  JLabel ss=new JLabel("Anteprima"); ss.setFont(new Font("SansSerif",Font.BOLD,20)); ss.setForeground(TEXT); ss.setAlignmentX(0);
  p.add(ss); p.add(Box.createVerticalStrut(10));
  JPanel shots=new JPanel(new FlowLayout(FlowLayout.LEFT,14,0)); shots.setBackground(Color.WHITE); shots.setAlignmentX(0);
  shots.setMaximumSize(new Dimension(4000,300));
  String[] caps={a.desc(),"Interfaccia Liquid Glass","Account Nexiquar unico"};
  for(int i=0;i<3;i++) shots.add(shot(a,i,caps[i]));
  p.add(shots); p.add(Box.createVerticalStrut(20));
  JLabel ds=new JLabel("Descrizione"); ds.setFont(new Font("SansSerif",Font.BOLD,20)); ds.setForeground(TEXT); ds.setAlignmentX(0);
  p.add(ds); p.add(Box.createVerticalStrut(6));
  JLabel body=new JLabel("<html><body style='width:540px'>"+a.longDesc()+"</body></html>");
  body.setFont(new Font("SansSerif",Font.PLAIN,14)); body.setForeground(TEXT); body.setAlignmentX(0);
  p.add(body); p.add(Box.createVerticalStrut(16));
  JLabel info=new JLabel("<html><b>Informazioni</b><br>Sviluppatore: Nexiquar<br>Categoria: "+a.category()
    +"<br>Compatibilità: Linux, Windows, Android<br>Lingua: Italiano<br>Classificazione età: 4+<br>Prezzo: Gratis</html>");
  info.setFont(new Font("SansSerif",Font.PLAIN,13)); info.setForeground(SUB); info.setAlignmentX(0);
  p.add(info);
  return p;
 }
 static JPanel metaCell(String value,String label){
  JPanel c=new JPanel(); c.setLayout(new BoxLayout(c,BoxLayout.Y_AXIS)); c.setOpaque(false);
  JLabel v=new JLabel(value); v.setFont(new Font("SansSerif",Font.BOLD,16)); v.setForeground(TEXT); v.setAlignmentX(0.5f);
  JLabel l=new JLabel(label.toUpperCase(Locale.ITALIAN)); l.setFont(new Font("SansSerif",Font.BOLD,10)); l.setForeground(SUB); l.setAlignmentX(0.5f);
  c.add(v); c.add(Box.createVerticalStrut(3)); c.add(l); return c;
 }
 /** Screenshot generato: gradiente + icona + mock UI. */
 static JPanel shot(App a,int idx,String caption){
  Color[] base={new Color(0x5E,0x35,0xB1),new Color(0x00,0x89,0xC7),new Color(0xC2,0x18,0x5B)};
  JPanel s=new JPanel(){
    protected void paintComponent(Graphics g){
      Graphics2D g2=(Graphics2D)g; g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      int w=getWidth(),h=getHeight();
      g2.setPaint(new GradientPaint(0,0,base[idx%3],w,h,base[(idx+1)%3]));
      g2.fillRoundRect(0,0,w,h,20,20);
      g2.setColor(new Color(255,255,255,60)); g2.fillRoundRect(14,14,w-28,34,12,12);
      g2.setColor(new Color(255,255,255,45)); g2.fillRoundRect(14,h-64,w-28,50,12,12);
      ImageIcon ic=icon(a,84); ic.paintIcon(this,g2,(w-84)/2,64);
      g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif",Font.BOLD,14));
      FontMetrics fm=g2.getFontMetrics();
      g2.drawString(a.name(),(w-fm.stringWidth(a.name()))/2,168);
      g2.setFont(new Font("SansSerif",Font.PLAIN,11)); fm=g2.getFontMetrics();
      String cap=caption.length()>34?caption.substring(0,33)+"…":caption;
      g2.drawString(cap,(w-fm.stringWidth(cap))/2,h-34);
    }
  };
  s.setPreferredSize(new Dimension(200,260)); s.setOpaque(false);
  return s;
 }
 static JButton pill(String text,boolean solid){
  JButton b=new JButton(text){
    protected void paintComponent(Graphics g){
      Graphics2D g2=(Graphics2D)g; g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
      g2.setColor(solid?BLUE:(isEnabled()?PILL:new Color(0xE8,0xE8,0xED)));
      g2.fillRoundRect(0,0,getWidth(),getHeight(),getHeight(),getHeight());
      super.paintComponent(g);
    }
  };
  b.setForeground(solid?Color.WHITE:BLUE);
  b.setFont(new Font("SansSerif",Font.BOLD,14));
  b.setBorder(new EmptyBorder(7,22,7,22)); b.setContentAreaFilled(false); b.setFocusPainted(false);
  b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  return b;
 }
 static String fmt(double r){return String.format(Locale.ITALIAN,"%.1f",r);}
 static Map<String,ImageIcon> iconCache=new HashMap<>();
 static ImageIcon icon(App a,int size){
  String key=a.icon()+":"+size;
  return iconCache.computeIfAbsent(key,k->{
    try{var in=Main.class.getResourceAsStream("/assets/"+a.icon()+".png");
      if(in!=null){BufferedImage src=ImageIO.read(in);
        BufferedImage out=new BufferedImage(size,size,BufferedImage.TYPE_INT_ARGB);
        Graphics2D g=out.createGraphics(); g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setClip(new RoundRectangle2D.Float(0,0,size,size,size*0.24f,size*0.24f));
        g.drawImage(src,0,0,size,size,null); g.dispose();
        return new ImageIcon(out);}}catch(Exception ignored){}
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
 static void install(App app,JButton btn){
  btn.setEnabled(false); status.setText("Controllo GitHub "+app.name()+"…");
  new Thread(()->{try{
   String pat=win?app.winPat():app.linuxPat(); String tag="",name=null,url=null;
   try{
    String json=http("https://api.github.com/repos/Informatibotweb/"+app.repo()+"/releases/latest");
    tag=match(json,"\"tag_name\"\\s*:\\s*\"([^\"]+)\"");
    // Filename comes from the asset URL itself: pairing release "name" with
    // the first download URL skipped the first asset (APK/pacchetto non trovato).
    // Per lo Store preferisci il nuovo nome Nexiquar-Store-* se ci sono entrambi.
    Matcher m=Pattern.compile("\"browser_download_url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
    while(m.find()){String u=m.group(1).replace("\\/","/");String n=URLDecoder.decode(u.substring(u.lastIndexOf('/')+1),"UTF-8");
      if(n.matches(pat)){if(name==null||n.startsWith("Nexiquar-Store-")){name=n;url=u;}
        if(name.contains("Mini-1.2")||(!name.contains("Mini-1.1")&&!name.startsWith("Nexiquar-Suite-Launcher-")))break;}}
   }catch(Exception ignored){}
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
 static String match(String s,String r){Matcher m=Pattern.compile(r).matcher(s);return m.find()?m.group(1):"";}
}
