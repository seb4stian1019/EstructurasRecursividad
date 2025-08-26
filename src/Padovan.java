public class Padovan {
    public static int padovan(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        if (n == 0 || n == 1 || n == 2) {
            return 1;
        }
        return padovan(n - 2) + padovan(n - 3);
    }
}