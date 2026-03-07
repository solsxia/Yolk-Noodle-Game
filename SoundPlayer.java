import javax.sound.sampled.*;
import java.io.*;

public class SoundPlayer {

    /**
     * Plays a sound from resources and loops it for the specified duration in seconds.
     *
     * @param resourcePath The path inside resources, e.g., "sound/music.wav"
     * @param durationSec  Duration to loop in seconds; if <=0, loop indefinitely
     */
    public static void playSound(String resourcePath, int durationSec) {
        new Thread(() -> {
            try {
                while (true) { // Infinite loop until interrupted
                    try (InputStream audioSrc =
                                 SoundPlayer.class.getResourceAsStream("/" + resourcePath)) {

                        if (audioSrc == null) {
                            System.err.println("Sound resource not found: " + resourcePath);
                            return;
                        }

                        try (AudioInputStream audioStream =
                                     AudioSystem.getAudioInputStream(new BufferedInputStream(audioSrc))) {

                            Clip clip = AudioSystem.getClip();
                            clip.open(audioStream);

                            // Play the clip once (not looped)
                            clip.start();

                            // Let it play for the specified duration
                            Thread.sleep(durationSec * 1000L);

                            // Stop and close the current clip
                            clip.stop();
                            clip.close();

                            // The while loop will restart it from the beginning
                        }
                    } catch (InterruptedException e) {
                        // Thread interrupted, exit the loop
                        break;
                    } catch (Exception e) {
                        System.err.println("Failed to play sound: " + resourcePath);
                        e.printStackTrace();
                        break;
                    }
                }
            } catch (Exception e) {
                System.err.println("Failed to initialize sound player");
            }
        }).start();
    }
    public static void playOnce(String resourcePath) {
        new Thread(() -> {
            try (InputStream audioSrc =
                         SoundPlayer.class.getResourceAsStream("/" + resourcePath)) {

                if (audioSrc == null) {
                    System.err.println("Sound resource not found: " + resourcePath);
                    return;
                }

                AudioInputStream audioStream =
                        AudioSystem.getAudioInputStream(
                                new BufferedInputStream(audioSrc)
                        );

                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();

                // Auto-close when finished
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });

            } catch (Exception e) {
                System.err.println("Failed to play sound once: " + resourcePath);
            }
        }).start();
    }
}
