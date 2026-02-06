import java.util.Scanner;


public class problem1 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        int cappuchino=input.nextInt();
        int muffin= input.nextInt();
        double price=cappuchino*4.50+muffin*3.00;
        double total=price+(price/100)*8+5.00;
        System.out.printf("%.2f" ,total);
    }

}
