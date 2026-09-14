import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println(" Calculator ");
        System.out.println("Enter the first number");
        double num1 = sc.nextDouble();
        System.out.println("Enter the Second number");
        double num2 = sc.nextDouble();
        System.out.println(" Enter operation(+ , - , * , % , / ) ");
        char operator = sc.next().charAt(0);
        double result;
                    
              switch (operator){
                       
                      case'+':
                      result = num1+num2;
                      System.out.println("Result is = "+ result);
                      break;

                      case'-':
                      result = num1-num2;
                      System.out.println("Result is = "+ result);
                      break;
                       
                      case'*':
                      result = num1*num2;
                      System.out.println("Result is = "+ result);
                      break;
                       
                      case'/':
                      if(num2!=0){
                        result = num1/num2;
                        System.out.println("Result is = "+ result);
                      }else{
                        System.out.println("Error: Division by zero is not allowed");
                      }
                     break;
                       
                     case'%':
                     if(num2!=0){
                        result = num1%num2;
                        System.out.println("Result is = "+ result);
                      }else{
                        System.out.println("Error: Division by zero is not allowed");
                      } 
                      break;

                      default:
                      System.out.println("Error: Invalid operator please use( +,-,%,/* )");
                      break;
                    }
                    
                }
            }
                

        


        
        


    
