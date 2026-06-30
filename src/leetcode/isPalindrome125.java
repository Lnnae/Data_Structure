package leetcode;

import java.util.Locale;

/**
 * @author 韩伟庆
 * @data 2026/6/24
 */
/*
* 输入:   s = "A man, a plan, a canal: Panama"
        输出：true
        解释："amanaplanacanalpanama" 是回文串。
* */
public class isPalindrome125 {
    public boolean isPalindrome(String s) {
        String s1 = s.toLowerCase();

        int left=0,right=s.length()-1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s1.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s1.charAt(right))) {
                right--;
            }
            if (s1.charAt(left) != s1.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}