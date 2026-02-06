import java.util.Scanner;

public class problem4 {
    public static void main (String[]args)
    {
        Scanner input= new Scanner(System.in);
        int age=input.nextInt();
        if (age>0 && age<=12)
            System.out.print("child(0-12): $7");
       else if (age>12 && age<17)
            System.out.print("teen(13-17): $10");
        else if (age>17 && age<=64)
            System.out.print("Adult(18-64): $15");
        else if  (age>64)
            System.out.print("Senior(65+): $10");



    }
}
