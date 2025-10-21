import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int year  = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);

        int maxDay;
        switch (month) {
            case 2:  maxDay = 29; break;                  // Feb
            case 4: case 6: case 9: case 11: maxDay = 30; // Apr, Jun, Sep, Nov
            default: maxDay = 31;                         // Jan, Mar, May, Jul, Aug, Oct, Dec
        }
        int day    = SafeInput.getRangedInt(in, "Enter birth day", 1, maxDay);
        int hour   = SafeInput.getRangedInt(in, "Enter birth hour (24h)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter birth minute", 1, 59);

        System.out.printf("Birth date/time: %04d-%02d-%02d %02d:%02d%n",
                year, month, day, hour, minute);
    }
}