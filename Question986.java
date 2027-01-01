import java.util.*;

public class Question986 {

    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        List<int[]> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < firstList.length && j < secondList.length) {
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);

            if (start <= end) {
                ans.add(new int[]{start, end});
            }

            if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                j++;
            }
        }

        return ans.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        Question986 solution = new Question986();

        int[][] firstList = {
            {0, 2}, {5, 10}, {13, 23}, {24, 25}
        };

        int[][] secondList = {
            {1, 5}, {8, 12}, {15, 24}, {25, 26}
        };

        int[][] result = solution.intervalIntersection(firstList, secondList);

        System.out.println(Arrays.deepToString(result));
    }
}
