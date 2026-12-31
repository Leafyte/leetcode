public class Question2765 {

    public int alternatingSubarray(int[] nums) {
        int count = 1;
        int max = -1;

        for (int i = 1; i < nums.length; i++) {
            if (count % 2 == 1 && nums[i] - nums[i - 1] == 1) {
                count++;
            }
            else if (count % 2 == 0 && nums[i] - nums[i - 1] == -1) {
                count++;
            }
            else {
                count = 1;

                if (nums[i] - nums[i - 1] == 1) {
                    count = 2;
                }
            }

            max = Math.max(max, count);
        }

        return max == 1 ? -1 : max;
    }

    public static void main(String[] args) {
        Question2765 solution = new Question2765();

        int[] nums = {2, 3, 2, 3, 2};

        System.out.println(solution.alternatingSubarray(nums));
    }
}
