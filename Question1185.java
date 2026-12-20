public class Question1185 {
    public String dayOfTheWeek(int day, int month, int year) {

        String[] weekdays = {
            "Sunday", "Monday", "Tuesday",
            "Wednesday", "Thursday", "Friday", "Saturday"
        };

        int[] months = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        int totalDays = 0;

        // Count days in previous years
        for (int y = 1971; y < year; y++) {
            totalDays += isLeapYear(y) ? 366 : 365;
        }

        // Count days in previous months
        for (int m = 0; m < month - 1; m++) {
            totalDays += months[m];
        }

        // Add leap day if necessary
        if (month > 2 && isLeapYear(year)) {
            totalDays++;
        }

        // Add remaining days
        totalDays += day - 1;

        // January 1, 1971 was Friday (index 5)
        int index = (5 + totalDays) % 7;

        return weekdays[index];
    }

    private boolean isLeapYear(int year) {
        return (year % 400 == 0) ||
               (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Question1185 solution = new Question1185();

        int day = 31;
        int month = 8;
        int year = 2019;

        System.out.println(
            solution.dayOfTheWeek(day, month, year)
        );
    }
}
