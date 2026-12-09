//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 4
public class Song {
    private String title;
    private String artist;
    private String album;
    private int duration;

    public Song(String artist,String title,  String album, int duration) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Song : " + "\nTitle : " + title + "\nArtist : " + artist + "\nAlbum : " + album + "\nDuration : " + duration + '\n';
    }

    
    
    
}