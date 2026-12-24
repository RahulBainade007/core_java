// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public static void main(String[] ram) {
    Scanner sc=new Scanner(System.in);
    int a,b,add,no1,no2;
     System.out.printf("enter 1st number=");
         a=sc.nextInt();
        System.out.printf("enter 2nd number=");
         b=sc.nextInt();
        
         add= a + b;
        System.out.printf("The addtion is="+add);
        
       System.out.println("\n");
         System.out.printf("Enter First number=");
          no1=sc.nextInt();
          System.out.printf("Enter second number=");
          no2=sc.nextInt();
          if(no1>no2)
          {
               System.out.printf("no1 is largest");
          }
          else
           System.out.printf("no2 is largest");
        
    }
}