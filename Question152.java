public class Question152 {

    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int product = 1;

            for (int j = i; j < nums.length; j++) {
                product *= nums[j];
                max = Math.max(max, product);
            }
        }

        return max;
    }

    public static void main(String[] args) {
        Question152 solution = new Question152();

        int[] nums = {2, 3, -2, 4};

        System.out.println(solution.maxProduct(nums));
    }
}
