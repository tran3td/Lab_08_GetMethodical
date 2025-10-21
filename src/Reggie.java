import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // SSN: ddd-dd-dddd
        String ssn = SafeInput.getRegExString(in,
                "Enter SSN (ddd-dd-dddd)",
                "^\\d{3}-\\d{2}-\\d{4}$");

        // UC M-number: M or m followed by 5 digits
        String mNum = SafeInput.getRegExString(in,
                "Enter UC Student M number (M12345)",
                "^(M|m)\\d{5}$");

        // Menu choice: O/o S/s V/v Q/q
        String menu = SafeInput.getRegExString(in,
                "Enter menu choice (O/S/V/Q)",
                "^[OoSsVvQq]$");

        System.out.println("\nAccepted:");
        System.out.println("SSN  -> " + ssn);
        System.out.println("M#   -> " + mNum);
        System.out.println("Menu -> " + menu.toUpperCase());
    }
}