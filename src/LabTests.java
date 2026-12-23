public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru", "pop", 2018);
        check("normal: artist",
                a.getName().equals("Aru") && a.getGenre().equals("pop")
                        && a.getDebutYear() == 2018 && a.isActiveIn(2020));

        Song s1 = new Song("Sky", a, 185);
        s1.play();
        s1.play();
        boolean liked = s1.like();
        check("normal: song play and like",
                liked && s1.getPlays() == 2 && s1.getLikes() == 1
                        && s1.likeRate() == 0.5 && s1.duration().equals("3:05"));

        Song s2 = new Song("Echo", a, 120);
        Playlist p = new Playlist("Mix", 5);
        p.add(s1);
        p.add(s2);
        boolean moved = p.moveUp(1);
        Song removed = p.remove(0);
        check("normal: playlist add moveUp remove",
                moved && removed == s2 && p.getCount() == 1
                        && p.get(0) == s1 && p.totalSeconds() == 185);

        Artist oldA = new Artist("Old", "jazz", 1900);
        check("boundary: artist year 1900",
                oldA.getDebutYear() == 1900 && oldA.isActiveIn(1900) && !oldA.isActiveIn(1899));

        Song shortS = new Song("Tap", a, 1);
        shortS.play();
        boolean l1 = shortS.like();
        boolean l2 = shortS.like();
        check("boundary: song seconds 1 and like limit",
                shortS.getSeconds() == 1 && shortS.duration().equals("0:01") && l1 && !l2);

        Playlist tiny = new Playlist("Tiny", 0);
        tiny.add(s1);
        boolean full = !tiny.add(s2);
        check("boundary: playlist capacity 0",
                tiny.getCapacity() == 1 && full);

        Artist badA = new Artist(" ", null, 1899);
        check("invalid: artist defaults",
                badA.getName().equals("Unknown artist") && badA.getGenre().equals("other")
                        && badA.getDebutYear() == 0 && !badA.isActiveIn(2020));

        Song badS = new Song("", null, 0);
        check("invalid: song defaults",
                badS.getTitle().equals("Untitled") && badS.getArtist().getName().equals("Unknown artist")
                        && badS.duration().equals("-:--") && badS.likeRate() == 0.0);

        Playlist badP = new Playlist("", 3);
        boolean rNull = !badP.add(null);
        badP.add(s1);
        boolean rDup = !badP.add(s1);
        check("invalid: playlist null duplicate and bad index",
                badP.getName().equals("New playlist") && rNull && rDup
                        && badP.get(-1) == null && badP.remove(5) == null && !badP.moveUp(0));

        Song[] copy = p.getSongs();
        copy[0] = null;
        check("copy: getSongs returns copy",
                copy.length == 1 && copy[0] == null && p.get(0) == s1);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}