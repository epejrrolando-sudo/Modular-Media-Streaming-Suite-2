package mediastream.core;

import mediastream.media.IMediaRenderer;
import mediastream.media.IMediaSource;

public class MediaPlayer {
    protected IMediaSource source;
    protected IMediaRenderer renderer;

    public MediaPlayer(IMediaSource source, IMediaRenderer renderer) {
        this.source = source;
        this.renderer = renderer;
    }

    public void play() {
        System.out.println("\n🎬 Starting Media Playback...");
        source.play();
        renderer.render("Now Playing Video Stream");
    }
}
