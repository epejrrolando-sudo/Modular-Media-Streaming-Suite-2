package mediastream.proxy;

import java.util.HashMap;
import java.util.Map;

import mediastream.media.IMediaSource;
import mediastream.media.RemoteApiSource;

public class CachedRemoteSource implements IMediaSource {
    private RemoteApiSource realSource;
    private String apiEndpoint;
    private static Map<String, String> cache = new HashMap<>();

    public CachedRemoteSource(String apiEndpoint) {
        this.apiEndpoint = apiEndpoint;
        this.realSource = new RemoteApiSource(apiEndpoint);
    }

    @Override
    public void play() {
        if (cache.containsKey(apiEndpoint)) {
            System.out.println("[CachedRemoteSource] Loaded from cache: " + apiEndpoint);
        } else {
            System.out.println("[CachedRemoteSource] No cache found. Fetching stream...");
            realSource.play();
            cache.put(apiEndpoint, "Cached data for " + apiEndpoint);
            System.out.println("[CachedRemoteSource] Stream cached successfully.");
        }
    }
}
