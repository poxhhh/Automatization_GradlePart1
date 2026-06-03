package ua.pr3;

import org.gradle.api.DefaultTask;
import org.gradle.api.tasks.TaskAction;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateReportTask extends DefaultTask {

    @TaskAction
    public void createReport() {
        File file = getProject().file("src/main/resources/text.txt");
        if (file.exists()) {
            String projectName = getProject().getName();
            String fileName = file.getName();
            long fileSize = file.length();

            File fileReport = getProject().file("report.txt");
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileReport))) {
                writer.write("Project Name: " + projectName);
                writer.newLine();
                writer.write("File Name: " + fileName);
                writer.newLine();
                writer.write("File Size: " + fileSize + " bytes");
                writer.newLine();
                System.out.println("Report created successfully.");
            } catch (IOException e) {
                throw new RuntimeException("Error writing report: " + e.getMessage(), e);
            }
        } else {
            System.out.println("The file doesn't exist");
        }
    }
}