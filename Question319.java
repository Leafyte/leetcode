public class Question319 {

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }

    public static void main(String[] args) {
        Question319 solution = new Question319();

        int n = 10;

        System.out.println(solution.bulbSwitch(n));
    }
}
