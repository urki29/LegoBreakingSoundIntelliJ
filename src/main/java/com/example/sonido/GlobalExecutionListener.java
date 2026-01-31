package com.example.sonido;

import com.intellij.execution.ExecutionListener;
import com.intellij.execution.ExecutionManager;
import com.intellij.execution.process.ProcessHandler;
import com.intellij.execution.runners.ExecutionEnvironment;
import com.intellij.openapi.diagnostic.Logger;
import org.jetbrains.annotations.NotNull;

/**
 * Listener global que se ejecuta cuando inicia/termina una ejecución.
 */
public final class GlobalExecutionListener implements ExecutionListener {
    private static final Logger LOG = Logger.getInstance(GlobalExecutionListener.class);

    @Override
    public void processStarted(@NotNull String executorId, @NotNull ExecutionEnvironment env, @NotNull ProcessHandler handler) {
        LOG.info("Ejecución iniciada: " + executorId);
        // Agregar listener al proceso
        handler.addProcessListener(new ExecutionErrorListener());
    }

    @Override
    public void processTerminated(@NotNull String executorId, @NotNull ExecutionEnvironment env, 
                                 @NotNull ProcessHandler handler, int exitCode) {
        LOG.info("Ejecución terminada con código: " + exitCode);
        
        // Si hay error (código diferente de 0), reproducir sonido
        if (exitCode != 0) {
            SoundPlayer.playErrorSound();
        }
    }
}
