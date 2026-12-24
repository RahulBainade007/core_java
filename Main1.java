public class Main1
{
    public static void main(String [] args)
    {

        int num=Integer.parseInt(IO.readln());
        int x=1;
        int y=num*2-1;
        for(int i=1; i<=num*2-1;i++)
        {
            for(int j=1; j<=num*2-1;j++)
            {
            if(j<=x || j>=y)
            {
                System.out.printf("%3c",'*');
            }
            else
            {
                System.out.printf("%3c",' ');
            }
            }
            x++;
            y--;
            System.out.println();
        }
    }
}