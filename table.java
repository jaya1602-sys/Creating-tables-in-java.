import java.util.*;
public class table{

    public static void numbers(int number, int numberCount){
        // for(int i=1;i<=numberCount;i++){
        //     System.out.println();
        //     System.out.println(i + " X " + number + " = " + (number*i));
        // }
        int i=1;
        while(i<=numberCount){
            System.out.println(i + " x " + number + " = " + (number*i));
            i++;
        }
    }
    public static void main(String[] args) {
     int number;
     int numberCount;
     Scanner scan = new Scanner(System.in);
     System.out.println("Which table you want here!!");
     number = scan.nextInt();
     System.out.println("Selected number is:" + number);
     System.out.println();
     System.out.println("How many counts you want?");
     numberCount = scan.nextInt();
     System.out.println("Selected count is:" + numberCount);
     scan.close();
    numbers(number, numberCount);
    }
}
