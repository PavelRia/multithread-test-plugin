package ru.pavelriazanov.gradle;

import org.gradle.api.Project;
import org.gradle.api.tasks.testing.Test;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;

class MultithreadTestPluginTest {

    private Project project;

    private Test testTask;

    @BeforeEach
    void setUp() {
        project = ProjectBuilder.builder().build();
        project.getPlugins().apply("java");
        project.getPlugins().apply("ru.pavelriazanov.multithread-test");
        testTask = (Test) project.getTasks().getByName("test");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Настраивает maxParallelForks равным количеству процессоров")
    void shouldConfigureMaxParallelForks() {
        assertThat(testTask.getMaxParallelForks())
            .isEqualTo(Runtime.getRuntime().availableProcessors());
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Включает параллельное выполнение JUnit")
    void shouldEnableJUnitParallelExecution() {
        String parallelEnabled = (String) testTask.getSystemProperties()
            .get("junit.jupiter.execution.parallel.enabled");

        assertThat(parallelEnabled).isEqualTo("true");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Устанавливает concurrent режим по умолчанию")
    void shouldSetConcurrentModeAsDefault() {
        String modeDefault = (String) testTask.getSystemProperties()
            .get("junit.jupiter.execution.parallel.mode.default");

        assertThat(modeDefault).isEqualTo("concurrent");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Использует динамическую стратегию параллелизации")
    void shouldUseDynamicStrategy() {
        String strategy = (String) testTask.getSystemProperties()
            .get("junit.jupiter.execution.parallel.config.strategy");

        assertThat(strategy).isEqualTo("dynamic");
    }

}
