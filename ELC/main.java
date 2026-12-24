
package ELC;
import BLC.TwoDigitsSum;


public class main {

	public static void main (final String [] args) {
		
		
         int num=Integer.parseInt(IO.readln("Enter Number :-"));
		
		int sum = TwoDigitsSum.getSumOfDigits(num);
        
		IO.println("sum is : "+sum);
	}

}
