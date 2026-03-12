package Del1MusikBiblotek;

public abstract class MediaItem {
    String title;
    int durationSeconds;


    public MediaItem(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }


    public String toString(){
        return title + " : " + durationSeconds + "sec";
    }


    String durationConverter() {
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
    }
