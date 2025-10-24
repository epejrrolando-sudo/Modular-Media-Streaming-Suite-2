package mediastream.decorators;

import mediastream.core.MediaDecorator;
import mediastream.core.MediaPlayer;

public class WatermarkDecorator extends MediaDecorator {
    public WatermarkDecorator(MediaPlayer wrapped) {
        super(wrapped);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("[WatermarkDecorator] Watermark added: Displaying company logo overlay.");
    }
}
