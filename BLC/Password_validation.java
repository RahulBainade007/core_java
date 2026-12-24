package BLC;

import java.util.regex.Pattern;

public class Password_validation {
	
	public static void main(String[] args) {
		String s ="John@ksd";
		
	// option no 1
		String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
		
		// option no 2
		
		//Pattern pattern = Pattern.compile(regex);
		
	    //	boolean b = pattern.matcher(s).matches();
		
		boolean matches = s.matches(regex);
		
		if(matches)
			System.out.println("Valid");
		else {
			System.out.println("Invalid");
		}
	}
}
