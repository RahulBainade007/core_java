package A_DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;
class Solution {
    public int longestPalindrome(String s) {
        
    	HashMap<Character, Integer> map= new HashMap<Character, Integer>();
    	
      char arr[]=s.toCharArray();
      
     for(int i=0;i<s.length();i++)
      {
		 if(map.containsKey(s.charAt(i)))
		 {
			 map.put(s.charAt(i),map.get(s.charAt(i))+1);
		 }
		 else
		 {
			 map.put(s.charAt(i), 1);
		 }
	  }
      
      int sum=0;
    for (int value : map.values()) 
        {
           if( value %2==0)
         {
        	   sum=sum+value;
          }
           else
           {
        	   sum=sum+(value-1)
           }
		}
    if(sum<s.length())
    {
    	sum++;
    }
    	
    	
    	return sum;
    }
}