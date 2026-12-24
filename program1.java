import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
class program1 
{
    public static void main(String []args )throws IOException
    {
        InputStreamReader isr=new InputStreamReader(System.in);
        BufferedReader br=new BufferedReader(isr);
        System.out.print("Enter name of student:-");
        String str =br.readLine();
        System.out.print("Enter age of student:-");
        int age =Integer.parseInt(br.readLine());
        System.err.print("Enter gender letter  of student :-");
        char gender =(char)br.read();
        System.out.println("display data");
        System.out.println("the name of student is:-"+str);
        System.out.println("age is:-"+age);
        System.out.println("The gender letter is :-"+gender);

    }
}