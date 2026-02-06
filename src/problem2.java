import java.util.Scanner;

public class problem2 {
    public static void main (String[] args){
        Scanner input= new Scanner(System.in);
       float distance=input.nextInt();
         double totalFuel= (distance/100)*8.5;
         double totalCost=totalFuel*12.500;
         System.out.printf(" Fuel needed:%.2f Liters %n  total cost: %.2f UZS",totalFuel, totalCost);

    }
}
