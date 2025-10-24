package mediastream.playlist;

import java.util.ArrayList;
import java.util.List;

import mediastream.media.IMediaSource;

public class Playlist implements IMediaSource {
    private List<IMediaSource> items = new ArrayList<>();

    public void add(IMediaSource item) {
        items.add(item);
    }

    public void remove(IMediaSource item) {
        items.remove(item);
    }

    @Override
    public void play() {
        System.out.println("[Playlist] Playing " + items.size() + " items in playlist...");
        for (IMediaSource item : items) {
            item.play();
        }
    }
}
