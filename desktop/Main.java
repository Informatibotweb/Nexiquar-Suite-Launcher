package app.nexiquar.suite;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.io.*; import java.net.*; import java.nio.file.*; import java.security.MessageDigest; import java.util.*; import java.util.List; import java.util.regex.*;
public class Main {
 static final String VERSION="1.1.2";
 record App(String name,String desc,String icon,String repo,String androidPkg,String linuxCmd,String web,String linuxPat,String winPat,String apkPat){}
 static final List<App> APPS=List.of(
  new App("Nexiquar Drive","File cifrati NexiCloud","drive","Nexiquar-Drive-App","app.nexiquar.drive","nexiquar-drive","https://nexicloud.netlify.app/drive",".*Linux.*\\.deb",".*Windows.*\\.zip",".*Android\\.apk"),
  new App("NexiWord","Documenti NexiOffice","nexiword","NexiWord","app.nexiquar.nexiword.mini","nexiword","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiDeck","Presentazioni NexiOffice","nexideck","NexiDeck","app.nexiquar.nexideck.mini","nexideck","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiGrid","Fogli NexiOffice","nexigrid","NexiGrid","app.nexiquar.nexigrid.mini","nexigrid","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("NexiPDF","PDF NexiOffice","nexipdf","NexiPDF","app.nexiquar.nexipdf.mini","nexipdf","https://nexicloud.netlify.app/nexioffice.html",".*\\.deb",".*Windows.*\\.zip",".*Mini.*Android\\.apk"),
  new App("Quar AI","AI Nexiquar + NexiAgent","quar","Quar-AI-App","app.nexiquar.quar","quar-ai","https://quar-ai.netlify.app",".*\\.deb",".*Windows.*\\.zip",".*Android\\.apk"),
  new App("NexiAgent","AI ufficiale Nexiquar","agent","Nexiquar-Web-Apps","app.nexiquar.agentweb","nexiquar-nexiagent","https://nexiagent-chat.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiAgent-.*Android\\.apk"),
  new App("Orbli","Social Nexiquar","orbli","Nexiquar-Web-Apps","app.nexiquar.orbli","nexiquar-orbli","https://orbli.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","Orbli-.*Android\\.apk"),
  new App("LinkLoopChat","Chat Nexiquar","linkloop","Nexiquar-Web-Apps","app.nexiquar.linkloop","nexiquar-linkloop","https://linkloopchat.netlify.app",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","LinkLoopChat-.*Android\\.apk"),
  new App("Nexiquar TV","TV e video Nexiquar","tv","Nexiquar-Web-Apps","app.nexiquar.tv","nexiquar-tv","https://nexicloud.netlify.app/tv/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiquarTV-.*Android\\.apk"),
  new App("NexiMusic","Musica Nexiquar","music","Nexiquar-Web-Apps","app.nexiquar.music","nexiquar-music","https://nexicloud.netlify.app/music/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMusic-.*Android\\.apk"),
  new App("NexiMail","Email Nexiquar","mail","Nexiquar-Web-Apps","app.nexiquar.mail","nexiquar-mail","https://nexicloud.netlify.app/mail/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMail-.*Android\\.apk"),
  new App("NexiMaps","Mappe Nexiquar","maps","Nexiquar-Web-Apps","app.nexiquar.maps","nexiquar-maps","https://nexicloud.netlify.app/maps/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMaps-.*Android\\.apk"),
  new App("NexiMeet","Videochiamate Nexiquar","meet","Nexiquar-Web-Apps","app.nexiquar.meet","nexiquar-meet","https://nexicloud.netlify.app/meet/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiMeet-.*Android\\.apk"),
  new App("NexiWeather","Meteo Nexiquar","weather","Nexiquar-Web-Apps","app.nexiquar.weather","nexiquar-weather","https://nexicloud.netlify.app/weather/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiWeather-.*Android\\.apk"),
  new App("NexiDev","Sviluppo Nexiquar","dev","Nexiquar-Web-Apps","app.nexiquar.dev","nexiquar-dev","https://nexicloud.netlify.app/apps/dev/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiDev-.*Android\\.apk"),
  new App("NexiDocs","Documenti Nexiquar","docs","Nexiquar-Web-Apps","app.nexiquar.docs","nexiquar-docs","https://nexicloud.netlify.app/docs/",".*Web-Apps.*Linux.*\\.deb",".*Web-Apps.*Windows.*\\.zip","NexiDocs-.*Android\\.apk"),
  new App("Nexibot","Caccia alle Orbite","nexibot","Nexiquar-Launcher","app.nexiquar.launcher","nexiquar-launcher","https://nexibot-game.netlify.app",".*Linux.*",".*Windows.*\\.zip",".*Android\\.apk")
 );
 static boolean win=System.getProperty("os.name").toLowerCase().contains("win");
 static Path dir=Path.of(System.getProperty("user.home"),"NexiquarApps");
 static Properties state=new Properties(); static Path stateFile=dir.resolve("installed.properties");
 static JLabel status=new JLabel("Pronto");
 public static void main(String[] a)throws Exception{
   Files.createDirectories(dir); if(Files.exists(stateFile)) try(var in=Files.newInputStream(stateFile)){state.load(in);}
   SwingUtilities.invokeLater(Main::ui);
 }
 static void save(){try(var o=Files.newOutputStream(stateFile)){state.store(o,"Nexiquar Suite");}catch(Exception e){}}
 static void ui(){
  JFrame f=new JFrame("Nexiquar Suite Launcher "+VERSION); f.setDefaultCloseOperation(3); f.setSize(980,680); f.setLocationRelativeTo(null);
  JPanel root=new JPanel(new BorderLayout()){protected void paintComponent(Graphics g){Graphics2D g2=(Graphics2D)g;g2.setPaint(new GradientPaint(0,0,new Color(88,28,135),getWidth(),getHeight(),new Color(8,145,178)));g2.fillRect(0,0,getWidth(),getHeight());}};
  JLabel title=new JLabel("  Nexiquar Suite  ·  tutte le app NX"); title.setFont(new Font("SansSerif",Font.BOLD,28)); title.setForeground(Color.WHITE); title.setBorder(BorderFactory.createEmptyBorder(18,10,8,10));
  root.add(title,BorderLayout.NORTH);
  JPanel grid=new JPanel(new GridLayout(0,3,14,14)); grid.setOpaque(false); grid.setBorder(BorderFactory.createEmptyBorder(10,18,10,18));
  for(App app:APPS) grid.add(card(app));
  JScrollPane sp=new JScrollPane(grid); sp.setOpaque(false); sp.getViewport().setOpaque(false); sp.setBorder(null); root.add(sp,BorderLayout.CENTER);
  JPanel bottom=new JPanel(new BorderLayout()); bottom.setOpaque(false);
  status.setForeground(Color.WHITE); bottom.add(status,BorderLayout.CENTER);
  JButton upd=new JButton("⬆ Aggiorna Launcher"); upd.addActionListener(e->install(new App("Launcher","","launcher","Nexiquar-Suite-Launcher","","","", "Nexiquar-Suite-Launcher-[0-9.]+-Linux-x64\\.deb","Nexiquar-Suite-Launcher-[0-9.]+-Windows-x64\\.zip","Nexiquar-Suite-Launcher-[0-9.]+-Android\\.apk"),upd));
  bottom.add(upd,BorderLayout.EAST); root.add(bottom,BorderLayout.SOUTH);
  f.setContentPane(root); f.setVisible(true);
 }
 static JPanel card(App app){
  JPanel p=new JPanel(new BorderLayout(8,8)){protected void paintComponent(Graphics g){Graphics2D g2=(Graphics2D)g;g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g2.setColor(new Color(255,255,255,70));g2.fillRoundRect(0,0,getWidth(),getHeight(),28,28);g2.setColor(new Color(255,255,255,180));g2.drawRoundRect(1,1,getWidth()-3,getHeight()-3,28,28);}};
  p.setOpaque(false); p.setBorder(BorderFactory.createEmptyBorder(14,14,14,14));
  try{var in=Main.class.getResourceAsStream("/assets/"+app.icon()+".png"); if(in!=null){ImageIcon ic=new ImageIcon(in.readAllBytes()); p.add(new JLabel(new ImageIcon(ic.getImage().getScaledInstance(72,72,Image.SCALE_SMOOTH))),BorderLayout.WEST);}}catch(Exception ignored){}
  JLabel t=new JLabel("<html><b>"+app.name()+"</b><br>"+app.desc()+"<br><small>"+state.getProperty(app.name(),"")+"</small></html>"); t.setForeground(Color.WHITE); p.add(t,BorderLayout.CENTER);
  JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT,6,0)); btns.setOpaque(false);
  JButton open=new JButton("Apri"); open.addActionListener(e->open(app));
  btns.add(open);
  if(!app.repo().isEmpty()){JButton ins=new JButton(state.containsKey(app.name())?"Aggiorna":"Installa"); ins.addActionListener(e->install(app,ins)); btns.add(ins);}
  p.add(btns,BorderLayout.SOUTH); return p;
 }
 static void open(App app){
  try{
   if(!win && !app.linuxCmd().isEmpty()){try{new ProcessBuilder(app.linuxCmd()).start(); status.setText("Aperta "+app.name()); return;}catch(Exception ignored){}}
   Desktop.getDesktop().browse(URI.create(app.web()));
  }catch(Exception e){status.setText("Errore: "+e.getMessage());}
 }
 static String http(String url)throws Exception{HttpURLConnection c=(HttpURLConnection)URI.create(url).toURL().openConnection();c.setRequestProperty("User-Agent","NexiquarSuite/"+VERSION);c.setRequestProperty("Accept","application/vnd.github+json");try(var in=c.getInputStream()){return new String(in.readAllBytes());}}
 static void install(App app,JButton btn){
  btn.setEnabled(false); status.setText("Controllo GitHub "+app.name()+"…");
  new Thread(()->{try{
   String pat=win?app.winPat():app.linuxPat(); String tag="",name=null,url=null;
   try{
    String json=http("https://api.github.com/repos/Informatibotweb/"+app.repo()+"/releases/latest");
    tag=match(json,"\"tag_name\"\\s*:\\s*\"([^\"]+)\"");
    // Filename comes from the asset URL itself: pairing release "name" with
    // the first download URL skipped the first asset (APK/pacchetto non trovato).
    Matcher m=Pattern.compile("\"browser_download_url\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
    while(m.find()){String u=m.group(1).replace("\\/","/");String n=URLDecoder.decode(u.substring(u.lastIndexOf('/')+1),"UTF-8");if(n.matches(pat)){name=n;url=u;if(name.contains("Mini-1.2")||!name.contains("Mini-1.1"))break;}}
   }catch(Exception ignored){}
   if(url==null&&app.repo().equals("Nexiquar-Suite-Launcher")){name=win?"Nexiquar-Suite-Launcher-Windows-x64.zip":"Nexiquar-Suite-Launcher-Linux-x64.deb";url="https://github.com/Informatibotweb/Nexiquar-Suite-Launcher/releases/latest/download/"+name;tag="latest";}
   if(url==null) throw new IOException("Pacchetto non trovato per questa piattaforma in "+app.repo());
   Path out=dir.resolve(name); status.setText("Scarico "+name+"…");
   HttpURLConnection c=(HttpURLConnection)URI.create(url).toURL().openConnection(); c.setRequestProperty("User-Agent","NexiquarSuite/"+VERSION);
   try(var in=c.getInputStream(); var o=Files.newOutputStream(out)){in.transferTo(o);}
   final String ftag=tag; state.setProperty(app.name(),ftag); save();
   SwingUtilities.invokeLater(()->{status.setText("Scaricata "+app.name()+" "+ftag+" — apro installer"); btn.setText("Aggiorna"); btn.setEnabled(true);});
   if(win && name.endsWith(".zip")){Path dest=dir.resolve(app.name().replace(" ","")); Files.createDirectories(dest); try(var z=new java.util.zip.ZipFile(out.toFile())){var en=z.entries(); while(en.hasMoreElements()){var e=en.nextElement(); Path t=dest.resolve(e.getName()).normalize(); if(!t.startsWith(dest))continue; if(e.isDirectory())Files.createDirectories(t); else {Files.createDirectories(t.getParent()); try(var in=z.getInputStream(e)){Files.copy(in,t,StandardCopyOption.REPLACE_EXISTING);}}}}
     Files.walk(dest).filter(p->p.getFileName().toString().toLowerCase().endsWith(".bat")||p.getFileName().toString().toLowerCase().endsWith(".exe")).findFirst().ifPresent(p->{try{new ProcessBuilder("cmd","/c","start","",p.toString()).directory(p.getParent().toFile()).start();}catch(Exception ignored){}});
   } else {
     try{Desktop.getDesktop().open(out.toFile());}catch(Exception e){new ProcessBuilder("xdg-open",out.toString()).start();}
   }
  }catch(Exception e){SwingUtilities.invokeLater(()->{status.setText("Errore "+app.name()+": "+e.getMessage());btn.setEnabled(true);});}}).start();
 }
 static String match(String s,String r){Matcher m=Pattern.compile(r).matcher(s);return m.find()?m.group(1):"";}
}
