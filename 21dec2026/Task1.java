public class Task1 {

    static void calcTax(float salary, float[] result) {

        float baseTax = 0;
        float cess = 0;
        float totalTax = 0;
        float netTakeHome = 0;

        if (salary < 300000) {
            baseTax = 0;
            result[0] = baseTax;
            return;
        }

        if (salary > 300000) {

            int taxableAmount = (int)(salary - 300000);

            if (taxableAmount > 400000) {
                taxableAmount = 400000;
            }

            baseTax += taxableAmount * 5 / 100;
        }

        if (salary > 700000) {

            int taxableAmount = (int)(salary - 700000);

            if (taxableAmount > 500000) {
                taxableAmount = 500000;
            }

            baseTax += taxableAmount * 10 / 100;
        }

        if (salary > 1200000) {

            int taxableAmount = (int)(salary - 1200000);

            baseTax += taxableAmount * 15 / 100;
        }

        cess = (baseTax * 4 / 100);

        totalTax = baseTax + cess;

        netTakeHome = salary - totalTax;

        result[0] = baseTax;
        result[1] = cess;
        result[2] = totalTax;
        result[3] = netTakeHome;
    }

    public static void main(String[] args) {

        float salary = 1400000;

        float[] result = new float[4];

        calcTax(salary, result);

        // Output

        System.out.println("Base Tax : " + result[0]);
        System.out.println("Cess (4%) : " + result[1]);
        System.out.println("Total Tax : " + result[2]);
        System.out.println("Net Take Home : " + (int)result[3]);
    }
}