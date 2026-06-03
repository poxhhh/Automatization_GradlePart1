package ua.pr3;

import org.gradle.api.Plugin;
import org.gradle.api.Project;

public class ReportPlugin implements Plugin<Project> {

    @Override
    public void apply(Project project) {
        project.getTasks().register("createReport", CreateReportTask.class);
        project.getTasks().register("deleteReport", DeleteReportTask.class);
    }
}