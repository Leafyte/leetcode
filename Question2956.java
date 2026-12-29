import java.util.Arrays;

public class Question2956 {

    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int count1 = 0;
        int count2 = 0;

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    count1++;
                    break;
                }
            }
        }

        for (int i = 0; i < nums2.length; i++) {
            for (int j = 0; j < nums1.length; j++) {
                if (nums2[i] == nums1[j]) {
                    count2++;
                    break;
                }
            }
        }

        return new int[]{count1, count2};
    }

    public static void main(String[] args) {
        Question2956 solution = new Question2956();

        int[] nums1 = {4, 3, 2, 3, 1};
        int[] nums2 = {2, 2, 5, 2, 3, 6};

        int[] result = solution.findIntersectionValues(nums1, nums2);

        System.out.println(Arrays.toString(result));
    }
}
