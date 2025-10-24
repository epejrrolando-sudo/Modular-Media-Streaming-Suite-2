package mediastream.core;

public abstract class MediaDecorator extends MediaPlayer {
    protected MediaPlayer wrapped;

    public MediaDecorator(MediaPlayer wrapped) {
        super(wrapped.source, wrapped.renderer);
        this.wrapped = wrapped;
    }

    @Override
    public void play() {
        wrapped.play();
    }
}
