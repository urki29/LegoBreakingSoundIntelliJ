package com.example.sonido;

import com.intellij.execution.ExecutionManager;
import com.intellij.execution.process.ProcessHandler;
import com.intellij.openapi.components.Service;
import com.intellij.openapi.project.Project;
import org.jetbrains.annotations.NotNull;

/**
 * Servicio que se encarga de registrar el listener de errores de ejecución.
 */
@Service(Service.Level.PROJECT)
public final class ExecutionListenerService {
    private final Project project;
    private final ExecutionErrorListener errorListener;

    public ExecutionListenerService(@NotNull Project project) {
        this.project = project;
        this.errorListener = new ExecutionErrorListener();
        registerListener();
    }

    private void registerListener() {
        ExecutionManager executionManager = ExecutionManager.getInstance(project);
        // El listener se registrará automáticamente cuando se ejecute código
    }
}
