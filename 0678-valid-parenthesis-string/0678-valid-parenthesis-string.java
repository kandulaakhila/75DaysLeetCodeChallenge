class Solution {
    Boolean[][] dp;
    public boolean checkValidString(String s) {
      //better solution
      int n = s.length();
        dp = new Boolean[n][n + 1];

        return solve(s, 0, 0);
    }

    private boolean solve(String s, int index, int count) {

        if (count < 0) {
            return false;
        }

        if (index == s.length()) {
            return count == 0;
        }

        if (dp[index][count] != null) {
            return dp[index][count];
        }

        char ch = s.charAt(index);

        boolean result;

        if (ch == '(') {
            result = solve(s, index + 1, count + 1);
        }

        else if (ch == ')') {
            result = solve(s, index + 1, count - 1);
        }

        else {
            boolean open = solve(s, index + 1, count + 1);

            boolean close = solve(s, index + 1, count - 1);

            boolean empty = solve(s, index + 1, count);

            result = open || close || empty;
        }

        dp[index][count] = result;

        return result;
    }
}