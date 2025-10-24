package mediastream.media;

public class RemoteApiSource implements IMediaSource {
    private String apiEndpoint;

    public RemoteApiSource(String apiEndpoint) {
        this.apiEndpoint = apiEndpoint;
    }

    @Override
    public void play() {
        System.out.println("[RemoteApiSource] Fetching remote media from API endpoint: " + apiEndpoint);
    }
}
