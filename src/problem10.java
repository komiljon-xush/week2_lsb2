 import java.util.Scanner;

public class problem10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double balance = 1000.0;
        double rate = 0.05;
        System.out.print("yilni kiriting ");
        int years = input.nextInt();
        for (int i = 1; i <= years; i++) {
            balance +=(balance * rate);
            System.out.println(i + "-yil balans: $" + balance);
        }


    }
}


