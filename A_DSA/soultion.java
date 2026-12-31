package A_DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
class Solution {
    public boolean isHappy(int n) {

      

        while(n >= 9)
        {
           

            int sum = 0;

            while(n > 0)
            {
                int digit = n % 10;

                sum = sum+ digit;

                n = n / 10;
            }

            n = sum;
        }

        return true;
    }
}