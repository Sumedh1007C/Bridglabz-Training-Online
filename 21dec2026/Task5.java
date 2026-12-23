import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int creditScore;
        int annualIncome;
        int debt;

        System.out.print("Enter Credit Score : ");
        creditScore = sc.nextInt();

        System.out.print("Enter annual income : ");
        annualIncome = sc.nextInt();

        System.out.print("Enter Debt-To-Income Ratio : ");
        debt = sc.nextInt();

        

        if(creditScore < 600) {
            System.out.println("Loan Desicion : Rejected");
        }
        else if(creditScore < 750 && debt <= 35 && annualIncome >= 400000) {
            System.out.println("Loan Decision : Approved (Standard 11.5%)");
        }
        else if(creditScore >= 750 && debt <= 40) {
            System.out.println("Loan Decision : Approved (Prime 9.0%)");
        }
        else {
            System.out.println("Loan Desicion : Requires Manual Review");
        }

        sc.close();
    }
}