package task2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MusicPlayerTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;
    private MusicPlayer player;

    @BeforeEach
    void setUp() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        player = new MusicPlayer(List.of("Song 1", "Song 2", "Song 3"));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private String getOutputAndReset() {
        String text = output.toString().trim();
        output.reset();
        return text;
    }

    @Test
    void constructorRejectsEmptyOrNullTracks() {
        assertThrows(IllegalArgumentException.class, () -> new MusicPlayer(null));
        assertThrows(IllegalArgumentException.class, () -> new MusicPlayer(List.of()));
    }

    @Test
    void playPauseAndResume() {
        player.playOrPause();
        assertEquals("Playing: Song 1", getOutputAndReset());

        player.playOrPause();
        assertEquals("Paused: Song 1", getOutputAndReset());

        player.playOrPause();
        assertEquals("Playing: Song 1", getOutputAndReset());
    }

    @Test
    void stopWhenPlayingAndWhenAlreadyStopped() {
        player.stop();
        assertEquals("Already stopped", getOutputAndReset());

        player.playOrPause();
        getOutputAndReset();

        player.stop();
        assertEquals("Stopping: Song 1", getOutputAndReset());

        player.stop();
        assertEquals("Already stopped", getOutputAndReset());
    }

    @Test
    void nextWithoutRepeat() {
        player.next();
        assertEquals("Playing next track: Song 2", getOutputAndReset());

        player.next();
        assertEquals("Playing next track: Song 3", getOutputAndReset());

        player.next();
        assertEquals("Already on the last track", getOutputAndReset());
    }

    @Test
    void nextWithRepeat() {
        player.next();
        player.next();
        getOutputAndReset(); 

        player.repeatOnOrOff();
        assertEquals("Repeat on", getOutputAndReset());

        player.next();
        assertEquals("Replaying first track: Song 1", getOutputAndReset());

        player.repeatOnOrOff();
        assertEquals("Repeat off", getOutputAndReset());
    }

    @Test
    void previousTrack() {
        player.previous();
        assertEquals("Already on the first track", getOutputAndReset());

        player.next();
        getOutputAndReset(); 

        player.previous();
        assertEquals("Playing previous track: Song 1", getOutputAndReset());
    }
}