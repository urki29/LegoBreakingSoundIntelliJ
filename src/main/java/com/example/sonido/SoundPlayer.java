package com.example.sonido;

import com.intellij.openapi.diagnostic.Logger;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

/**
 * Clase utilitaria para reproducir sonidos de error.
 */
public final class SoundPlayer {
    private static final Logger LOG = Logger.getInstance(SoundPlayer.class);
    private static final String ERROR_SOUND_FILE = "/sounds/error.wav";

    private SoundPlayer() {
    }

    /**
     * Reproduce el sonido de error.
     */
    public static void playErrorSound() {
        new Thread(() -> {
            try {
                playSound();
            } catch (Exception e) {
                LOG.warn("Error al reproducir sonido: " + e.getMessage());
                playSystemBeep();
            }
        }).start();
    }

    private static void playSound() throws Exception {
        URL soundUrl = SoundPlayer.class.getResource(ERROR_SOUND_FILE);

        if (soundUrl != null) {
            try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(soundUrl)) {
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.start();
                
                // Esperar a que termine de reproducir
                Thread.sleep(clip.getMicrosecondLength() / 1000);
            }
        } else {
            // Si no encuentra el archivo, reproducir beep del sistema
            playSystemBeep();
        }
    }

    /**
     * Reproduce un beep del sistema.
     */
    private static void playSystemBeep() {
        java.awt.Toolkit.getDefaultToolkit().beep();
    }
}
