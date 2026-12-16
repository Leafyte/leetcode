import java.util.Arrays;

public class Question1929 {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[n + i] = nums[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        Question1929 solution = new Question1929();

        int[] nums = {1, 2, 1};

        int[] result = solution.getConcatenation(nums);

        System.out.println(Arrays.toString(result));
    }
}
