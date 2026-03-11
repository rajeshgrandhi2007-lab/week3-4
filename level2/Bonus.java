package level2;
import java.util.Scanner;

public class Bonus {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the salary: ");
        double salary = input.nextDouble();
        double bonus;
        System.out.println("Enter the years of service: ");
        int yearsOfService = input.nextInt();
        if(yearsOfService >= 5){
            bonus = 0.5*salary;
        }else{
            bonus = 0;
        }
        System.out.println("The bonus is: " + bonus);
        input.close();
    }
}