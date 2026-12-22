class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;
        int total = 1 << n;
        int[] valid = new int[m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (seats[i][j] == '.') {
                    valid[i] |= (1 << j);
                }
            }
        }

        int[][] dp = new int[m][total];

        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }

        for (int mask = 0; mask < total; mask++) {
            if ((mask & (mask << 1)) == 0 &&
                (mask & valid[0]) == mask) {
                dp[0][mask] = Integer.bitCount(mask);
            }
        }

        for (int i = 1; i < m; i++) {
            for (int curr = 0; curr < total; curr++) {
                if ((curr & (curr << 1)) != 0 ||
                    (curr & valid[i]) != curr) {
                    continue;
                }

                for (int prev = 0; prev < total; prev++) {
                    if (dp[i - 1][prev] == -1) {
                        continue;
                    }

                    if ((curr & (prev << 1)) == 0 &&
                        (curr & (prev >> 1)) == 0) {

                        dp[i][curr] = Math.max(
                            dp[i][curr],
                            dp[i - 1][prev] + Integer.bitCount(curr)
                        );
                    }
                }
            }
        }

        int ans = 0;

        for (int mask = 0; mask < total; mask++) {
            ans = Math.max(ans, dp[m - 1][mask]);
        }

        return ans;
    }
}