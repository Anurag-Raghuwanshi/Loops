import java.util.Scanner;
 public class Array{
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
      
        // int [] marks ={10,38,39,30,69};
        // for (int i=marks.length-1;i>=0;i--) {
        //     System.out.println(marks[i]);
        //  }
        //  for(int element:marks){
        //     System.out.println(element);
        //  } int [] [] flats = new int[2][3];
        

        //  int [][] flats;
        //  flats=new int [2][3];
        //  flats[0][0]=101;
        //  flats[0][1]=102;
        //  flats[0][2]=103;
        //  flats[1][0]=201;
        //  flats[1][1]=202; 
        //  flats[1][2]=203;
        //  for(int i=0; i<flats.length;i++){
        //     for (int j=0; j<flats[i].length;j++) {
        //          System.out.print(flats[i][j]);
        //          System.out.print(" ");
        //     }
                
          
        //            System.out.println();
           



                       //practice question:1

                       
                      //  float [] number= new float[5];
                      //  number[0]=10f;
                      //  number[1]=12.2f;
                      //  number[2]=10.5f;
                      //  number[3]=10.10f;
                      //  number[4]=150.20f;
                      //  float sum=0;
                      //  for(float elements: number) {
                      //   sum = sum + elements;
                      //  // System.out.println(sum);        
                      //  } 
                      //   System.out.println("Sum of array is = " + sum);        
                         
                         

                           //practice question:2
                            
                            //  int [] num = {10,30,29,33,32,60};
                            //  System.out.println("Enter the  number to find in the array ");
                            //  int n = sc.nextInt();
                            //  boolean isInArray=false;
                            //  for(int elements:num){
                            //     if(elements==n){
                            //         isInArray=true;
                            //         break;
                            //       } 
                            //      }
                            //      if(isInArray){
                            //         System.out.println("this number is in array");
                            //      }else{
                            //         System.out.println("this number is not in  array");
                            //      }
                            
                              
                            //practice question:3
                          
                        //  float [] number= new float[5];
                        //  number[0]=70f;
                        //  number[1]=65.5f;
                        //  number[2]=85.5f;
                        //  number[3]=55f;
                        //  number[4]=40.5f;
                        //  float average=0;
                        //  for(float element:number){
                        //  average = average + element;      
                        //  } 
                        //  System.out.println("Average of physics is = " + average/number.length);
                            
                         

                         //practice question:4
                        //  int[][] matrix = new int [2][3];
                        //  int sum = 0;
                        //  matrix[0][0]=101;
                        //  matrix[0][1]=102;
                        //  matrix[0][2]=103;
                        //  matrix[1][0]=201;
                        //  matrix[1][1]=202; 
                        //  matrix[1][2]=203;
                        //  for(int i=0;i<matrix.length;i++){
                        //  for(int j=0;j<matrix[i].length;j++){
                        //  sum = sum + matrix[i][j];
                        //   } 
                        //  }
                        //  System.out.println("Sum of the matrix is = "+sum);
                         

                         //practice question:4
                              
                          //  int[] [] matrix1= {{10,11,12},{21,22,23}};
                          //  int [] [] matrix2= {{11,12,13},{24,25,26}};
                          //  int [] []result = {{0,0,0},{0,0,0}};
                          // for(int i=0; i<matrix1.length;i++){
                          //   for(int j=0; j<matrix1[i].length;j++){
                          //     result[i][j]= matrix1[i][j]+matrix2[i][j];
                          //      System.out.print(result[i][j]+ " ");
                          
                          //   System.out.println();

                           // dono method se kr skte ha 
                        
                          
                           //practice quwstion:5
                          
                              //my logic
                              //array and the indexing of array is change 
                              //esliye ye method us nhi ki 
                            //  int [] mat1= {12,22,34,35,93,39};
                            //  for(int i=mat1.length-1;i>=0;i--){
                            //   System.out.println(i);
                            //  }

                            

                             
                            //code with harries logic
                             // with the help of swipping
                              // int arr[] = {10,20,30,40,50,60,70,80,90};
                              // int l = arr.length;
                              // int n = Math.floorDiv(l, 2);
                              // int temp;
                              // for(int i=0;i<n;i++){
                              //    temp = arr[i];
                              //    arr[i]=arr[l-1-i];
                              //    arr[l-1-i]=temp;

                              // }
                              // //indexing of array is  not change
                              // for(int i=0;i<arr.length;i++){
                              //    System.out.println(i);
                              // }
                              // //but the array order is reverse
                              // for(int element: arr){
                              //    System.out.println(element+" ");
                              // }
                              

                             //practice question:6
                              
                            //   int [] arr={10,30,333,44,444,223};
                            //   int max=Integer.MIN_VALUE;
                            //   for(int e:arr){
                            //       if(e>max){
                            //        max=e;
                            //       }
                            //  }
                            //   System.out.print("maximum value in this array is "+ max);
                              


                              //practice question:7
                            
                          //  int [] arr= {20,40,19,292,33,53,5};
                          //   int min=Integer.MAX_VALUE;
                          //   int num =0;
                          //   for(int e=0;e<arr.length;e++){
                          //     num =arr[e];
                          //     if(e<min){
                          //       min=num;
      
                          //     }
                          //   }
                          //   System.out.println("minimum value in this array is "+min);
                            

                            //practice question:8
                            //  int [] num ={10,30,40,5,59,50};
                            //  boolean IsSorted= false;
                            //    for(int i=0;i<num.length-1;i++){
                            //     if(num[i] < num[i+1]){
                            //       IsSorted = true;
                            //       continue;
                            //     }else{
                            //       IsSorted = false;
                            //       break;
                            //     }
                            //   }
                            //   if(IsSorted){
                            //     System.out.println("The list is sorted");
                            //   }else {
                            //     System.out.println("The list is not sorted");
                            //   }
                              
                              //  if(IsSorted){
                              //   System.out.println("Array is sorted");
                              //  }
                              //  else{
                              //   System.out.println("Array is not sorted");
                              //  }
                             
                             


  //leet code question : Q=Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.                     
//    public class Array {
//     public double Array(int[] nums1, int[] nums2) {
//         // Ensure nums1 is the smaller array
//         if (nums1.length > nums2.length) {
//             int[] temp = nums1;
//             nums1 = nums2;
//             nums2 = temp;
//         }

//         int m = nums1.length;
//         int n = nums2.length;
//         int low = 0, high = m;

//         while (low <= high) {
//             int partition1 = (low + high) / 2;
//             int partition2 = (m + n + 1) / 2 - partition1;

//             // Handle edge cases for partitions
//             int maxLeft1 = (partition1 == 0) ? Integer.MIN_VALUE : nums1[partition1 - 1];
//             int minRight1 = (partition1 == m) ? Integer.MAX_VALUE : nums1[partition1];

//             int maxLeft2 = (partition2 == 0) ? Integer.MIN_VALUE : nums2[partition2 - 1];
//             int minRight2 = (partition2 == n) ? Integer.MAX_VALUE : nums2[partition2];

//             // Check if we have found the correct partition
//             if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
//                 // Even combined length
//                 if ((m + n) % 2 == 0) {
//                     return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
//                 } else { // Odd combined length
//                     return Math.max(maxLeft1, maxLeft2);
//                 }
//             } else if (maxLeft1 > minRight2) {
//                 // Move towards the left in nums1
//                 high = partition1 - 1;
//             } else {
//                 // Move towards the right in nums1
//                 low = partition1 + 1;
//             }
//         }

//         throw new IllegalArgumentException("Input arrays are not sorted.");
//     }

//     public static void main(String[] args) {
//         Array solution = new Array();
//         int[] nums1 = {1, 3};
//         int[] nums2 = {2};
//         double median = solution.Array(nums1, nums2);
//         System.out.println("Median: " + median); // Output: 2.0
//     }
// }



             
                    
                         //apna colleage quetion no:1
                  
                  // System.out.println("enter the arrays value");
                  // int size  = sc.nextInt();
                  // int [] num = new int[size];
                  // for(int i =0; i<size;i++){
                  //   num[i]=sc.nextInt();
                  //                     }
                  // for(int i=0;i<size;i++){
                  //   System.out.println(num[i]);
                  // }
                  
                      
                                  //question no:2
                    
                  //   System.out.println("Enter the value of x");
                  //   int x = sc.nextInt();
                  //   int[] arr = {10,20,40,3,50,4,13,24};
                  //   for(int i=0; i<arr.length;i++){
                  //   if(x==arr[i]){
                  //    System.out.println("Index of this value is = "+ i);
                  //   }
                  //   else{
                  //     System.out.println(" this value is not in this array ");
                  //   }
                  // }
                  
                     
                    
                    
        

                                    
                                        //question no:3

                        //  System.out.println("Enter the rows and colum");
                        //  int rows =sc.nextInt();
                        //  int colum = sc.nextInt();
                        //  int [] []number =new int[rows][colum];
                        //  for(int i=0;i<rows;i++){
                        //   for(int j=0;j<colum;j++){
                        //     number[i][j] =sc.nextInt();
                           
                        //      }
                        //   }
                          
                        //   for(int i=0;i<rows;i++){
                        //   for(int j=0;j<colum;j++){
                        //    System.out.print(number[i][j]+" ");
                           
                        //     }
                        //    System.out.println();
                        //   }


                        //int [] arr ={10,20,30,1,4,5,4,5};
                        // int sum=0;
                        // for(int i=0;i<arr.length-1;i++){
                        //   sum = arr[i]+arr[i+1]; 
                        //   System.out.printf("(%d,%d)=%d",arr[i],arr[i+1],sum);
                        //   System.out.println(" ");
                        //  // System.out.printf("%d",sum);

                          
                        //  }
                        //   System.out.println("enter the number ");
                        //  int row = sc.nextInt();
                        //  int cols = sc.nextInt();
                        //  int[][] number = new int[row][cols];
                        //  for(int i=0; i<row;i++){
                        //   for(int j=0;j<cols;j++){
                        //     number[i][j]=sc.nextInt();
                          
                        //   }

                        //  }
                        //  int x=sc.nextInt();
                        //  for(int i=0;i<row;i++){
                        //   for(int j =0;j<cols;j++){
                        //     if(x==number[i][j]){
                        //          System.out.print(" x found at location = ("+i+","+j+")");
                        //     }
                        //     System.out.println();

                        //   }
                        //  }

                               //practice question:
                          
                        //    int rows= sc.nextInt();
                        //    int colum =sc.nextInt();
                        //    int sum =0;
                        //    int[][] number = new int[rows][colum];
                        //   for(int i=0;i<rows;i++){
                        //     for(int j=0; j<colum;j++){
                        //       number[i][j]=sc.nextInt();
                        //     }
                             
                        //    }
                        //    for(int i=0;i<rows;i++){
                        //     for(int j=0; j<colum;j++){
                        //        sum = number[i][j]+number[i+1][j+1];
                        //         }
                        //     }
                        //     System.out.println("The sum of array is = "+sum);
                          
                      
                    
                    }
                  }
      
                           
                           
                           



                         
                        
                          
                                        

                 
     
                
                              

                         
                        
   
 
   
       
