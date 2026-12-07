package campusassist;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicReference;
public final class GuiTest {
 static <T extends Component> T find(Container c,Class<T> type,String label){for(Component x:c.getComponents()){if(type.isInstance(x)&&(label==null||x instanceof JButton b&&label.equals(b.getText())))return type.cast(x);if(x instanceof Container nested){T result=find(nested,type,label);if(result!=null)return result;}}return null;}
 static JButton button(Container c,String label){JButton b=find(c,JButton.class,label);if(b==null)throw new AssertionError("Missing button: "+label);return b;}
 static void check(boolean b,String message){if(!b)throw new AssertionError(message);System.out.println("PASS: "+message);}
 static JDialog dialog(String title){for(Window w:Window.getWindows())if(w instanceof JDialog d&&d.isShowing()&&d.getTitle().equals(title))return d;throw new AssertionError("Missing dialog: "+title);}
 public static void main(String[] args)throws Exception{
  Path data=Files.createTempDirectory("campus-gui-");AtomicReference<Throwable> error=new AtomicReference<>();
  SwingUtilities.invokeAndWait(()->{try(Helpdesk h=new Helpdesk(data)){
   UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());Main.Window w=new Main.Window(h);
   try{check(GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().contains(w.getBounds()),"Main window fits display");
   find(w,JTextField.class,null).setText("student");find(w,JPasswordField.class,null).setText("student123");button(w,"Sign in").doClick();check(button(w,"New request").isShowing(),"Student dashboard");
   Timer t=new Timer(150,e->{try{JDialog d=dialog("New service request");check(GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().contains(d.getBounds()),"Request dialog fits display");JButton submit=button(d,"Submit request");check(submit.isShowing()&&button(d,"Cancel").isShowing(),"Request actions visible");JTextField title=find(d,JTextField.class,null);check(title.getHeight()<60,"Normal title field height");title.setText("WiFi issue");find(d,JTextArea.class,null).setText("Cannot connect");new Timer(150,z->{for(Window x:Window.getWindows())if(x instanceof JDialog jd&&jd.isShowing())jd.dispose();((Timer)z.getSource()).stop();}).start();submit.doClick();}catch(Throwable x){error.set(x);for(Window q:Window.getWindows())if(q instanceof JDialog)q.dispose();}});t.setRepeats(false);t.start();button(w,"New request").doClick();if(error.get()!=null)throw new AssertionError(error.get());check(find(w,JTable.class,null).getRowCount()==1,"GUI ticket submission");
   button(w,"Sign out").doClick();find(w,JTextField.class,null).setText("admin");find(w,JPasswordField.class,null).setText("admin123");button(w,"Sign in").doClick();check(button(w,"Backup now").isShowing(),"Administrator dashboard");check(find(w,JTable.class,null).getRowCount()==1,"Admin sees ticket");
   }finally{w.dispose();}
  }catch(Throwable x){error.set(x);}});
  if(error.get()!=null){error.get().printStackTrace();System.exit(1);}try(var files=Files.walk(data)){for(Path p:files.sorted(java.util.Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}System.out.println("GUI CHECKS PASSED");System.exit(0);
 }
}
