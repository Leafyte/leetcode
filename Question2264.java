public class Question2264 {

    public String largestGoodInteger(String num) {
        String result = "";

        for (int i = 0; i <= num.length() - 3; i++) {
            if (num.charAt(i) == num.charAt(i + 1) &&
                num.charAt(i + 1) == num.charAt(i + 2)) {

                String current = num.substring(i, i + 3);

                if (current.compareTo(result) > 0) {
                    result = current;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Question2264 solution = new Question2264();

        String num = "6777133339";

        System.out.println("Largest Good Integer: " +
            solution.largestGoodInteger(num));
    }
}
