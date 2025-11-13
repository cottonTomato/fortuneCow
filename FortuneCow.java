import java.io.*;

public class FortuneCow {
    public static void main(String[] args) {
        try {
            // Run the command: fortune | cowsay
            ProcessBuilder pb = new ProcessBuilder("bash", "-c", "fortune | cowsay");
            pb.redirectErrorStream(true);
            Process process = pb.start();

            // Read the output
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

            // Wait for the process to end
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                System.err.println("fortune or cowsay exited with code " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("Error running fortune or cowsay: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

