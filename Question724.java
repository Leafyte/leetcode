public class Question724 {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        int leftSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        // Find pivot index
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];

            if (leftSum == rightSum) {
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {
        Question724 solution = new Question724();

        int[] nums = {1, 7, 3, 6, 5, 6};

        System.out.println("Pivot Index: " + solution.pivotIndex(nums));
    }
}
