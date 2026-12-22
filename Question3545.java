import java.util.*;

public class Question3545 {

    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        if (list.size() <= k) {
            return 0;
        }

        Collections.sort(list);

        int deletions = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }

    public static void main(String[] args) {
        Question3545 solution = new Question3545();

        String s = "yyyzz";
        int k = 1;

        System.out.println(solution.minDeletion(s, k));
    }
}
