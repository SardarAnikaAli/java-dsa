
public class ValidPalindrome
{
    static boolean isPalindrome(String s)
    {
        int left = 0;
        int right = s.length() - 1;
        while (left < right)
        {
            // Compare characters at both ends
            if (s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            // Move pointers towards the center
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args)
    {
        String s = "level";
        System.out.println("Input: " + s);
        System.out.println("Is palindrome? " + isPalindrome(s));
    }
}
