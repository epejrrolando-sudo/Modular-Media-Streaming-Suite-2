package mediastream.decorators;

import mediastream.core.MediaDecorator;
import mediastream.core.MediaPlayer;

public class EqualizerDecorator extends MediaDecorator {
    public EqualizerDecorator(MediaPlayer wrapped) {
        super(wrapped);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("[EqualizerDecorator] Audio Equalizer active: Adjusting sound balance and bass.");
    }
}
