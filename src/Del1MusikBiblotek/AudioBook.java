package Del1MusikBiblotek;

public class AudioBook extends MediaItem implements Playable{

    String author;

    public AudioBook(String title, String author, int duration) {
        super(title,duration);
        this.author = author;
    }

    @Override
    public void play() {
        System.out.println("\uD83D\uDCD6 Afspiller lydbog: \""+ title +"\" af "+ author +" (" + durationConverter() + ")");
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
