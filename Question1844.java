public class Question1844 {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            int digit = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + digit);
        }

        return new String(arr);
    }

    public static void main(String[] args) {
        Question1844 solution = new Question1844();

        String s = "a1c1e1";

        System.out.println(solution.replaceDigits(s));
    }
}
