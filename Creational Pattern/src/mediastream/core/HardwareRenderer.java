package mediastream.core;

import mediastream.media.IMediaRenderer;

public class HardwareRenderer implements IMediaRenderer {
    @Override
    public void render(String video) {
        System.out.println("[HardwareRenderer] Rendering video using GPU acceleration: " + video);
    }
}
