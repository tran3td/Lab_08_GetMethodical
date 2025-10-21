public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.printf("%-8s%10s%n", "Celsius", "Fahrenheit");
        for (int c = -100; c <= 100; c++) {
            System.out.printf("%-8d%10.2f%n", c, CtoF(c));
        }
    }

    // one-off helper (in same class, after main)
    public static double CtoF(double Celsius) {
        return (Celsius * 9.0 / 5.0) + 32.0;
    }
}