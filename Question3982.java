public class Question3982 {

    public int maxDigitRange(int[] nums) {
        int maxRange = -1;

        // Find maximum digit range
        for (int num : nums) {
            int range = getRange(num);
            maxRange = Math.max(maxRange, range);
        }

        // Sum numbers with maximum digit range
        int sum = 0;

        for (int num : nums) {
            if (getRange(num) == maxRange) {
                sum += num;
            }
        }

        return sum;
    }

    private int getRange(int num) {
        int max = 0;
        int min = 9;

        while (num > 0) {
            int digit = num % 10;

            max = Math.max(max, digit);
            min = Math.min(min, digit);

            num /= 10;
        }

        return max - min;
    }

    public static void main(String[] args) {
        Question3982 solution = new Question3982();

        int[] nums = {5724, 111, 350};

        System.out.println(solution.maxDigitRange(nums));
    }
}
