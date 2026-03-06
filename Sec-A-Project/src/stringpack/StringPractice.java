/*
String methods
1. length() - returns the length of the string
2. charAt(int index) - returns the character at the specified index
3. substring(int beginIndex, int endIndex) - returns a new string that is a substring of this string
4. toUpperCase() - converts all characters in the string to uppercase
5. toLowerCase() - converts all characters in the string to lowercase
6. trim() - removes leading and trailing whitespace from the string
7. equals(Object obj) - compares this string to the specified object
8. equalsIgnoreCase(String anotherString) - compares this string to another string, ignoring case
9. contains(CharSequence s) - returns true if this string contains the specified sequence of char values
10. replace(CharSequence target, CharSequence replacement) - replaces each substring of this string that matches the literal target sequence with the specified literal replacement sequence
11. split(String regex) - splits this string around matches of the given regular expression
12. indexOf(String str) - returns the index within this string of the first occurrence of
*/
package stringpack;

public class StringPractice {
    public static void main(String[] args) {
        String str = "  Hello, World!!!   ";
        // Length of the string
        int length = str.length();
        System.out.printf("\nLength of the string(%s) :%d ", str, length);

        // to upper case String upperStr = str.toUpperCase();
        System.out.printf("\nUpper case of the str`ing(%s) :%s ", str, str.toUpperCase());
        // to lower case
        System.out.printf("\nLower case of the string(%s) :%s ", str, str.toLowerCase());
        // trim
        System.out.printf("\nTrimmed string(%s) :%s ", str, str.trim());

        // contains !!
        System.out.printf("\nDoes the string(%s) contain '!!!!' ? :%b ", str, str.contains("!!!!"));

        // replace "!!!" with "***********"
        System.out.printf("\nReplace '!!!' with '***********' in the string(%s) :%s ", str,
                str.replace("!!!", "***********"));

        // equals " Hello, World!!! " and "Hello, World!!!"

        System.out.printf("\nDoes the string(%s) equal 'Hello, World!!!' ? :%b ", str, str.equals("Hello, World!!!"));
        System.out.printf("\nDoes the string(%s) equal '   Hello, World!!!   ' ? :%b ", str,
                str.equals("  Hello, World!!!   "));
        // split the string by ","
        String[] splitStr = str.split(",");
        System.out.printf("\nSplit the string(%s) by ',' :%s ", str, java.util.Arrays.toString(splitStr));
        // count the vowels in the string
        System.out.printf("\nNumber of vowels in the string(%s) :%d ", str, countVowels(str));
        // check if the string is a palindrome
        String palindromeStr = "peep";// markram ,peep,noon, madam, level, rotor, racecar
        System.out.printf("\nIs the string(%s) a palindrome ? :%b ", palindromeStr, IsPalindrome(palindromeStr));
    }

    public static int countVowels(String str) {
        int count = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            // char ch = Character.toLowerCase(str.charAt(i));
            char ch = str.charAt(i);
            // if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            // count++;
            // }
            switch (ch) {
                case 'a', 'e', 'i', 'o', 'u':
                    count++;
                    break;
            }
        }
        return count;
    }

    public static boolean isPalindromeBruteForce(String str) {
        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedStr += str.charAt(i);
        }
        return str.equalsIgnoreCase(reversedStr);
    }

    public static boolean IsPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
