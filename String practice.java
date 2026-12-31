public class StringPractice {

    public static void main(String[] args) {
        String text = "Hello Sachin";

        // 1. Basic String Methods
        System.out.println("Original: " + text);
        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Character at index 1: " + text.charAt(1));
        System.out.println("Substring (0 to 5): " + text.substring(0, 5));
        System.out.println("Contains 'Java': " + text.contains("Java"));
        System.out.println("Replace: " + text.replace("Java", "World"));

        // 2. String Comparison
        String s1 = "Java";
        String s2 = "java";
        System.out.println("Equals: " + s1.equals(s2));
        System.out.println("Equals Ignore Case: " + s1.equalsIgnoreCase(s2));

        // 3. Reverse a String
        System.out.println("Reversed: " + reverseString("Programming"));

        // 4. Palindrome Check
        System.out.println("Is 'madam' palindrome? " + isPalindrome("madam"));

        // 5. Count Vowels
        System.out.println("Vowel count in 'Education': " + countVowels("Education"));
    }

    // Reverses a string using StringBuilder
    public static String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    // Checks if a string reads the same forward and backward
    public static boolean isPalindrome(String str) {
        String reversed = reverseString(str);
        return str.equalsIgnoreCase(reversed);
    }

    // Counts total vowels (a, e, i, o, u) in a string
    public static int countVowels(String str) {
        int count = 0;
        String lower = str.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }
}
