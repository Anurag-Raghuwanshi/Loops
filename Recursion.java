//import java.util.Scanner;
//import java.util.HashSet;
 public class Recursion{

//     public static void print(int n) {
//       if(n==0){
//          System.out.println(n);
//          return;
//       }
      
//      System.out.println(n);
//      print(n-1);
//    return;
//     }
     //  public  static int maxBottlesDrunk(int numBottles, int numExchange) {   
   //      // 1. कुल पी गई बोतलों को ट्रैक करता है।
   //      int totalDrunk = numBottles;
        
   //      // 2. खाली बोतलों को ट्रैक करता है, जो शुरू में पी गई बोतलों के बराबर है।
   //      int emptyBottles = numBottles;
        
   //      // जब तक हमारे पास विनिमय के लिए पर्याप्त खाली बोतलें हैं (numExchange से अधिक या बराबर)।
   //      while (emptyBottles >= numExchange) {
            


   //          // 3. विनिमय से प्राप्त होने वाली नई भरी बोतलें।
   //          // '/' ऑपरेटर Java में पूर्णांक भाग (integer division) करता है।
   //          int newFullBottles = emptyBottles / numExchange;
            
   //          // 4. विनिमय के बाद शेष बची हुई खाली बोतलें।
   //          // '%' ऑपरेटर शेष (remainder) देता है।
   //          int remainingEmpty = emptyBottles % numExchange;
            
   //          // 5. कुल पी गई बोतलों में नई भरी बोतलें जोड़ें।
   //          // (हम मानते हैं कि हमें जैसे ही बोतल मिलती है, हम उसे पी लेते हैं)
   //          totalDrunk += newFullBottles;
            
   //          // 6. खाली बोतलों की संख्या को अपडेट करें।
   //          // नई खाली बोतलें = पिछली शेष + नई पी गई बोतलों से मिली खाली बोतलें।
   //          emptyBottles = remainingEmpty + newFullBottles;
   //      }
        
    //      // अंतिम परिणाम वापस करें।
   //      return totalDrunk;
   //  }



// public static int numWaterbottel(int numofbottels , int exchnumofbottel){
//          int  totaldrunkbottel = numofbottels;
//          int emptybottels =  numofbottels;
//          while(emptybottels>=exchnumofbottel);{
//          int newfullbottel = emptybottels/exchnumofbottel;
//          int remainingempty = emptybottels%exchnumofbottel;
//          totaldrunkbottel+=newfullbottel;
//          emptybottels = newfullbottel+ remainingempty;
//          }
//          return totaldrunkbottel;
//       }

   // public static  int callguest (int n ){
   //    if(n<=1){
   //       return 1 ;
   //    }
   //    int Insingle = callguest(n-1);
   //    int Inpair =   (n-1) * callguest(n-2);
   //    return Insingle + Inpair ; 
   // }


   // public static int placetiles(int  n ,int m){
   //    if(n==m){
   //       return 2;
   //    }
   //    if(n<m){
   //       return 1;
   //    }
   //    int vertically = placetiles(n-m, m);
   //    int horizontally = placetiles(n-1, m);
   //    return vertically + horizontally;
   //  }
   //     public static int findpath(int i, int j ,int n , int  m){
   //      if(i == n || j==m){
   //       return 0;
   //     }
   //    if(i== n-1 && j== m-1){
   //       return 1;
   //    }
   //    int downward = findpath(i+1, j, n, m);
   //    int rightside = findpath(i, j+1, n, m);
   //    return downward + rightside;
   // }


//    public static void prnntperm(String str , String permutation ){
//       if(str.length()==0 ){
//          System.out.println(permutation);
//          return ; 
//       }
//   for(int i =0 ; i<str.length();i++){ 
//     char currChar = str.charAt(i);
//     String newstr = str.substring(0, i)+str.substring(i+1);
//    prnntperm(newstr,permutation+currChar);
//   }
//  }


   // public static String [] alphabet = {"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
   // public static void findAlpNum(String str, int idx, String newString){
   // if(idx == str.length()){
   //    System.out.println(newString);
   //    return ;
   // }
   // char currChar = str.charAt(idx);
   //  String valueofAlp = alphabet[currChar-'0'];
   //  for(int i = 0; i<valueofAlp.length();i++){
   //  findAlpNum(str, idx+1, newString+valueofAlp.charAt(i));
   // }
   //  }
  // public static String[] kepayd  = {".","abc", "def","ghi","jkl","mno","pqrs","tu","vwx", "yz"};
  // public static void printcomb(String str , int idx , String combination){
  //   if(idx == str.length()){
  //   System.out.println(combination);
  //     return;
  //   } 
  //   char currChar = str.charAt(idx);
  //   String mapping = kepayd[currChar - '0'];
  //   for(int i=0 ; i<mapping.length(); i++){
  //     printcomb(str, idx+1, combination+mapping.charAt(i));
  //   }
  // }
// public static void subsequence(String str, int idx ,String newstring, HashSet<String> set){
//    if(idx ==str.length() ){
//       if(set.contains(newstring)){
//          return;
//       } 
//       else {
//       System.out.println(newstring);
//       set.add(newstring);
//       return;
//    }
//    }
//    char currchar  = str.charAt(idx);
//    // Agr bo ana chahta ha 
//    subsequence(str, idx+1, newstring+currchar,set);
//    // Agr bo nhi ana chahta
//    subsequence(str, idx+1, newstring,set);
// } 


 
   // public static  boolean [] map = new boolean[26];
   // public static void moveaAllx(String str , int idx ,int count ,String newstring){
   // if(idx == str.length()){
   //    for(int i=0; i<count ; i++){
   //      newstring += 'x';
   //    }
   //    System.out.println("Move all X in the last position  of index is = "  + newstring);
   //    return;
   // }
   //  char currchar  = str.charAt(idx);
   // if(currchar == 'x'){
   //  count++;
   //  moveaAllx(str, idx+1,count, newstring);
   //  }else{
   //    newstring+=currchar;
   //    moveaAllx(str, idx+1, count, newstring);
   //  }
   // }
   
         //  public static int nthFibonaci(int n ){
         //    if(n==0 || n<0 || n==1 ){
         //       return n;
         //    }
              
         //  return nthFibonaci(n-1) + nthFibonaci(n-2);

         //  } 

   
//   public static void removeDuplication(String str , int idx,  String newstring){
//    if(idx == str.length()){
//       System.out.println(newstring);
//       return;
//    }
//    char currchar  = str.charAt(idx);
//   if(map[currchar -'a']){
//    removeDuplication(str, idx+1, newstring);
//   }
//   else{
//    newstring+=currchar;
//    map[currchar-'a']=true;
//       removeDuplication(str, idx+1, newstring);
//   }
//   }



//  public static boolean isSorted(int arr [], int idx ){
//         if(idx==arr.length-1){
//             return  true ;
//         }
//        if(arr[idx]<arr[idx+1]){
//        return  isSorted(arr, idx+1);
//        }else{
//          return false;
//        }

//  }


   // public static int first = -1;
   // public static int last = -1; 
   // public static void findOccurence(String str, int idx , char element){
   //        if (idx == str.length()) {
   //          System.out.println(first);
   //          System.err.println(last);
   //          return;
   //        }
   //    char currchar = str.charAt(idx);
   //    if(currchar == element){
   //       if(first==-1){
   //          first=idx;
   //       }else{
   //          last = idx;
   //       }
   //    }
   //     findOccurence(str, idx+1, element);
   // }





   // public static void printRev(String str, int idx ){
   //    if(idx==0){
   //       System.out.println(str.charAt(idx));
   //       return;
   //    }
        
   //    System.out.println(str.charAt(idx));
   //    printRev(str, idx-1);
   // }


         // public static void towerofHanoi(int n, String src ,String hel , String dest ){
                  //    if(n==1){
                  //       System.out.println(" transfer disk "+ n + "from " + src + " to" + dest );
                  //       return; 
                  //    }
                  // towerofHanoi(n-1, src, dest, hel);
                  // System.out.println(" transfer disk "+ n + "from " + src + " to" + dest );
                  // towerofHanoi(n-1, hel, src, dest);

         // }
     


         //       public static int calcPower(int x, int n){
         //     if(n==0 ){
         //        return 1;
         //     } if(x==0){
         //        return 0;
         //     }
         //   int npowernm1 = calcPower(x, n-1);
         //   int npowern = x*npowernm1;
         //   return npowern;   
         //     }
   


    public static void main(String[]args){

   //    int x =2 , n=6;
   //   System.out.println(calcPower(x, n));



      //  int n = 3;
      //  towerofHanoi( n , " S "," H ", " D ");


      // String str = "abcd";
      // printRev(str, str.length()-1);

      //  String str = "abaacdaefaah";
      //  findOccurence(str,0, 'a');

         // int arr [] = {1,2,3,4,5,6};
         // System.out.println(isSorted(arr, 0));
       
         //   String str = "abbccda";
         //   removeDuplication(str, 0, " ");
            
         // int n = 2;
         // System.out.println(" The " + n + " fibonaci number is " + nthFibonaci ( n ));

         // String str ="axbcxxd";
         // moveaAllx(str, 0, 0, " ");

         // String str = "aaa";
         // HashSet<String>set = new HashSet<>();
         // subsequence(str, 0, " ",set);

        // Scanner sc = new Scanner(System.in);
        
        //  String  str = "4";
        //  printcomb(str, 0, " ");
      //   String str =  "9";
      //   findAlpNum(str, 0," ");
   //    String str = "abc";
   //   prnntperm(str, " ");
        
      //   int n = 3, m = 3;
      //   int totalpath = findpath(0, 0, n, m);
      //   System.out.println("Grid Size: " + n + "x" + m);
      //   System.out.println("Total Unique Paths: " + totalpath);

      // int n = 4, m=2;
      // System.out.println(placetiles(n, m));
      // int n = 4;
      // System.out.println(callguest(n));
      
      // int numofbottels = 9;
      // int exchnumofbottel = 3;
      // System.out.println(maxBottlesDrunk(numofbottels,exchnumofbottel));
  
      //  int n = 10 ;
      //  print(n);
      
      
     }
   }
