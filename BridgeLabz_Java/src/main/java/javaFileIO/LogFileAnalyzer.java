package javaFileIO;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/*
 * Problem 1: Server Log File Analyzer
 *
 * A web server writes one line per event in this format:
 *     2026-12-05 14:03:27 ERROR [PaymentService] Connection timed out
 *
 * Write a program that:
 *  - Generates a sample log file with 5000 lines; every 500th line is corrupted.
 *  - Reads the log line by line with a BufferedReader (never loading the whole
 *    file into memory) and validates each line with a regular expression.
 *  - Counts lines per log level (INFO, WARN, ERROR) and skips corrupted lines,
 *    counting how many were skipped.
 *  - Counts ERROR lines per service and finds the 3 most frequent error messages.
 *  - Writes a summary report to a new file with a BufferedWriter and prints it.
 */
public class LogFileAnalyzer {

    // date, time, level, [service], message
    private static final Pattern LOG_LINE_PATTERN =
            Pattern.compile("^(\\d{4}-\\d{2}-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) (INFO|WARN|ERROR) \\[(\\w+)\\] (.+)$");

    // Creates a sample log file with some deliberately broken lines
    private static void createSampleLog(Path logFilePath, int totalLines) throws IOException {
        String[] logLevels = {"INFO", "INFO", "INFO", "WARN", "ERROR"};
        String[] serviceNames = {"AuthService", "PaymentService", "OrderService", "InventoryService"};
        String[] errorMessages = {"Connection timed out", "Null response from server",
                "Disk quota exceeded", "Invalid session token"};

        // Fixed seed so the output is the same on every run
        Random random = new Random(42);

        try (BufferedWriter logWriter = Files.newBufferedWriter(logFilePath, StandardCharsets.UTF_8)) {
            for (int lineNumber = 1; lineNumber <= totalLines; lineNumber++) {
                // Every 500th line is corrupted on purpose
                if (lineNumber % 500 == 0) {
                    logWriter.write("### corrupted entry ###");
                    logWriter.newLine();
                    continue;
                }

                String logLevel = logLevels[random.nextInt(logLevels.length)];
                String serviceName = serviceNames[random.nextInt(serviceNames.length)];
                String logMessage = logLevel.equals("ERROR")
                        ? errorMessages[random.nextInt(errorMessages.length)]
                        : "Request processed";
                String timestamp = String.format("2026-12-05 %02d:%02d:%02d",
                        random.nextInt(24), random.nextInt(60), random.nextInt(60));

                logWriter.write(timestamp + " " + logLevel + " [" + serviceName + "] " + logMessage);
                logWriter.newLine();
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path workspaceFolder = Paths.get("fileio_workspace");
        Path logFilePath = workspaceFolder.resolve("server.log");
        Path reportFilePath = workspaceFolder.resolve("log_report.txt");

        // Make sure the folder exists, then create the sample log
        Files.createDirectories(workspaceFolder);
        createSampleLog(logFilePath, 5000);

        Map<String, Integer> lineCountByLevel = new TreeMap<>();
        Map<String, Integer> errorCountByService = new TreeMap<>();
        Map<String, Integer> errorCountByMessage = new HashMap<>();
        int corruptedLineCount = 0;

        // Read the log one line at a time
        try (BufferedReader logReader = Files.newBufferedReader(logFilePath, StandardCharsets.UTF_8)) {
            String logLine;
            while ((logLine = logReader.readLine()) != null) {
                Matcher lineMatcher = LOG_LINE_PATTERN.matcher(logLine);

                // Skip lines that do not match the expected format
                if (!lineMatcher.matches()) {
                    corruptedLineCount++;
                    continue;
                }

                String logLevel = lineMatcher.group(3);
                String serviceName = lineMatcher.group(4);
                String logMessage = lineMatcher.group(5);

                // merge() adds 1 to the existing count, or starts at 1
                lineCountByLevel.merge(logLevel, 1, Integer::sum);

                // Extra statistics only for errors
                if ("ERROR".equals(logLevel)) {
                    errorCountByService.merge(serviceName, 1, Integer::sum);
                    errorCountByMessage.merge(logMessage, 1, Integer::sum);
                }
            }
        }

        // Sort error messages by count, highest first, and keep the top 3
        List<Map.Entry<String, Integer>> topErrorMessages = errorCountByMessage.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toList());

        // Write the summary report
        try (BufferedWriter reportWriter = Files.newBufferedWriter(reportFilePath, StandardCharsets.UTF_8)) {
            reportWriter.write("===== LOG ANALYSIS REPORT =====");
            reportWriter.newLine();

            reportWriter.write("Corrupted lines skipped: " + corruptedLineCount);
            reportWriter.newLine();

            reportWriter.write("--- Lines per level ---");
            reportWriter.newLine();
            for (Map.Entry<String, Integer> levelEntry : lineCountByLevel.entrySet()) {
                reportWriter.write(levelEntry.getKey() + ": " + levelEntry.getValue());
                reportWriter.newLine();
            }

            reportWriter.write("--- Errors per service ---");
            reportWriter.newLine();
            for (Map.Entry<String, Integer> serviceEntry : errorCountByService.entrySet()) {
                reportWriter.write(serviceEntry.getKey() + ": " + serviceEntry.getValue());
                reportWriter.newLine();
            }

            reportWriter.write("--- Top 3 error messages ---");
            reportWriter.newLine();
            int rank = 1;
            for (Map.Entry<String, Integer> messageEntry : topErrorMessages) {
                reportWriter.write(rank + ". " + messageEntry.getKey() + " (" + messageEntry.getValue() + " times)");
                reportWriter.newLine();
                rank++;
            }
        }

        // Print the report file back to the console
        System.out.println("Report written to: " + reportFilePath.toAbsolutePath());
        Files.readAllLines(reportFilePath, StandardCharsets.UTF_8).forEach(System.out::println);
    }
}