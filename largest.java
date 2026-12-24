import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class largest 
{
    public static void main(String[] args) throws IOException
    {
        InputStreamReader isr =new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.println("Enter 3 values:");
        int n1=Integer.parseInt(br.readLine());
        int n2=Integer.parseInt(br.readLine());
        int n3=Integer.parseInt(br.readLine());

        if(n1>n2 && n1>n3)
        {
            System.out.println(n1 + "is largest");

        }
        else if (n2>n1 && n2>n3)
         {
            System.out.println(n2+"is largest");
            
        }
        else
        {
            System.out.println(n3+"  is largest");
        }
    
    }
}