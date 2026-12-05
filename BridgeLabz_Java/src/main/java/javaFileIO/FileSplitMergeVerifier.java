package javaFileIO;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
 * Problem 2: File Splitter and Merger with Integrity Check
 *
 * Large files are often split into smaller parts to upload or email them,
 * then joined back together on the other side.
 *
 * Write a program that:
 *  - Creates a binary file of about 5 MB filled with random bytes.
 *  - Splits it into parts of at most 1 MB each (file.bin.part1, part2, ...),
 *    using buffered byte streams and an 8 KB buffer.
 *  - Merges all the parts, in order, into a new file.
 *  - Calculates the SHA-256 checksum of the original and the merged file and
 *    prints whether they are identical.
 *  - Prints the number of parts and the size of each part.
 */
public class FileSplitMergeVerifier {

    private static final int BUFFER_SIZE = 8 * 1024;
    private static final long PART_SIZE_IN_BYTES = 1024 * 1024;

    // Creates a file of the given size filled with random bytes
    private static void createRandomBinaryFile(Path targetFile, long fileSizeInBytes) throws IOException {
        Random random = new Random(7);
        byte[] randomBytes = new byte[BUFFER_SIZE];
        long bytesRemaining = fileSizeInBytes;

        try (OutputStream fileStream = new BufferedOutputStream(Files.newOutputStream(targetFile))) {
            while (bytesRemaining > 0) {
                random.nextBytes(randomBytes);
                // The last write may be smaller than the buffer
                int bytesToWrite = (int) Math.min(randomBytes.length, bytesRemaining);
                fileStream.write(randomBytes, 0, bytesToWrite);
                bytesRemaining -= bytesToWrite;
            }
        }
    }

    // Splits the source file into parts and returns the list of part files
    private static List<Path> splitFile(Path sourceFile, long partSizeInBytes) throws IOException {
        List<Path> partFiles = new ArrayList<>();
        byte[] copyBuffer = new byte[BUFFER_SIZE];

        try (InputStream sourceStream = new BufferedInputStream(Files.newInputStream(sourceFile))) {
            int partNumber = 1;
            boolean reachedEndOfFile = false;

            while (!reachedEndOfFile) {
                Path partFile = sourceFile.resolveSibling(sourceFile.getFileName() + ".part" + partNumber);
                long bytesWrittenToPart = 0;

                try (OutputStream partStream = new BufferedOutputStream(Files.newOutputStream(partFile))) {
                    // Fill this part until it is full or the source runs out
                    while (bytesWrittenToPart < partSizeInBytes) {
                        int bytesToRead = (int) Math.min(copyBuffer.length, partSizeInBytes - bytesWrittenToPart);
                        int bytesRead = sourceStream.read(copyBuffer, 0, bytesToRead);
                        if (bytesRead == -1) {
                            reachedEndOfFile = true;
                            break;
                        }
                        partStream.write(copyBuffer, 0, bytesRead);
                        bytesWrittenToPart += bytesRead;
                    }
                }

                // An empty part appears when the size divides evenly; remove it
                if (bytesWrittenToPart == 0) {
                    Files.delete(partFile);
                } else {
                    partFiles.add(partFile);
                    partNumber++;
                }
            }
        }
        return partFiles;
    }

    // Joins all parts, in order, into one output file
    private static void mergeFiles(List<Path> partFiles, Path mergedFile) throws IOException {
        try (OutputStream mergedStream = new BufferedOutputStream(Files.newOutputStream(mergedFile))) {
            for (Path partFile : partFiles) {
                // Copies the entire part onto the end of the merged file
                Files.copy(partFile, mergedStream);
            }
        }
    }

    // Calculates the SHA-256 checksum of a file as a hex string
    private static String calculateSha256(Path file) throws IOException, NoSuchAlgorithmException {
        MessageDigest sha256Digest = MessageDigest.getInstance("SHA-256");
        byte[] readBuffer = new byte[BUFFER_SIZE];

        // Feed the file into the digest piece by piece
        try (InputStream fileStream = new BufferedInputStream(Files.newInputStream(file))) {
            int bytesRead;
            while ((bytesRead = fileStream.read(readBuffer)) != -1) {
                sha256Digest.update(readBuffer, 0, bytesRead);
            }
        }

        // Convert the raw hash bytes to a readable hex string
        StringBuilder hexChecksum = new StringBuilder();
        for (byte hashByte : sha256Digest.digest()) {
            hexChecksum.append(String.format("%02x", hashByte));
        }
        return hexChecksum.toString();
    }

    public static void main(String[] args) throws IOException, NoSuchAlgorithmException {
        Path workspaceFolder = Paths.get("fileio_workspace");
        Path originalFile = workspaceFolder.resolve("original.bin");
        Path mergedFile = workspaceFolder.resolve("merged.bin");

        Files.createDirectories(workspaceFolder);

        // 5 MB plus a few extra bytes, so the last part is smaller than the rest
        long originalFileSize = 5 * PART_SIZE_IN_BYTES + 12345;
        createRandomBinaryFile(originalFile, originalFileSize);
        System.out.println("Original file size: " + Files.size(originalFile) + " bytes");

        // Split and list the parts
        List<Path> partFiles = splitFile(originalFile, PART_SIZE_IN_BYTES);
        System.out.println("Created " + partFiles.size() + " parts:");
        for (Path partFile : partFiles) {
            System.out.println("  " + partFile.getFileName() + " -> " + Files.size(partFile) + " bytes");
        }

        // Merge them back together
        mergeFiles(partFiles, mergedFile);
        System.out.println("Merged file size: " + Files.size(mergedFile) + " bytes");

        // Compare checksums to prove nothing was lost or changed
        String originalChecksum = calculateSha256(originalFile);
        String mergedChecksum = calculateSha256(mergedFile);
        System.out.println("Original SHA-256: " + originalChecksum);
        System.out.println("Merged   SHA-256: " + mergedChecksum);
        System.out.println("Files identical: " + originalChecksum.equals(mergedChecksum));
    }
}