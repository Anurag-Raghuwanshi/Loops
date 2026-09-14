import java.util.Scanner;

    public class Incometax{
        public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter your income");
        long income = sc.nextLong();
            if
            (income<250000){
            System.out.println("You don't have to pay any tax");
            }
        
            else if
            (income>250000 && income<=500000){
                System.out.println("Your Tax iS = " + income*0.05f);
                System.out.println("");
            }  else if
             (income>500000 && income<=1000000 ){
                System.out.println("Your Tax is = " + income*0.20f);
            }  else if
             (income>1000000){
                System.out.println("Your Tax is = " + income*0.30f);

            } 
               

            }
            
        }

        

    
    
