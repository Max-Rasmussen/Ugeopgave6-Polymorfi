package Del1MusikBiblotek;

import java.util.ArrayList;

public class MediaPlayer {
    private ArrayList<Playable> playlist = new ArrayList<>();



    public void add(Playable item){
        playlist.add(item);
    }

    public void playAll(){
        System.out.println();
        System.out.println("=== Playlist ("+ playlist.size() +" elementer) ===");
        System.out.println();
        for(Playable item:playlist){
            item.play();
        }


        System.out.println("Samlet spilletid: " + durationConverter(getTotalDuration()));
    }

    private int getTotalDuration(){
        int totalDuration = 0;
        for(Playable item:playlist){
            totalDuration += item.getDurationSeconds();
        }
        return totalDuration;
    }

    String durationConverter(int durationSeconds) {
        int hours = durationSeconds/3600;
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        if(minutes >= 60){
            minutes = minutes%60;
        }

        if(hours <= 0) {
            if (seconds < 10) {
                return minutes + ":0" + seconds;
            } else {
                return minutes + ":" + seconds;
            }
        }else{
            if (minutes < 10) {
                if (seconds < 10) {
                    return hours + ":0" + minutes + ":0" + seconds;
                }
                return hours + ":0" + minutes + ":"+ seconds;
            }

        } if (seconds < 10) {
            return hours + ":" +minutes + ":0" + seconds;
        }
        return hours + ":" +minutes + ":" + seconds;
    }


    public void printPlaylist(){
        for(Playable item:playlist){
            System.out.println(item);
        }
    }
}
