import java.util.Scanner;

public class Main {

    static int exchangeRate = 23000;

    static double convertToVnd(double usd) {
        return usd * exchangeRate;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số tiền USD: ");
        double usd = scanner.nextDouble();

        double vnd = convertToVnd(usd);
        System.out.println(usd + " USD = " + vnd + " VND");

        scanner.close();
    }
}
