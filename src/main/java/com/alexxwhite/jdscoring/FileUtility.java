package com.alexxwhite.jdscoring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


/**
 * location
 * salary
 *
 * graph: horiz - score, vert - salary, size - same
 *
 */
@Component
public class FileUtility {

    final Path tempPath = Paths.get("c:\\temp\\ab81_and_dev\\");
    final Path allEmlPath = Paths.get("c:\\temp\\all_eml_files\\");
    final Path allEmlArchive = Paths.get("c:\\temp\\all_eml_arhive\\");

    public boolean deleteIfInArchive(Path sourceFile,
                                     Path archiveDir,
                                     String newFileName) {

        Path archiveFile = archiveDir.resolve(newFileName);
        try {
            if (Files.exists(archiveFile)) {
                Files.delete(sourceFile);
                System.out.println("Original file deleted successfully, because found in archive.");
                return true;
            }
        } catch (IOException e) {
            System.err.println("I/O Error occurred: " + e.getMessage());
        }
        return false;
    }

    public void copyAndDelete(Path sourceFile,
                              Path destinationDir,
                              String newFileName) {

        Path destinationFile = destinationDir.resolve(newFileName);
        try {
            // Copy the file to the new directory with the new name
            Files.copy(sourceFile, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied successfully.");

            // Delete the original file
            Files.delete(sourceFile);
            System.out.println("Original file deleted successfully.");
        } catch (IOException e) {
            System.err.println("I/O Error occurred: " + e.getMessage());
        }
    }

    public void moveToArchive(String uuid) {

        Path destinationFile = allEmlArchive.resolve(uuid + ".eml");
        Path sourceFile = allEmlPath.resolve(uuid + ".eml");
        try {
            // Copy the file to the new directory with the new name
            Files.copy(sourceFile, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied successfully.");

            // Delete the original file
            Files.delete(sourceFile);
            System.out.println("Original file deleted successfully.");
        } catch (IOException e) {
            System.err.println("I/O Error occurred: " + e.getMessage());
        }
    }

}
