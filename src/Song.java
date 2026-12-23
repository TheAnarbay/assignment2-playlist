public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;

    private int plays = 0;
    private int likes = 0;

    public Song(String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }

        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        } else {
            this.artist = artist;
        }

        if (seconds < 1 || seconds > 3600) {
            this.seconds = 0;
        } else {
            this.seconds = seconds;
        }
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPlays() {
        return plays;
    }

    public int getLikes() {
        return likes;
    }

    public void play() {
        this.plays++;
    }

    public boolean like() {
        if (this.likes == this.plays) {
            return false;
        } else {
            this.likes++;
            return true;
        }
    }

    public double likeRate() {
        if (this.plays == 0) {
            return 0.0;
        } else {
            return (double) this.likes / this.plays;
        }
    }

    public String duration() {
        if (this.seconds == 0) {
            return "-:--";
        } else {
            int m = seconds / 60;
            int s = seconds % 60;
            return String.format("%d:%02d", m, s);
        }
    }

    @Override
    public String toString() {
        return this.title + ", " + this.artist.getName() + ", " + this.duration() + ", plays: " + this.plays + ", likes: " + this.likes;
    }
}