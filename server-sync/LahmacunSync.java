import java.nio.file.Path;

public class LahmacunSync {
    static final String PACK = "https://raw.githubusercontent.com/ardacpp/lahmacun-pack/main/pack.toml";

    public static void premain(String args) throws Exception {
        String pack = args == null || args.isBlank() ? PACK : args;
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        System.out.println("[Sync] " + pack);
        int exit = new ProcessBuilder(java, "-Xmx256m", "-jar", "packwiz-installer-bootstrap.jar",
                "--bootstrap-no-update", "-g", "-s", "server", pack)
                .redirectErrorStream(true)
                .redirectOutput(ProcessBuilder.Redirect.INHERIT)
                .start()
                .waitFor();
        if (exit != 0) {
            System.err.println("[Sync] Failed (exit " + exit + "), server not started");
            System.exit(1);
        }
        System.out.println("[Sync] Done");
    }
}
