package ru.pavelriazanov.gradle;

import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.tasks.testing.Test;

public class MultithreadTestPlugin implements Plugin<Project> {

    @Override
    public void apply(Project project) {
        project.getTasks().withType(Test.class).configureEach(test -> {
            test.useJUnitPlatform();

            test.setMaxParallelForks(Runtime.getRuntime().availableProcessors());

            test.systemProperty("junit.jupiter.execution.parallel.enabled", "true");
            test.systemProperty("junit.jupiter.execution.parallel.mode.default", "concurrent");
            test.systemProperty("junit.jupiter.execution.parallel.config.strategy", "dynamic");

        });
    }

}
