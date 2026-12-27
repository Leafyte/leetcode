public class Question3894 {

    public String trafficSignal(int timer) {
        return timer == 0 ? "Green" :
               timer == 30 ? "Orange" :
               timer > 30 && timer <= 90 ? "Red" :
               "Invalid";
    }

    public static void main(String[] args) {
        Question3894 solution = new Question3894();

        System.out.println(solution.trafficSignal(0));
        System.out.println(solution.trafficSignal(30));
        System.out.println(solution.trafficSignal(60));
        System.out.println(solution.trafficSignal(100));
    }
}
