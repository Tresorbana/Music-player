import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class MusicPlayer {
    private Clip clip;
    private long pausePosition = 0;
    private boolean isPaused = false;
    private List<File> songs;
    private int currentIndex = -1;

    public MusicPlayer(List<File> songs) {
        this.songs = songs;
    }

    public void play(int index) {
        stop(); // stop if something is already playing
        try {
            File song = songs.get(index);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(song);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            currentIndex = index;
            isPaused = false;
            System.out.println("Playing: " + song.getName() + " ...");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error playing file: " + e.getMessage());
        }
    }

    public void pause() {
        if (clip != null && clip.isRunning()) {
            pausePosition = clip.getMicrosecondPosition();
            clip.stop();
            isPaused = true;
            System.out.println("Paused.");
        }
    }

    public void resume() {
        if (clip != null && isPaused) {
            clip.setMicrosecondPosition(pausePosition);
            clip.start();
            isPaused = false;
            System.out.println("Resumed.");
        }
    }

    public void next() {
        if (songs.isEmpty()) return;
        int nextIndex = (currentIndex + 1) % songs.size();
        play(nextIndex);
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
    }
}
