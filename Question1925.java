public class Question1925 {

    public int countTriples(int n) {
        int count = 0;

        for (int a = 1; a <= n; a++) {
            for (int b = 1; b <= n; b++) {
                for (int c = 1; c <= n; c++) {

                    if (a * a + b * b == c * c) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Question1925 solution = new Question1925();

        int n = 5;

        System.out.println("Square Sum Triples: " +
            solution.countTriples(n));
    }
}
