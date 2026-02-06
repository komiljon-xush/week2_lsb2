
public class problem9 {
    public static void main(String[]args){
        int num=50;
        for(int i=1; i<num; i++){
            if (i%3==0)
                System.out.print("Fizz.");
            if (i%5==0)
                System.out.print("Buzz,");
            if (i%15==0)
                System.out.print("FizzBuzz;");
  else System.out.print(i);
        }
    }
}
