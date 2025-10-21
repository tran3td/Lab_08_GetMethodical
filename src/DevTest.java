import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // A) getNonZeroLenString
        String name = SafeInput.getNonZeroLenString(in, "Enter any non-empty string");
        System.out.println("OK -> \"" + name + "\"");

        // B) getInt
        int i = SafeInput.getInt(in, "Enter any integer");
        System.out.println("OK int -> " + i);

        // C) getDouble
        double d = SafeInput.getDouble(in, "Enter any double");
        System.out.println("OK double -> " + d);

        // D) getRangedInt
        int ri = SafeInput.getRangedInt(in, "Enter an int in range", 5, 12);
        System.out.println("OK ranged int -> " + ri);

        // E) getRangedDouble
        double rd = SafeInput.getRangedDouble(in, "Enter a price", 0.5, 10.0);
        System.out.printf("OK ranged double -> %.2f%n", rd);

        // F) getYNConfirm
        boolean yn = SafeInput.getYNConfirm(in, "Do you want to continue");
        System.out.println("YN -> " + yn);

        // G) getRegExString
        String ssn = SafeInput.getRegExString(in, "Enter SSN (ddd-dd-dddd)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN -> " + ssn);

        // H) prettyHeader
        SafeInput.prettyHeader("Message Centered Here");
    }
}