package Del1MusikBiblotek;

public class Song extends MediaItem implements Playable{
    private String artist;


    public Song(String title, String artist, int durationSeconds) {
        super(title, durationSeconds);
        this.artist = artist;
    }





    @Override
    public void play() {
        System.out.println("♪ Afspiller: \"" + title + "\" af "+ artist + " (" + durationConverter() +")");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int getDurationSeconds() {
        return durationSeconds;
    }
}
