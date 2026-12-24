package Lambda;

public class main
{
public static void main(String [] args)
{
 int num=Integer.parseInt(IO.readln());
 int x=num;
 int y=num;

 for(int i=1 ; i<=num; i++)
{
    for(int j=1; j<=num*2-1;j++)
    {
       if(j>=x || j<=y)
       {
        System.out.printf("%3c",'*');
       }
       else
       {
        System.out.print(" ");
       }
    

    }
    System.out.println();
    
}
}
}
