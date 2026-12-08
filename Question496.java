public class Question496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            int j = 0;

            while (nums2[j] != nums1[i]) {
                j++;
            }

            result[i] = -1;

            for (int k = j + 1; k < nums2.length; k++) {
                if (nums2[k] > nums1[i]) {
                    result[i] = nums2[k];
                    break;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Question496 solution = new Question496();

        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};

        int[] result = solution.nextGreaterElement(nums1, nums2);

        System.out.println(java.util.Arrays.toString(result));
    }
}
