package Del1MusikBiblotek;

public class Podcast extends MediaItem implements Playable {

    private String host;


    public Podcast(String title, String host, int durationSeconds){
        super(title, durationSeconds);
        this.host = host;
    }


    @Override
    public void play() {
        System.out.println("\uD83C\uDF99 Afspiller podcast: \"" + title + "\" med " + host +" (" + durationConverter() + ")");
    }

    @Override
    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public String getTitle() {
        return title;
    }
}
