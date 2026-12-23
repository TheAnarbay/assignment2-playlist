public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Nurlan K", "rock", 2015);

        Song s1 = new Song("Samsa", a1, 185);
        Song s2 = new Song("Strikalo", a1, 210);
        Song s3 = new Song("Timur", a2, 240);
        Song s4 = new Song("Arctic Monkeys", a2, 175);

        Artist badArtist = new Artist("", null, 1800);
        Song badSong = new Song(" ", null, -5);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);

        Playlist p1 = new Playlist("Morning", 5);
        Playlist p2 = new Playlist("Run", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p2.add(s2);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();
        s1.like();
        s2.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Shared same object: " + (p1.get(1) == p2.get(0)));
        System.out.println("Shared plays: p1=" + p1.get(1).getPlays() + ", p2=" + p2.get(0).getPlays());

        p1.moveUp(2);
        System.out.println("Most played: " + p1.mostPlayed());
        System.out.println("Removed: " + p1.remove(0));
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0] + ", p1.get(0): " + p1.get(0));
    }
}