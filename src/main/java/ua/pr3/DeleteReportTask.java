package ua.pr3;

import org.gradle.api.DefaultTask;
import org.gradle.api.tasks.TaskAction;

import java.io.File;

public class DeleteReportTask extends DefaultTask {

    @TaskAction
    public void deleteReport() {
        File fileReport = getProject().file("report.txt");
        if (fileReport.exists()) {
            fileReport.delete();
            System.out.println("Report deleted successfully.");
        } else {
            System.out.println("The file doesn't exist");
        }
    }
}