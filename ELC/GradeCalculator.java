package ELC;

import BLC.Student;

public class GradeCalculator {

	public static void main(String[] args) {

int marks=Integer.parseInt(IO.readln("Enter your marks :- "));
String result=Student.calculateGrade(marks);

IO.println("Result : "+result);

	}

}
