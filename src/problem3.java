import java.util.Scanner;

public class problem3 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        float sec=input.nextInt();
        float second=sec%60;
         float min=sec%60;
         float hour=sec/3600-1;
System.out.printf("%.0f hours  %.0f minutes  %.0f seconds ",hour,min, second);
    }

}
