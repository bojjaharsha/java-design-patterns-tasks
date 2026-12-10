package task2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Player player = new MusicPlayer(List.of("Song A", "Song B", "Song C"));

        player.stop();          // Already stopped
        player.playOrPause();   // Playing: Song A
        player.playOrPause();   // Paused: Song A
        player.playOrPause();   // Playing: Song A
        player.next();          // Playing next track: Song B
        player.next();          // Playing next track: Song C
        player.next();          // Already on the last track
        player.repeatOnOrOff(); // Repeat on
        player.next();          // Replaying first track: Song A
        player.previous();      // Already on the first track
        player.next();          // Playing next track: Song B
        player.previous();      // Playing previous track: Song A
        player.stop();          // Stopping: Song A
        player.stop();          // Already stopped
        player.repeatOnOrOff(); // Repeat off
    }
}