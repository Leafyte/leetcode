import java.util.*;

public class Question2295 {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Apply operations
        for (int i = 0; i < operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }

    public static void main(String[] args) {
        Question2295 solution = new Question2295();

        int[] nums = {1, 2, 4, 6};
        int[][] operations = {
            {1, 3},
            {4, 7},
            {6, 1}
        };

        int[] result = solution.arrayChange(nums, operations);

        System.out.println(Arrays.toString(result));
    }
}
