package TugasBuPasha.penjara;

public class PrisonTest {
    public static void main(String[] args) {
        int x;
        int y;

        x = 1;
        y = 2;

        Prisoner bubba = new Prisoner();
        Prisoner twitch = new Prisoner();

        System.out.println(bubba);
        System.out.println(twitch);
        bubba = twitch;
        bubba.name = "Bubba";
        twitch.name = "Twitch";

        System.out.println(x);
        System.out.println(x = y);

        System.out.println(bubba.name);
        System.out.println(bubba == twitch);

        String s1 = new String("Test");
        String s2 = new String("Test");

        String s3 = "Test";
        String s4 = "Test";
        s1 = "Different";
    }
}
