package ELC;

import BLC.Calculator;

public class ArithmeticCalculator {

	public static void main(String[] args) {
		
		
		int num1=Integer.parseInt(IO.readln("Enter Digit 1:- "));
		int num2=Integer.parseInt(IO.readln("Enter Digit 2:- "));
		
		int add=Calculator.add(num1 , num2);
        IO.println("Addtion is : "+add);
        int sub=Calculator.sub(num1 , num2);
        IO.println("subtarction is : "+sub);
        int mul=Calculator.mul(num1 , num2);
        IO.println("Multiplication: "+mul);
        int div=Calculator.div(num1 , num2);
        IO.println("Divison is : "+div);
	}

}
