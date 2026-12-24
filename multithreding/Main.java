package multithreding;
import java.util.*;

public class Main {
    public static void main(String[] args) {
      
    int size=Integer.parseInt(IO.readln().trim());
    int arr[] =new int[size];
    
    for(int i=0;i<size;i++)
    {
        arr[i]=Integer.parseInt(IO.readln().trim());
    }
     int element=Integer.parseInt(IO.readln().trim());
     int index=Integer.parseInt(IO.readln().trim());
        
    }
    public static void main(int arr[], int element,int index)
    {
       //  int i=0;
    	int j=0;
        int [] newArray=new int[arr.length+1];
        for(int i=0;i<arr.length/2+1;i++)
        {
        	if(i==index)
        	{
        		newArray[i]=element;
        		j++;
        	}
             
        	else
        		{
        		newArray[j]=arr[i];
        		j++;
        		}           
        }
        
        for(int i=arr.length/2+1;i<newArray.length;i++)
        {
        	newArray[j]=arr[i];
        }
       
    }
}