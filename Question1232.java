public class Question1232 {
    public boolean checkStraightLine(int[][] coordinates) {
        int x0 = coordinates[0][0];
        int y0 = coordinates[0][1];

        int dx = coordinates[1][0] - x0;
        int dy = coordinates[1][1] - y0;

        for (int i = 2; i < coordinates.length; i++) {
            int x = coordinates[i][0];
            int y = coordinates[i][1];

            if ((y - y0) * dx != (x - x0) * dy) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Question1232 solution = new Question1232();

        int[][] coordinates = {
            {1, 2},
            {2, 3},
            {3, 4},
            {4, 5},
            {5, 6}
        };

        System.out.println(solution.checkStraightLine(coordinates));
    }
}
