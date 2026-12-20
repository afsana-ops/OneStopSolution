
import java.nio.file.*;
import java.util.Locale;

public class TestRunner {

    public static void main(String[] args) throws Exception {

        if (!Files.isRegularFile(Path.of("CampusAssist.jar"))) {
            System.err.println("CampusAssist.jar not found.");
            System.err.println("Please run: java Build.java");
            System.exit(1);
        }

        String[] tests = {
                "SelfTest",
                "ProposalTest",
                "UpgradeTest",
                "CourseDemo",
                "GuiTest",
                "LifecycleGuiTest",
                "UpgradeGuiTest"
        };

        boolean windows = System.getProperty("os.name")
                .toLowerCase(Locale.ROOT)
                .startsWith("windows");

        String javaExecutable = Path.of(
                System.getProperty("java.home"),
                "bin",
                windows ? "java.exe" : "java"
        ).toString();

        int passed = 0;

        System.out.println("====================================");
        System.out.println(" CampusAssist 3.0 - Automated Tests");
        System.out.println("====================================");

        for (String test : tests) {

            System.out.println();
            System.out.println("Running: " + test);

            Process process = new ProcessBuilder(
                    javaExecutable,
                    "-cp",
                    "CampusAssist.jar",
                    "campusassist." + test
            ).inheritIO().start();

            int result = process.waitFor();

            if (result != 0) {
                System.err.println("FAILED: " + test);
                System.err.println("Passed before failure: "
                        + passed + "/" + tests.length);
                System.exit(result);
            }

            passed++;
            System.out.println("PASSED: " + test);
        }

        System.out.println();
        System.out.println("====================================");
        System.out.println("TEST EXECUTION SUMMARY");
        System.out.println("Total test programs: " + tests.length);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: 0");
        System.out.println("ALL TEST PROGRAMS PASSED");
        System.out.println("====================================");
    }
}
