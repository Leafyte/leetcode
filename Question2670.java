public class Question2670 {

    public int[] distinctDifferenceArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        int[] suffix = new int[51];
        int[] suffixCount = new int[n];

        int distinct = 0;

        // Calculate distinct suffix counts
        for (int i = n - 1; i >= 0; i--) {
            if (suffix[nums[i]] == 0) {
                distinct++;
            }

            suffix[nums[i]]++;
            suffixCount[i] = distinct;
        }

        // Calculate distinct prefix counts and differences
        int[] prefix = new int[51];
        int prefixDistinct = 0;

        for (int i = 0; i < n; i++) {
            if (prefix[nums[i]] == 0) {
                prefixDistinct++;
            }

            prefix[nums[i]]++;

            int suffixDistinct = (i + 1 < n) ? suffixCount[i + 1] : 0;

            result[i] = prefixDistinct - suffixDistinct;
        }

        return result;
    }

    public static void main(String[] args) {
        Question2670 solution = new Question2670();

        int[] nums = {1, 2, 3, 4, 5};

        int[] result = solution.distinctDifferenceArray(nums);

        System.out.println("Distinct Difference Array: " +
            java.util.Arrays.toString(result));
    }
}
