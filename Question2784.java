public class Question2784 {
    public boolean isGood(int[] nums) {
        int n = nums.length - 1;
        int[] freq = new int[n + 1];

        for (int num : nums) {
            if (num < 1 || num > n) {
                return false;
            }

            freq[num]++;
        }

        for (int i = 1; i < n; i++) {
            if (freq[i] != 1) {
                return false;
            }
        }

        return freq[n] == 2;
    }

    public static void main(String[] args) {
        Question2784 solution = new Question2784();

        int[] nums = {1, 3, 3, 2};

        System.out.println(solution.isGood(nums));
    }
}
