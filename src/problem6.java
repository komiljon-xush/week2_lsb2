import java.util.Scanner;


public class problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float weight = input.nextFloat();
        double price = 10+(2*(weight-10));
        if (weight <= 2)
            System.out.print(weight+"kg: $5.00");
        if (weight > 2&& weight<=10)
            System.out.print(weight+"kg: $10.00");
        if (weight > 10)
            System.out.print(price+"$");
    }
}
