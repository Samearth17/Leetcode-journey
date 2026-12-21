class Solution {
        int[][][] dp = new int[41][41][1999];
    public boolean possiblyEquals(String s1, String s2) {
        for (int[][] i : dp)
            for (int[] j : i)
                Arrays.fill(j, -1);
        return func(0, 0, 0, s1, s2);
    }
    public boolean func (int i, int j, int req , String s1, String s2) {
        if (i == s1.length() && j == s2.length()) {
            if (req == 0)
                return true;
            return false;
        }
        if (dp[i][j][req + 999] != -1) {
            if (dp[i][j][req + 999] == 1)
                return true;
            return false;
        }
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < s1.length() && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = (val * 10) + s1.charAt(k) - '0';
                if (func (k + 1, j, req + val, s1, s2)) {
                    dp[i][j][req + 999] = 1;
                    return true;
                }
            }
        }
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < s2.length() && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = (val * 10) + s2.charAt(k) - '0';
                if (func (i, k + 1, req - val, s1, s2)) {
                    dp[i][j][req + 999] = 1;
                    return true;
                }
            }
        }
        if (req > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (func (i, j + 1, req - 1, s1, s2)) {
                dp[i][j][req + 999] = 1;
                return true;
            }
        }
        if (req < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (func (i + 1, j, req + 1, s1, s2)) {
                dp[i][j][req + 999] = 1;
                return true;
            }
        }
        if (req == 0 && i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
            if (func (i + 1, j + 1, req, s1, s2)) {
                dp[i][j][req + 999] = 1;
                return true;
            }
        }
        dp[i][j][req + 999] = 0;
        return false;
    }
}