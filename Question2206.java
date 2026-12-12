public class Question2206 {
    public boolean divideArray(int[] nums) {
        int[] freq = new int[501];

        for (int num : nums) {
            freq[num]++;
        }

        for (int i = 1; i <= 500; i++) {
            if (freq[i] % 2 != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Question2206 solution = new Question2206();

        int[] nums = {3, 2, 3, 2, 2, 2};

        System.out.println(solution.divideArray(nums));
    }
}
