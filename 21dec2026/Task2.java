public class Task2 {

    static double baseCharge(char zone, int weight) {

        if (zone == 'N') return 12 * weight;
        if (zone == 'S') return 15 * weight;
        if (zone == 'E') return 18 * weight;
        if (zone == 'W') return 14 * weight;

        else return -1;
    }

    static double shipping(char zone, int weight, boolean hazard, boolean priority) {

        double charge = 0;

        int ZBC = (int) baseCharge(zone, weight);

        charge += ZBC;

        if (weight > 50) {
            charge += (ZBC / 10);
        }

        if (hazard) {
            charge += 500;
        }

        if (priority) {
            charge = 1.25 * charge;
        }

        return charge;
    }

    public static void main(String[] args) {

        double charge = 0;

        char zone = 'E';
        int weight = 60;
        boolean hazard = true;
        boolean priority = true;

        double ZBC = baseCharge(zone, weight);

        System.out.println("Zone Base Charge : " + ZBC);

        if (weight > 50) {
            System.out.println("Heavy Fee (10%) : Rs " + ZBC / 10);
        }

        if (hazard) {
            System.out.println("Hazard Escort Fee : Rs " + 500.00);
        }

        if (priority) {
            System.out.println("Priority Total : Rs " + shipping(zone, weight, hazard, priority));
        } 
        else {
            System.out.println("Total : Rs " + shipping(zone, weight, hazard, priority));
        }

        return;
    }
}