
import java.nio.file.*;
import java.util.*;

public class Launcher {

    public static void main(String[] args) throws Exception {

        Path jarFile = Path.of("CampusAssist.jar");

        if (!Files.isRegularFile(jarFile)) {
            System.err.println("CampusAssist.jar not found.");
            System.err.println("Please run: java Build.java");
            System.exit(1);
        }

        boolean windows = System.getProperty("os.name")
                .toLowerCase(Locale.ROOT)
                .startsWith("windows");

        String javaExecutable = Path.of(
                System.getProperty("java.home"),
                "bin",
                windows ? "java.exe" : "java"
        ).toString();

        List<String> command = new ArrayList<>();

        command.add(javaExecutable);
        command.add("-jar");
        command.add(jarFile.toString());

        command.addAll(Arrays.asList(args));

        System.out.println("Launching CampusAssist 3.0...");

        Process process = new ProcessBuilder(command)
                .inheritIO()
                .start();

        System.exit(process.waitFor());
    }
}
