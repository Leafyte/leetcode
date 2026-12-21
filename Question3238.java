public class Question3238 {

    public int winningPlayerCount(int n, int[][] pick) {
        int[][] count = new int[n][11];

        // Count each player's ball colors
        for (int[] p : pick) {
            int player = p[0];
            int color = p[1];
            count[player][color]++;
        }

        int ans = 0;

        // Check winning condition
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 11; j++) {
                if (count[i][j] > i) {
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Question3238 solution = new Question3238();

        int n = 4;
        int[][] pick = {
            {0, 0},
            {1, 0},
            {1, 0},
            {2, 1},
            {2, 1},
            {2, 1}
        };
        System.out.println(solution.winningPlayerCount(n, pick));
    }
}
