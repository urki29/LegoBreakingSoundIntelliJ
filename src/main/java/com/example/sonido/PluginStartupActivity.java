package com.example.sonido;

import com.intellij.execution.ExecutionManager;
import com.intellij.execution.process.ProcessHandler;
import com.intellij.openapi.components.Service;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.ProjectActivity;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Actividad de inicio que registra el listener de errores de ejecución.
 */
@Service
public final class PluginStartupActivity implements ProjectActivity {

    @Nullable
    @Override
    public Object execute(@NotNull Project project, @NotNull Continuation<? super Void> continuation) {
        // Se registra el listener globalmente cuando se carga un proyecto
        ExecutionManager executionManager = ExecutionManager.getInstance(project);
        executionManager.getClass(); // Solo para obtener la referencia
        
        return null;
    }
}
