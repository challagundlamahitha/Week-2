
class CountCollisions {
    public int monkeyMove(int n) {
        long MOD = 1000000007;

        long result = power(2, n, MOD);

        result = (result - 2 + MOD) % MOD;

        return (int) result;
    }

    private long power(long a, long b, long MOD) {
        long result = 1;

        while (b > 0) {
            if (b % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b = b / 2;
        }

        return result;
    }
}
