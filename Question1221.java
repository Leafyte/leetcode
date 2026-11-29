public class Question1221 {

    public int balancedStringSplit(String s) {
        int count = 0;
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'L') {
                count++;
            } else {
                count--;
            }

            if (count == 0) {
                result++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Question1221 solution = new Question1221();

        String s = "RLRRLLRLRL";

        System.out.println("Balanced Splits: " +
            solution.balancedStringSplit(s));
    }
}
