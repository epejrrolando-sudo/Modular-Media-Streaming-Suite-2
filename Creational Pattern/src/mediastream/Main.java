package mediastream;

import mediastream.core.HardwareRenderer;
import mediastream.core.MediaPlayer;
import mediastream.core.SoftwareRenderer;
import mediastream.decorators.EqualizerDecorator;
import mediastream.decorators.SubtitleDecorator;
import mediastream.decorators.WatermarkDecorator;
import mediastream.media.HlsStreamSource;
import mediastream.media.IMediaSource;
import mediastream.media.LocalFileSource;
import mediastream.playlist.Playlist;
import mediastream.proxy.CachedRemoteSource;

public class Main {
    public static void main(String[] args) {
        // STEP 1: Create individual media sources
        IMediaSource localFile = new LocalFileSource("C:/Media/movies/Inception.mp4");
        IMediaSource hlsStream = new HlsStreamSource("https://media-streaming-server.com/live/channel1.m3u8");
        IMediaSource remoteApi = new CachedRemoteSource("https://api.streamingservice.com/content/episode5");

        // STEP 2: Build a playlist (Composite pattern)
        Playlist myPlaylist = new Playlist();
        myPlaylist.add(localFile);
        myPlaylist.add(hlsStream);
        myPlaylist.add(remoteApi);

        // STEP 3: Use a software renderer initially
        MediaPlayer basePlayer = new MediaPlayer(myPlaylist, new SoftwareRenderer());

        // STEP 4: Dynamically add feature decorators
        MediaPlayer decoratedPlayer = new SubtitleDecorator(
                                        new EqualizerDecorator(
                                        new WatermarkDecorator(basePlayer)));

        // STEP 5: Play decorated player
        decoratedPlayer.play();

        // STEP 6: Switch to hardware renderer (Bridge pattern)
        System.out.println("\n🔄 Switching Renderer to Hardware...");
        MediaPlayer hardwarePlayer = new MediaPlayer(myPlaylist, new HardwareRenderer());
        hardwarePlayer.play();
    }
}
