public class OOPSBannerApp {

    public static void main(String[] args) {

        // Declare and initialize banner lines in single statement
        String[] lines = {
            String.join(" ", " *** ", " *** ", " **** ", " **** "),
            String.join(" ", "*   *", "*   *", "*   *", "*    "),
            String.join(" ", "*   *", "*   *", "**** ", "**** "),
            String.join(" ", "*   *", "*   *", "*    ", "    *"),
            String.join(" ", "*   *", "*   *", "*    ", "    *"),
            String.join(" ", "*   *", "*   *", "*    ", "*   *"),
            String.join(" ", " *** ", " *** ", "*    ", " *** ")
        };

        // Print banner
        for (String line : lines) {
            System.out.println(line);
        }
    }
}