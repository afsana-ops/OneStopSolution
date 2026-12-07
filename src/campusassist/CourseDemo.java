package campusassist;
import java.util.*;
import java.lang.annotation.*;
/** Runnable syllabus examples supplementing the application. */
public final class CourseDemo {
 private int requests=3;
 class Counter {int value(){return requests;}}
 static class Formatter {static String format(String s){return s.trim().replace(' ','_');}}
 public static void main(String[] args)throws Exception{
  byte b=1;short s=2;int n=3;long l=4L;float f=1.5f;double d=2.5;char c='A';boolean active=true;
  int[] counts={b,s,n};int total=0;for(int x:counts)total+=x;int i=0;while(i<counts.length)i++;do{i--;}while(i>0);for(int j=0;j<counts.length;j++){if(j==1)continue;if(j==2)break;}
  int result=active?++total:0;result=(result*2-1)/2;result%=10;boolean valid=result>=0&&!(result<0);System.out.println("Primitive/operator example: "+result+" "+valid+" "+l+" "+f+" "+d+" "+c);
  String raw=args.length==0?" IT request ":args[0];String clean=raw.trim();char first=clean.isEmpty()?'?':clean.charAt(0);char[] chars=clean.toCharArray();System.out.println(Formatter.format(clean)+" / "+first+" / "+chars.length+" / "+clean.equalsIgnoreCase("IT request"));
  CourseDemo demo=new CourseDemo();System.out.println(demo.new Counter().value());
  MemoryRepository<Ticket> repo=new MemoryRepository<>();Ticket t=new Ticket("DEMO","student","Test","Example",Department.IT,Priority.NORMAL,RequestType.COMPLAINT);repo.add(t);System.out.println(repo.find("DEMO").id()+" count="+MemoryRepository.count(repo.all()));
  Integer boxed=counts[0];int unboxed=boxed;List<Integer> list=new ArrayList<>();list.add(unboxed);Set<Integer> set=new HashSet<>(list);Queue<Integer> queue=new LinkedList<>(set);Map<String,Integer> map=new HashMap<>();map.put("count",queue.remove());System.out.println(map);
  try{try{Integer.parseInt("invalid");}catch(NumberFormatException e){throw new ValidationException("Invalid number");}}catch(ValidationException|IllegalStateException e){System.out.println(e.getMessage());}finally{System.out.println("Validation complete");}
  for(var m:Helpdesk.class.getDeclaredMethods())if(m.isAnnotationPresent(CourseTopic.class))System.out.println(m.getAnnotation(CourseTopic.class).value());
  Thread worker=new Thread(()->System.out.println("Worker running"));System.out.println(worker.getState());worker.start();worker.join();System.out.println(worker.getState());
  Object temporary=new Object();temporary=null; // Eligible for garbage collection; timing is JVM-controlled.
  User u=new Student("demo","pw","Student");System.out.println("Dynamic dispatch: "+u.role());
 }
}
