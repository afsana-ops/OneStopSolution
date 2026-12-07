package campusassist;
import java.io.*;
import java.time.*;
import java.util.*;
import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME) @interface CourseTopic { String value(); }
interface Identified { String id(); }
interface Repository<T extends Identified> { void add(T item); T find(String id); interface Audit { void log(String message); } }
interface TicketRepository extends Repository<Ticket> { int MAX_TITLE=120; }
class MemoryRepository<T extends Identified> implements Repository<T> {
 private final Map<String,T> items=new LinkedHashMap<>();
 public void add(T item){items.put(item.id(),item);} public T find(String id){return items.get(id);} public List<T> all(){return new ArrayList<>(items.values());}
 static int count(Collection<? extends Identified> items){return items.size();}
}
abstract class User implements Identified {
 private final String username; private String password; private boolean active=true; protected String name;
 User(String username,String password,String name){this.username=username;this.password=password.contains(":")?password:Accounts.hash(password);this.name=name;}
 public final String id(){return username;} final boolean matches(String p){return active&&Accounts.matches(password,p);} String passwordHash(){return password;} void passwordHash(String value){password=value;} boolean active(){return active;} void active(boolean value){active=value;} abstract String role();
 boolean canSubmit(){return false;} boolean canManage(Ticket t){return false;} boolean canView(Ticket t){return canManage(t)||id().equals(t.owner);}
}
abstract class Requester extends User { Requester(String u,String p,String n){super(u,p,n);} @Override boolean canSubmit(){return true;} }
final class Student extends Requester { Student(String u,String p,String n){super(u,p,n);} @Override String role(){return "Student";} }
final class Faculty extends Requester { Faculty(String u,String p,String n){super(u,p,n);} @Override String role(){return "Faculty";} }
class Staff extends User { private final Department department; Staff(String u,String p,String n,Department d){super(u,p,n);department=d;} @Override String role(){return "Support staff";} @Override boolean canManage(Ticket t){return t.department==department;} Department department(){return department;} }
final class Admin extends Staff { Admin(String u,String p,String n){super(u,p,n,null);} @Override String role(){return "Administrator";} @Override boolean canManage(Ticket t){return true;} }
enum Department { IT, ACCOUNTS, ACADEMIC, LIBRARY, ADMINISTRATION }
enum Priority { LOW, NORMAL, HIGH, URGENT; int hours(){switch(this){case URGENT:return 4;case HIGH:return 24;case NORMAL:return 48;default:return 72;}} }
enum Status { OPEN, IN_PROGRESS, RESOLVED, REOPENED }
enum RequestType { COMPLAINT, SERVICE_REQUEST }
class Ticket implements Serializable, Identified {
 private static final long serialVersionUID=1L;
 final String id,owner,title,description; final Department department; final Priority priority; final RequestType type; final Instant created;
 private List<String> history=new LinkedList<>(); private int rating; private Status status=Status.OPEN; private String solution="",feedback=""; private Instant due;
 Ticket(String id,String owner,String title,String description,Department department,Priority priority,RequestType type){this(id,owner,title,description,department,priority,type,Instant.now());}
 Ticket(String id,String owner,String title,String description,Department department,Priority priority,RequestType type,Instant created){this.id=id;this.owner=owner;this.title=title;this.description=description;this.department=department;this.priority=priority;this.type=type;this.created=created;due=created.plusSeconds(priority.hours()*3600L);}
 public String id(){return id;} Status status(){return status;} String solution(){return solution;} String feedback(){return feedback;} Instant due(){return due;}
 List<String> history(){return history==null?List.of():List.copyOf(history);} void record(String event){if(history==null)history=new LinkedList<>();history.add(Instant.now()+" | "+event);} int rating(){return rating;} void rating(int value){rating=value;} boolean overdue(){return status!=Status.RESOLVED && Instant.now().isAfter(due);} void update(Status s,String note){status=s;solution=note;} void feedback(String note){feedback=note;} void reopen(String note){feedback=note;status=Status.REOPENED;due=Instant.now().plusSeconds(priority.hours()*3600L);}
}
final class LiveTicketRepository extends MemoryRepository<Ticket> implements TicketRepository {}
class ValidationException extends Exception { ValidationException(String message){super(message);} }
