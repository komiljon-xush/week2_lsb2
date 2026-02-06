import java.util.Scanner;

public class problem5 {
    public static void main (String[] args){
        Scanner input= new Scanner(System.in);
        int year=input.nextInt();
        if (( year%4==0 && year%100!=0 )|| year%400==0){
            System.out.print( year+" Leap year");
        }
        else
            System.out.print( year+ " Not a leap year  ");
    }
}
