import java.util.Scanner;
public class pattern{
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        //int n = sc.nextInt();
       /* int sum =0; 
         int n = 5;
         for(int i=0; i<n; i++){    
            sum = sum + 2*i;
         }
         System.out.println("Sum of the even number is = " + sum); 
        */
    
         
        /*
        for(int i=0; i<n; i++) {
         for(int j=0; j<i; j++){
           System.out.print(i);    
            }    
           System.out.print(i)
         */

 
          /* 
          System.out.println("table of 10");
            int  n = 6;
          for(int i = 1; i <= 10; i++) {
          System.out.printf("%d X %d = %d%n", n, i, n*i);
           }
           */


               /* 
               int n =10;
               for(int i=1; i<=10; i++){
               // System.out.println(i*n);
                System.out.printf(" %d x %d = %d%n" ,n,i,n*i);
               }
               
              
              */
              /* 
                int  n = 3;
                for(int i = 1; i<=n; i++){
                    System.out.println("*");
                    /* 
                 /* 
                for(int j= 1 ; j<=5; j++){
                    System.out.println("*");

                }
                

            }
                         */         
              /*  
              int n = 4;
              int m = 5;
              for( int i=1; i<=n; i++){
                for(int j=1; j<=m; j++){
                    if(i==1 || j==1 || i==n || j==m){
                        System.out.print("*");
                      }
                      else{
                        System.out.print(" ");
                      }

                    }
                    System.out.println();

                    }
                    */
                    
         /*            
         int n = 4;
         for(int i=1; i<=n; i++){
           for(int j=1; j<=n-i; j++){
           System.out.print(" "); 
            }
          for(int k=1; k<=i; k++ ){
            System.out.print("*");
             }
             System.out.println( );              
           }
            */
           
           
           /*     
           int n = 5;
            for(int i=1; i<=n; i++){
             for(int j=1; j<=n-i+1; j++){
              System.out.print(j);
              }
              System.out.println();
             }
          */


          /* 
             int n = 5 ;
             for(int i=1;i<=n;i++){
             for(int j=1;j<=i;j++){
              if(j == 1 || i == n || i == j){
                System.out.print("*");
               }else {
                 System.out.print(" ");
               }
             }
             System.out.println();
             }
          */
                
             
  
       /*
        int n=5;
        int number=1;
        for(int i=1;i<=n; i++){
        for(int j=1; j<=n; j++){
        System.out.print(number+" ");
        number++; 
        }
       System.out.println();
       }
      
       */

  

      /*
        int n=5;
       for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
        int sum = i+j;
       if(sum % 2 == 0){
        System.out.print("1");
       }else{
         System.out.print("0");
        }
      }
        System.out.println();    
       } 
     */




                     // Butterfly pattern
                               
              /* 
                int n=5;
                for(int i=1;i<n;i++){
                for(int j =1;j<=i;j++){
                 System.out.print("*");
                }
                int space = 2*(n-i);
                for(int j=1;j<=space;j++){
                 System.out.print(" ");
                }
                for(int j=1; j<=i;j++){
                 System.out.print("*");
               }
                System.out.println();
              }
                             
              for(int i=n;i>=1;i--){
               for(int j =1;j<=i;j++){
               System.out.print("*");
              }
              int space = 2*(n-i);
              for(int j=1;j<=space;j++){
               System.out.print(" ");
              }
               for(int j=1; j<=i;j++){
                System.out.print("*");
               }
               System.out.println();                
              }
          */


                  //hollow rombus
          /*   
            int n =5;
             for(int i=1;i<=n;i++){
              for(int j=1;j<=n-i;j++){
              System.out.print(" ");
              }
              for(int j=1; j<=n;j++){
              if(i==1|| j==1||i==n||j==n){
              System.out.print("*");
              }
               else{
               System.out.print(" ");
               }
              }
             System.out.println();
           }
        */



                //pyramid pattern
                                             
       /* 
         int n=5;
          for(int i=1; i<=n; i++) {
          for(int j=1; j<=n-i; j++) {
          System.out.print(" ");
          }       
         for(int j=1; j<=i;j++){
         System.out.print(i+" ");
         }
         System.out.println();
        }

      */
                             
                                             
                  //palindromic pattern

          /* 
             int n = 5;
          for(int i=1; i<=n; i++){
           for(int j=1; j<=n-i; j++) {
           System.out.print(" ");
          }
           for(int j =i; j>=1; j--){
           System.out.print(j);
          }
          for(int j=2;j<=i;j++){
          System.out.print(j);
          }   
           System.out.println();
          }
      */

                    //diamond pattern
                /* 
                       int n =4;
                for(int i=1;i<=n; i++){
                 for(int j=1; j<=n-i; j++){
                System.out.print(" ");
                 }
                for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
                }
                for (int j=2;j<=i;j++) {
                 System.out.print("*");
               }
                System.out.println();
               }
               for(int i=n;i>=1; i--){
               for(int j=1; j<=n-i; j++){
               System.out.print(" ");
            }  
              for(int j=1;j<=2*i-1;j++){
              System.out.print("*");
               }
              for (int j=2;j<=i;j++) {
              System.out.print("*");    
            }
             System.out.println();
             }

          */
                                                              
                //practice: date-20-5-25
               /* 
                int n=5;
               for(int i=0; i<=n;i++){
                for(int j=0;j<=n-i;j++){
                System.out.print(" ");
                }
               for(int j=0;j<=i;j++){
               System.out.print("*"+" ");
               if(i==n||j==1||j==n){
              System.out.print("*"+" ");
              }else{
              System.out.print(" ");
             }
             }
             System.out.println();
             }
            */ 
           
             
                //practice quewstion:date-21-0-25
                 /* 
                 int n = 4;
                int m=5;
                for(int i=1;i<=n;i++){
                for(int j=1;j<=m;j++){
                if(i==1||j==1||i==n||j==m){
                 System.out.print("*"+" ");
                }else{
                 System.out.print(" "+" ");
                 }    
               }
              System.out.println();
             }
             */



                                                           
               }
                                                         
                                                      
      }

                                          















                                       
                                                                             
                                      
                                      
                                      
                                           

                                       
                                  






                            
                            
                                                                                                 
                             


                    

              
               
                     
                    
                
              



 




        
 

        
        
    
