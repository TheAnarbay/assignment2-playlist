public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        if (name == null || name.isBlank()) {
            this.name = "Unknown artist";
        } else {
            this.name = name;
        }

        if (genre == null || genre.isBlank()) {
            this.genre = "other";
        } else {
            this.genre = genre;
        }

        if (debutYear < 1900 || debutYear > 2026) {
            this.debutYear = 0;
        } else {
            this.debutYear = debutYear;
        }
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDebutYear() {
        return debutYear;
    }

    public boolean isActiveIn(int year) {
        return this.debutYear != 0 && year >= this.debutYear;
    }

    @Override
    public String toString() {
        if (this.debutYear != 0) {
            return this.name + " (" + this.genre + ", since " + this.debutYear + ")";
        } else {
            return this.name + " (" + this.genre + ")";
        }
    }


}