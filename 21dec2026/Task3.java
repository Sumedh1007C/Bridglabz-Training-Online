public class Task3 {

    static boolean isLeapYear(int year) {
        return (year % 400 == 0) ||
               (year % 4 == 0 && year % 100 != 0);
    }

    static void nextDate(int[] date) {

        int day = date[0];
        int month = date[1];
        int year = date[2];

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (isLeapYear(year)) {
            daysInMonth[1] = 29;
        }

        if (day < daysInMonth[month - 1]) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }

        date[0] = day;
        date[1] = month;
        date[2] = year;
    }

    public static void main(String[] args) {

        int[] date = {28, 2, 2024};

        nextDate(date);

        System.out.print("Next Date: ");

        if (date[0] < 10) System.out.print("0");
        System.out.print(date[0] + "-");

        if (date[1] < 10) System.out.print("0");
        System.out.print(date[1] + "-");

        System.out.println(date[2]);

    }
}