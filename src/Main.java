public class Main {

    static int exchangeRate = 23000;

    static int convertToVnd(int usd) {
        return usd * exchangeRate;
    }

    public static void main(String[] args) {
        System.out.println(convertToVnd(10));
    }
}
