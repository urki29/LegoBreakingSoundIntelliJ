package com.example.sonido;

import com.intellij.execution.ExecutionManager;
import com.intellij.execution.process.ProcessAdapter;
import com.intellij.execution.process.ProcessEvent;
import com.intellij.execution.process.ProcessHandler;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectManager;
import com.intellij.openapi.wm.ToolWindowManager;
import org.jetbrains.annotations.NotNull;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

/**
 * Listener que detecta errores en la ejecución y reproduce un sonido.
 */
public class ExecutionErrorListener extends ProcessAdapter {

    private static final String ERROR_SOUND_FILE = "/sounds/error.wav";

    @Override
    public void processTerminated(@NotNull ProcessEvent event) {
        ProcessHandler handler = event.getProcessHandler();
        int exitCode = event.getExitCode();

        // Si el código de salida es diferente de 0, significa que hubo un error
        if (exitCode != 0) {
            playErrorSound();
        }
    }
    
    /**
     * Reproduce el archivo de sonido de error.
     */
    private void playErrorSound() {
        try {
            // Intenta cargar el sonido desde resources
            URL soundUrl = getClass().getResource(ERROR_SOUND_FILE);
            
            if (soundUrl != null) {
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundUrl);
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.start();
            } else {
                // Si no encuentra el archivo, reproduce un sonido del sistema
                playSystemBeep();
            }
        } catch (Exception e) {
            // En caso de error, reproduce un beep del sistema
            playSystemBeep();
        }
    }

    /**
     * Reproduce un sonido de beep del sistema usando Toolkit.
     */
    private void playSystemBeep() {
        java.awt.Toolkit.getDefaultToolkit().beep();
    }
}
