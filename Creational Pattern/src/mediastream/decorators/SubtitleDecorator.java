package mediastream.decorators;

import mediastream.core.MediaDecorator;
import mediastream.core.MediaPlayer;

public class SubtitleDecorator extends MediaDecorator {
    public SubtitleDecorator(MediaPlayer wrapped) {
        super(wrapped);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("[SubtitleDecorator] Subtitles enabled: Displaying subtitles for video.");
    }
}
