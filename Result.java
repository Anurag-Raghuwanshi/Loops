import java.util.Scanner;

public class Result {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
      System.out.println("Enter the marks in maths ");
    Float maths = sc.nextFloat();
    System.out.println("Enter the marks in english");
    Float english = sc.nextFloat();
    System.out.println("Enter the marks in sanskrit");
    float sanskrit =sc.nextFloat();
    float percentage = (maths + english + sanskrit)/3;
    System.out.println("pecentage is"+ percentage);
    if(maths<33 ){
        System.out.println("you are fail");
    }  
    else if(english<33)
    {
        System.out.println("you are fail");
    } 
    else if(sanskrit<33){
        System.out.println("you are fail");  
    } 
         
    else {
        System.out.println("congratulation you are pass");
    }
        
    


    }
    
}
