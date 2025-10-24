package mediastream.media;

public class LocalFileSource implements IMediaSource {
    private String filePath;

    public LocalFileSource(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void play() {
        System.out.println("[LocalFileSource] Playing local media file: " + filePath);
    }
}
