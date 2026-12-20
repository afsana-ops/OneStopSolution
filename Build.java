
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;
import java.util.spi.ToolProvider;

public class Build {

    public static void main(String[] args) throws Exception {

        Path source = Path.of("src", "campusassist");
        Path output = Path.of("build");

        if (!Files.isDirectory(source)) {
            System.err.println("Source directory not found: " + source);
            System.exit(1);
        }

        Files.createDirectories(output);

        System.out.println("====================================");
        System.out.println("   CampusAssist 3.0 - Java Builder");
        System.out.println("====================================");

        List<String> options = new ArrayList<>(List.of(
                "--release", "17",
                "-encoding", "UTF-8",
                "-d", "build"
        ));

        try (Stream<Path> files = Files.list(source)) {
            files.filter(Files::isRegularFile)
                 .filter(p -> p.toString().endsWith(".java"))
                 .sorted()
                 .map(Path::toString)
                 .forEach(options::add);
        }

        if (options.size() == 6) {
            System.err.println("No Java source files found.");
            System.exit(1);
        }

        ToolProvider javac = ToolProvider.findFirst("javac")
                .orElseThrow(() ->
                        new IllegalStateException("JDK compiler not found."));

        System.out.println("Compiling Java source files...");

        int result = javac.run(
                System.out,
                System.err,
                options.toArray(String[]::new)
        );

        if (result != 0) {
            System.err.println("Compilation failed.");
            System.exit(result);
        }

        ToolProvider jar = ToolProvider.findFirst("jar")
                .orElseThrow(() ->
                        new IllegalStateException("JAR tool not found."));

        System.out.println("Creating CampusAssist.jar...");

        result = jar.run(
                System.out,
                System.err,
                "--create",
                "--file", "CampusAssist.jar",
                "--main-class", "campusassist.Main",
                "-C", "build", "."
        );

        if (result != 0) {
            System.err.println("JAR creation failed.");
            System.exit(result);
        }

        System.out.println("BUILD SUCCESSFUL");
        System.out.println("Generated: CampusAssist.jar");
    }
}
