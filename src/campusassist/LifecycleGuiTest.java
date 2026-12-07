package campusassist;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicReference;
public final class LifecycleGuiTest {
 static int checks;
 static void check(boolean ok,String msg){GuiTest.check(ok,msg);checks++;}
 static <T extends Component>T find(Container c,Class<T> t){return GuiTest.find(c,t,null);}
 static void click(Container c,String label){GuiTest.button(c,label).doClick();}
 interface Task{void run()throws Exception;}
 static void modal(Main.Window w,String button,String title,Task task)throws Exception{
  AtomicReference<Throwable> error=new AtomicReference<>();Timer timer=new Timer(100,e->{try{JDialog d=GuiTest.dialog(title);check(GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().contains(d.getBounds()),title+" fits screen");task.run();}catch(Throwable x){error.set(x);for(Window q:Window.getWindows())if(q instanceof JDialog)q.dispose();}});timer.setRepeats(false);timer.start();click(w,button);if(error.get()!=null)throw new AssertionError(error.get());
 }
 static void login(Main.Window w,String user,String pass){find(w,JTextField.class).setText(user);find(w,JPasswordField.class).setText(pass);click(w,"Sign in");check(GuiTest.button(w,"Sign out").isShowing(),user+" login");}
 static void select(Main.Window w){JTable table=find(w,JTable.class);table.setRowSelectionInterval(0,0);}
 static void note(Main.Window w,String button,String title,String text,Status status)throws Exception{select(w);modal(w,button,title,()->{JDialog d=GuiTest.dialog(title);if(status!=null)find(d,JComboBox.class).setSelectedItem(status);find(d,JTextArea.class).setText(text);click(d,"Save");});}
 static void closeMessage(){Timer t=new Timer(150,e->{for(Window q:Window.getWindows())if(q instanceof JDialog d&&d.isShowing()&&d.getTitle().equals("Message"))d.dispose();});t.setRepeats(false);t.start();}
 public static void main(String[] args)throws Exception{Path data=Files.createTempDirectory("campus-life-");AtomicReference<Throwable> err=new AtomicReference<>();SwingUtilities.invokeAndWait(()->{try(Helpdesk h=new Helpdesk(data)){UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());Main.Window w=new Main.Window(h);try{
 login(w,"faculty","faculty123");modal(w,"New request","New service request",()->{JDialog d=GuiTest.dialog("New service request");find(d,JTextField.class).setText("Projector issue");find(d,JTextArea.class).setText("Projector needs repair");closeMessage();click(d,"Submit request");});check(find(w,JTable.class).getRowCount()==1,"Faculty submits ticket");click(w,"Sign out");login(w,"student","student123");check(find(w,JTable.class).getRowCount()==0,"Student cannot see faculty ticket");click(w,"Sign out");
 for(String account:new String[]{"accounts","academic","library","office"}){login(w,account,"staff123");check(find(w,JTable.class).getRowCount()==0,account+" sees only own department");click(w,"Sign out");}
 login(w,"it","staff123");check(find(w,JTable.class).getRowCount()==1,"IT receives request");click(w,"Priority queue");select(w);modal(w,"View ticket","Ticket details",()->{JDialog d=GuiTest.dialog("Ticket details");check(find(d,JTextArea.class).getText().contains("Projector issue"),"Ticket details shown");click(d,"Close");});note(w,"Update status","Update ticket","Investigating",Status.IN_PROGRESS);check(find(w,JTable.class).getValueAt(0,5)==Status.IN_PROGRESS,"GUI progress update");note(w,"Update status","Update ticket","Repaired",Status.RESOLVED);check(find(w,JTable.class).getValueAt(0,5)==Status.RESOLVED,"GUI resolution");click(w,"Sign out");login(w,"faculty","faculty123");note(w,"Feedback","Ticket feedback","Thank you",null);check(h.search(h.login("faculty","faculty123"),"").get(0).feedback().equals("Thank you"),"GUI feedback persisted");note(w,"Reopen","Reopen ticket","Issue returned",null);check(find(w,JTable.class).getValueAt(0,5)==Status.REOPENED,"GUI reopen");click(w,"Sign out");login(w,"admin","admin123");note(w,"Update status","Update ticket","Replaced projector",Status.RESOLVED);check(find(w,JTable.class).getValueAt(0,5)==Status.RESOLVED,"Admin resolves reopened request");closeMessage();click(w,"Backup now");check(Files.exists(data.resolve("tickets-backup.dat")),"GUI manual backup");
 }finally{w.dispose();}}catch(Throwable x){err.set(x);}});if(err.get()!=null){err.get().printStackTrace();System.exit(1);}System.out.println("ALL "+checks+" LIFECYCLE GUI CHECKS PASSED");System.exit(0);}
}
