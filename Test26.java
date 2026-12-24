public class Test26 extends Thread
{
public static void main(String argv[])
{
Test26 b = new Test26();
b.run();
b.start();
} 
public void start()
{
for (int i = 0; i < 10; i++)
{
System.out.println("Value of i = " + i); 
}  
}
}