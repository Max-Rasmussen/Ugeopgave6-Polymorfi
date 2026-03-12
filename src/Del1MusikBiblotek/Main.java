package Del1MusikBiblotek;

public class Main {
  static void main() {

    MediaPlayer mediaPlayer = new MediaPlayer();

    //Tilføjer sange
    mediaPlayer.add(new Song("From the north to the south pole", "DANOISE", 249));
    mediaPlayer.add(new Song("Goodmorning Sunshine", "Quasimoto", 177));
    mediaPlayer.add(new Song("Home Again", "Park Lane", 285));
    mediaPlayer.add(new Song("LAUDER", "JID", 242));
    mediaPlayer.add(new Song("Tha Mobb", "Lil Wayne", 320));
    mediaPlayer.add(new Song("How to impress God", "Saba", 182));

    //Podcasts
    mediaPlayer.add(new Podcast("Videnskabeligt Udfordret #15", "Mark & Flemming", 7215));
    mediaPlayer.add(new Podcast("Misfits podcast #120", "Misfits", 4525));
    mediaPlayer.add(new Podcast("Lemonade Stand #12", "Atrioc & Douglas & Aimen", 4210));
    mediaPlayer.add(new Podcast("Joe Rogan experience #285", "Joe Roegan", 5215));
    mediaPlayer.add(new Podcast("Tyran #5", "Emil", 2816));
    mediaPlayer.add(new Podcast("Versus wolves #3", "Eyepatchwolf & Wollieversus", 3925));


    //Audiobooks
    mediaPlayer.add(new AudioBook("Mistborn 1", "Brandon Sandersson", 6215));
    mediaPlayer.add(new AudioBook("Lord of the rings 1", "Tolkien", 7215));
    mediaPlayer.add(new AudioBook("Percy Jackson", "Rick Riordan", 5150));
    mediaPlayer.add(new AudioBook("Bible", "Unknown", 12500));
    mediaPlayer.add(new AudioBook("Horus heresy", "Dan Abnett", 6650));
    mediaPlayer.add(new AudioBook("The Sunlit Man", "Brandon Sandersson", 5150));
    mediaPlayer.add(new AudioBook("The Sunlit Man", "Brandon Sandersson", 7210));

    mediaPlayer.playAll();
  }
}
