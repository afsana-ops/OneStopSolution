package campusassist;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Persistent local accounts, with salted password verification. */
final class Accounts {
 static String hash(String password){byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);return Base64.getEncoder().encodeToString(salt)+":"+derive(password,salt);}
 private static String derive(String password,byte[] salt){PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256);try{return Base64.getEncoder().encodeToString(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded());}catch(GeneralSecurityException e){throw new IllegalStateException(e);}finally{spec.clearPassword();}}
 static boolean matches(String stored,String password){String[] parts=stored.split(":",2);return MessageDigest.isEqual(parts[1].getBytes(java.nio.charset.StandardCharsets.US_ASCII),derive(password,Base64.getDecoder().decode(parts[0])).getBytes(java.nio.charset.StandardCharsets.US_ASCII));}
 static User create(String id,String hash,String name,String role,Department department){return switch(role){case "Student"->new Student(id,hash,name);case "Faculty"->new Faculty(id,hash,name);case "Support staff"->new Staff(id,hash,name,Objects.requireNonNull(department));case "Administrator"->new Admin(id,hash,name);default->throw new IllegalArgumentException("Unknown role");};}
 static void save(Path root,Map<String,User> users)throws IOException{Properties p=new Properties();for(User u:users.values()){String prefix=u.id()+".";p.setProperty(prefix+"name",u.name);p.setProperty(prefix+"role",u.role());p.setProperty(prefix+"hash",u.passwordHash());p.setProperty(prefix+"active",Boolean.toString(u.active()));if(u instanceof Staff s&&s.department()!=null)p.setProperty(prefix+"department",s.department().name());}Path tmp=root.resolve("accounts.tmp");try(OutputStream out=Files.newOutputStream(tmp)){p.store(out,"CampusAssist local account records");}try{Files.move(tmp,root.resolve("accounts.properties"),StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException ex){Files.move(tmp,root.resolve("accounts.properties"),StandardCopyOption.REPLACE_EXISTING);}}
 static void load(Path root,Map<String,User> users)throws IOException{Properties p=new Properties();try(InputStream in=Files.newInputStream(root.resolve("accounts.properties"))){p.load(in);}Map<String,User> loaded=new HashMap<>();try{for(String key:p.stringPropertyNames()){if(!key.endsWith(".role"))continue;String id=key.substring(0,key.length()-5),prefix=id+".";String dept=p.getProperty(prefix+"department");User u=create(id,p.getProperty(prefix+"hash"),p.getProperty(prefix+"name"),p.getProperty(key),dept==null?null:Department.valueOf(dept));u.active(Boolean.parseBoolean(p.getProperty(prefix+"active","true")));loaded.put(id,u);}if(loaded.values().stream().noneMatch(u->u instanceof Admin&&u.active()))throw new IllegalArgumentException("No active administrator");}catch(RuntimeException e){throw new IOException("Invalid account file",e);}users.clear();users.putAll(loaded);}
}
