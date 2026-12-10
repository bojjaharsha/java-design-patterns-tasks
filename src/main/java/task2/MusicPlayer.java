package task2;

import java.util.ArrayList;
import java.util.List;

public class MusicPlayer implements Player {

    private enum State {
        STOPPED, PLAYING, PAUSED
    }

    private final List<String> tracks;
    private int currentTrackIndex = 0;
    private State state = State.STOPPED;
    private boolean repeat = false;

    public MusicPlayer(List<String> tracks) {
        if (tracks == null || tracks.isEmpty()) {
            throw new IllegalArgumentException("Track list cannot be null or empty.");
        }
        this.tracks = new ArrayList<>(tracks);
    }

    @Override
    public void playOrPause() {
        if (state == State.PLAYING) {
            state = State.PAUSED;
            System.out.println("Paused: " + getCurrentTrack());
        } else {
            state = State.PLAYING;
            System.out.println("Playing: " + getCurrentTrack());
        }
    }

    @Override
    public void stop() {
        if (state == State.STOPPED) {
            System.out.println("Already stopped");
        } else {
            state = State.STOPPED;
            System.out.println("Stopping: " + getCurrentTrack());
        }
    }

    @Override
    public void next() {
        if (currentTrackIndex < tracks.size() - 1) {
            currentTrackIndex++;
            state = State.PLAYING;
            System.out.println("Playing next track: " + getCurrentTrack());
        } else if (repeat) {
            currentTrackIndex = 0;
            state = State.PLAYING;
            System.out.println("Replaying first track: " + getCurrentTrack());
        } else {
            System.out.println("Already on the last track");
        }
    }

    @Override
    public void previous() {
        if (currentTrackIndex > 0) {
            currentTrackIndex--;
            state = State.PLAYING;
            System.out.println("Playing previous track: " + getCurrentTrack());
        } else {
            System.out.println("Already on the first track");
        }
    }

    @Override
    public void repeatOnOrOff() {
        repeat = !repeat;
        if (repeat) {
            System.out.println("Repeat on");
        } else {
            System.out.println("Repeat off");
        }
    }

    public String getCurrentTrack() {
        return tracks.get(currentTrackIndex);
    }
}