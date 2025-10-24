package mediastream.core;

import mediastream.media.IMediaRenderer;

public class SoftwareRenderer implements IMediaRenderer {
    @Override
    public void render(String video) {
        System.out.println("[SoftwareRenderer] Rendering video using CPU software decoding: " + video);
    }
}
