import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
class program2
{
    public static void main (String []args)throws IOException
    {
        InputStreamReader isr =new InputStreamReader(System.in);
        BufferedReader br=new BufferedReader(isr);
        System.out.print("Enter number 1:-");
        int num1=Integer.parseInt(br.readLine());
        System.out.print("Enter number 2:-");
        int num2 =Integer.parseInt(br.readLine());
        num1=num1+num2;
        System.out.print("Addition is :-"+num1);
    }
}