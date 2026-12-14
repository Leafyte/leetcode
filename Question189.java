import java.util.Arrays;

public class Question189 {
    public void rotate(int[] nums, int k) {
        int n = nums.length;

        k = k % n;

        for (int j = 0; j < k; j++) {
            int last = nums[n - 1];

            for (int i = n - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }

            nums[0] = last;
        }
    }

    public static void main(String[] args) {
        Question189 solution = new Question189();

        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        solution.rotate(nums, k);

        System.out.println(Arrays.toString(nums));
    }
}
