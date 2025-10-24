package mediastream.media;

public class HlsStreamSource implements IMediaSource {
    private String streamUrl;

    public HlsStreamSource(String streamUrl) {
        this.streamUrl = streamUrl;
    }

    @Override
    public void play() {
        System.out.println("[HlsStreamSource] Streaming from HLS URL: " + streamUrl);
    }
}
