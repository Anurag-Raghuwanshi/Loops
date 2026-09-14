import java.util.*;
public class Methods{
  Scanner sc =new Scanner(System.in);
    // static void change(int[] arr){
                             // method oveloading
    //    arr[0]=98; 
    // static void change(int a,int b) {
    //     System.out.println("good morning " +a+ " bro " +b);
    // }
                              //Variable argument (varargs)
      //  static int sum(int ...arr){
      //   int result = 0;
      //     for(int a:arr){
      //         result +=a;
      //     }
           
      //   return result;
      //   }


              // recursive method
      // static int factorial(int n){
      //   if(n==0||n==1){
      //     return 1;
      //   }else{
      //        return n*factorial(n-1);
      //   }
      // }
                                        //pratice question : 1
                                        // static  void  table(int n){
                                        //    for(int i=1;i<=10;i++){
                                        //     System.out.printf("%d x %d = %d\n", n ,i,n*i);
                                        //          }
                                                
                                        // }


                                          
                                        //practice question :2
                                        // static void pattern(int n){
                                        //    for(int i=0;i<n;i++){
                                        //     for(int j =0;j<=i;j++){
                                        //       System.out.print("*"+" ");
                                        //     }
                                        //     System.out.println();
                                        //    }
                                           
                                        // }


                                          //practice question :3
                                          // static void pattern2(int n){
                                          //   for(int i=n;i>0;i--){
                                          //     for(int j=0;j<i;j++){
                                          //       System.out.print("*"+" ");
                                          //     }
                                          //     System.out.println();
                                          //   }
                                          // }
                                              
                                          //pracrice question :4 dout

                                          // static int   fibonaki(int n){
                                          //   if(n==1){
                                          //     return 0;
                                          //   }else if(n==2){
                                          //     return 1;
                                          //   }else{
                                          //      return fibonaki(n-1)+ fibonaki(n-2);
                                          //   }

                                            
                                          // }
                                           
                                          // practice question :5
                                          //  static int sumrec(int n){
                                          //   if(n==1){
                                          //   return 1;
                                          // } else{
                                          //   return n+sumrec(n-1);
                                          // } 
                                        
                                          // }    
                                          
                                          //  question no:1 form apna college
                                          //  static void num(int n){
                                          //   if(n==6){
                                          //     return; 
                                          //   }     
                                          //   System.out.println(n);
                                          //        num(n+1);
                                               
                                          //   }


                                           //question no:2 form apna college sum of first n natural number 
                                          //  static void printsum(int i, int n,int sum ){
                                          //     if(i==n){
                                          //       sum+=i;
                                          //       System.out.println(sum);  
                                          //       return;                                          
                                          //       }
                                          //   sum +=i;
                                          //   printsum(i=i+1,n,sum);
                                    
                                          //  }
                                           
                                          //question no:3 find factorial
                                          // static int calcfactorial(int n){
                                          //   if(n==0 ||n==1 ){
                                          //     return 1;
                                          //   }
                                          //   int factorial_nm1 =calcfactorial(n-1);
                                          //   int factorial_n =n*factorial_nm1;
                                          //   return factorial_n;  
                                          //} 



                                           // question no:4 fibonacci series 
                                          //  static void  fib(int a,int b,int n){
                                          //   if(n==0){
                                          //     return;
                                          //   }
                                          //   int c = a+b;
                                          //   System.out.println(c);
                                          //   fib(b,c,n-1);
                                           //} 

                                            
                                        
                                            //question no:5  find x^n
                                            // static int find(int x,int n){
                                            //   if(x==0){
                                            //     return 0;
                                            //   }else if(n==0){
                                            //     return 1;
                                            //   }
                                            //   // int xpower1 =find(x,n-1);
                                            //    int xpower2 = x * find(x,n-1);
                                              // return xpower2;
                                            // }


                                              // static void pattern(int n){
                                              //   if(n==0){
                                              //     return;
                                              //   }
                                              //     System.out.print("*");
                                              //     pattern(n-1);
                                                  
                                             // }
                                        
                    //other method to solve x^n in this problem height of stack is (logn) and previou method the stack height is (==n)
                                            //   static int find(int x,int n){
                                            //   if(x==0){
                                            //     return 0;
                                            //   }else if(n==0){
                                            //     return 1;
                                            //   }
                                            //   // n is even
                                            //    if(n%2==0){
                                            //     return  find(x, n/2)* find(x, n/2);
                                            //     //n is odd
                                            //    }else{
                                            //     return find(x,n/2)* find(x,n/2)*x;
                                            //    }


                                            // }
                                            

                                            //code with harry question no:6
                                            static double average(double... arr){
                                                if(arr==null ||arr.length==0){
                                                  System.out.println("The array is empety");
                                                }
                                                double sum = 0.0;
                                                for(double num:arr){
                                                  sum+=num;
                                                }
                                               
                                                return sum/arr.length;
                                              
                                            }




                                              
                                            
                                          
    
      public static void main(String [] args){
        // in this situation the value of index 0 is chjange in array with the help of method  kyonki is jagah pr aar uska refrense copy hoga method ma na ki value or index 
        
     //  int [] arr={20,10,40,50,60,70,80};
     //   change(arr);
     //   System.out.println("The value of x after running change is : "+arr[0]);
      

                            // method oveloading 

    //    change(100);
    //    change(200,400);
      
                           //Variable argument (varargs)\
             // System.out.println(" the sum is" +sum(2,4));


                   // recursive metod 
      //              int n=4;
      //                System.out.println(" the factorial is " + factorial(n));


                                //question 1
                               // table(5);

                                // question :2
                               // pattern(4);
                                 
                                 // question:3
                                // pattern2(4);

                                 //question :4
                                //  int result = fibonaki(7);
                                //  System.out.println(result);
                                
                               // question:5
                                // int result=sumrec(10);
                                // System.out.println(result);

                             

                                 // question no:1 from apna college
                              //   int n =1;
                              //  num(n);
     
                               //question no:2
                              //  printsum(1,5,0);

                               //factorial
                              //  int n =5;
                              //  System.out.println(calcfactorial(n));

                            //fibonacci sreies
                            // int a=0;
                            // int b=1;
                            // System.out.println(a);
                            // System.out.println(b);
                            // int n =7;
                            // fib(a,b,n-2);

                                   
                            //find x^n
                            //  int x=2;
                            //  int n=5;
                            //  int calc = find(x, n);
                            //   System.out.println(calc);

                                 //question :6 code with harry;
                               double[] value ={10,30,60,40} ;                             
                                    
     


                                // pattern
                                // int n  = 5;
                                // pattern(n);      
                                // }





      }

    }               

   
                         


