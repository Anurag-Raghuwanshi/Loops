import java.util.*;
 
 
 public class Strings{
    
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
       //  System.out.println("Enter your name");
        // String name = sc.nextLine();
    //    // System.out.println("your name is "+ name);
        
       // System.out.println(name.length());
       // System.out.println(name.toLowerCase());
       // System.out.println(name.toUpperCase());
       //  System.out.println(name.trim()); 
       // System.out.println(name.substring(4));
       // System.out.println(name.substring(2,4));
       // System.out.println(name.replace('a','s'));
        //System.out.println(name.startsWith("anu"));
       // System.out.println(name.endsWith("anu"));
       // System.out.println(name.charAt(4));
        //System.out.println(name.indexOf(" "));
       // System.out.println(name.indexOf("g",2));
       // System.out.println(name.lastIndexOf("r",6));
      //  System.out.println(name.equals("anu"));
       // System.out.println(name.equalsIgnoreCase("anu"));
       //System.out.println("All about string is done");
       // System.out.println("string is tricky  but not impossible to learn beacause hard work do everything");
           


          //charAt string
        
          //for(int i=0;i<name.length();i++){
        //    System.out.println(name.charAt(i));
        //    System.out.println(name.toLowerCase());
        //    //System.out.println(name.toUpperCase());
        //     System.out.println(name.trim());
          //  System.out.println(name.substring(2,4));

          // for compare the string condition is 
          //1 string1>string2 = + value
          //2 string1 == string2 = 0
          //3 string1<string2 = - value
          // String name1 ="Anurag";
          // String name2="anurag";
          // if(name1.compareTo(name2)==0){
          //   System.out.println("String is equal");
          // }else{
          //   System.out.println("String is not  equal");
          // }



           // Substring()
          // String num = "Anurag raghuwanshi is a engineer";
          // System.out.println(num.substring(7,18));





                  

           
                           // SetBuilder string

                          // StringBuilder sb = new StringBuilder("anurag");
                            //System.out.println(sb);
        // charAt(0) ksisi bhi index ke character ko print krne ke liya
                            //System.out.println(sb.charAt(0));
                          

        // setcharAt(0,p) esko use kte ha kisi bhi index ke chracter ki jagah repalce krke dusra character dalna ke liya
                            // sb.setCharAt(2, 'n');
                            // System.out.println(sb);

        // 1 inset(0,p) esoko hum use krte ha string ma naya character badhnae ke liya or esse index bhin badh jata ha 
                            //  sb.insert(0,'a');
                            //  System.out.println(sb);
        //2 delete(0,p) esko hu use krte ha string ma se koi bhi character dlete krne ke liya aur index ko km kerne ke liya 
                              // sb.delete(0, 3);
                              //  System.out.println(sb);
        // 3 append("e") esko hum use krte ha string me naya character add krne ke liya 
                    //  StringBuilder sb = new StringBuilder("a");
                    //           sb.append("n");
                    //           sb.append("u");
                    //           sb.append("r");
                    //           sb.append("a");
                    //           sb.append("g");
                    //           System.out.println(sb);
                    //           System.out.println(sb.length());


                         // question no:1 from apna college  = for reversing the string
                            StringBuilder sb = new StringBuilder("Engineer");
                            for(int i=0;i<sb.length()/2;i++){
                              int front = i;
                              int back = sb.length()-1-i;
                              char frontchar = sb.charAt(front);
                              char backchar = sb.charAt(back);

                              // sb.setCharAt(front,backchar);
                              // sb.setCharAt(back,frontchar);

                            }
                            System.out.println(sb);
                            
                          }

                          
                         
        }    
