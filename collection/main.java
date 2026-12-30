package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class main
{
    public static void main(String [] args)
    {
     int n=Integer.parseInt(IO.readln());
     
     ArrayList<Student> studentlist=new ArrayList<Student>();
     
     for(int i=0;i<n;i++)
     {
    	 int roll=Integer.parseInt(IO.readln());
    	 String name=IO.readln();
    	 Student s=new Student(roll, name);
    	 studentlist.add(s);
     }
     Collections.sort(studentlist);
     
     for (Student student : studentlist) 
     {
	    student.dispaly();	
	}
    }
    
}
class Student implements Comparable<Student>
{
 private int rollNumber;
 private String studentName;
 
	public Student(int rollNUmber, String studentName) {
	super();
	this.rollNumber = rollNUmber;
	this.studentName = studentName;
}

	@Override
	public int compareTo(Student other) {
	   return Integer.compare(this.rollNumber, other.rollNumber);
	}
	public  void dispaly()
	{
		IO.println("Roll Number: "+rollNumber+", student Name: "+studentName);
	}
	
}
class Solution {
    public String removeDuplicates(String s) {

      Set<Character> set=new HashSet<Character>();

      for (Character ch : s.toCharArray()) 

      {

	    if(set.contains(ch))

	    {

	    	set.remove(ch);

	    }

	    else

	    {

	    	set.add(ch);

	    }

     	}

       StringBuilder output=new StringBuilder();

       
       for(char z: set)

       {
    	   output.append(z);

       }
    

       return output.toString();

    } 


}