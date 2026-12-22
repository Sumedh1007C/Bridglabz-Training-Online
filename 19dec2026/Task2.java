public class Task2 {
    public static void main(String[] args) {

        int[] temp = {4, 6, 5, 9, 7, 11};

        int glitch = 0;
        int halt = 0;

        for (int i = 0; i < 6; i++) {

            if (temp[i] < -10) {
                glitch = temp[i];
                continue;
            }

            if (temp[i] > 8) {
                halt = i + 1;
                break;
            }
        }

        System.out.println("Skipped Glitch : " + glitch + " C");
        System.out.println("Danger Spike Halted at Reading #" + halt + "(" + temp[halt - 1] + " C)");
    }
}