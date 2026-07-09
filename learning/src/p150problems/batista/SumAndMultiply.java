package p150problems.batista;

import java.util.Arrays;

public class SumAndMultiply {
    static final long MOD = 1_000_000_007;

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();

        long[] prefixNumber = new long[n + 1];
        int[] prefixNumberLength = new int[n + 1];
        long[] prefixDigitSum = new long[n + 1];
        long[] pow10 = new long[n + 1];

        pow10[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow10[i] = (pow10[i - 1] * 10) % MOD;
        }

        for (int i = 0; i < n; i++) {
            int digit = s.charAt(i) - '0';
            int idx = i + 1;

            prefixNumber[idx] = prefixNumber[idx - 1];
            prefixNumberLength[idx] = prefixNumberLength[idx - 1];
            prefixDigitSum[idx] = prefixDigitSum[idx - 1];

            if (digit != 0) {
                prefixNumber[idx] =
                        (prefixNumber[idx] * 10 + digit) % MOD;

                prefixNumberLength[idx]++;
                prefixDigitSum[idx] += digit;
            }
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            int l = queries[i][0];
            int r = queries[i][1];

            int left = l;
            int right = r + 1;

            long number = prefixNumber[right];
            long sum = prefixDigitSum[right];

            if (left > 0) {

                int len = prefixNumberLength[right] - prefixNumberLength[left];

                long remove = (prefixNumber[left] * pow10[len]) % MOD;

                number = (number - remove + MOD) % MOD;//modulous m plus krke div kre dega mod same hoga
                sum -= prefixDigitSum[left];
            }

            ans[i] = (int) ((number * (sum % MOD)) % MOD);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] queries = new int[][]{{0, 7}, {1,3}, {4, 6}};
        int[] ans = new SumAndMultiply().sumAndMultiply("10203004", queries);
        Arrays.stream(ans).forEach(x->System.out.print(x+","));
    }
}
