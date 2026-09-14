import java.util.Scanner;

public class Findleapyear {
    
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println(" Enter the year ");
         int digit = sc.nextInt();
         
         if (digit % 4 == 0) {
            System.out.println( digit + " is the leap year " );
         }
         else {
            System.out.println(" is not a leap year " );
         }
    }
 }
 