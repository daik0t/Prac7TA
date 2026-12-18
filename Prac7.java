public class Prac7 {

    interface Step {
        int apply(int n, int prev);
    }

    static int primRec(int base, Step step, int n) {
        int acc = base;
        for (int i = 0; i < n; i++) {
            acc = step.apply(i, acc);
        }
        return acc;
    }

    static int sg(int n) {
        return primRec(0, (i, prev) -> 1, n);
    }

    static int sgFast(int n) {
        return n == 0 ? 0 : 1;
    }

    static int sign(int x) {
        if (x == Integer.MIN_VALUE) {
            return -1;
        }

        long lx = x;
        long ax = lx < 0 ? -lx : lx;
        int s = sgFast((int) ax);
        return lx < 0 ? -s : s;
    }

    public static void main(String[] args) {
        int[] xs = {
            0, 1, 5, -1, -5,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE
        };

        for (int x : xs) {
            System.out.println("sign(" + x + ") = " + sign(x));
        }
    }
}