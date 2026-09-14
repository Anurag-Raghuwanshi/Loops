import java.util.Scanner;
public class Conditional{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("You are eligible to drive ");
        } else if(age<18){
            System.out.println("you are not eligible to drive");
        }else  {
            System.out.println("bacha ha abhi cycle chala ");
        }

        


    }
}