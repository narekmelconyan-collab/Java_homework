import java.util.Scanner;

/**
 * Utility class containing a set of string-processing methods
 * implemented with {@link String} and {@link StringBuilder}.
 * The {@link #main(String[])} method demonstrates each of them.
 */
public class StringUtil {

    /**
     * Concatenates any number of parameters of any type into a single string.
     *
     * @param params the values to concatenate (each is converted with {@code String.valueOf})
     * @return a string made of all parameters joined in order
     */
    public static String concat(Object... params) {
        StringBuilder sb = new StringBuilder();
        for (Object p : params) {
            sb.append(p);
        }
        return sb.toString();
    }

    /**
     * Splits the given text by spaces and prints every word on a separate line.
     *
     * @param obj the text to split; must not be {@code null}
     */
    public static void newLine(String obj){
        String[] words = obj.split(" ");
        for (String word : words) {
            System.out.println(word);
        }
    }

    /**
     * Reverses the given string.
     *
     * @param obj the string to reverse; must not be {@code null}
     * @return a new string with the characters in reverse order
     */
    public  static String Reverse(String obj){
        StringBuilder reversing = new StringBuilder(obj);
        reversing = reversing.reverse();
        return reversing.toString();
    }

    /**
     * Counts how many times a token occurs in a line.
     * Occurrences are non-overlapping.
     *
     * @param line  the text to search in
     * @param token the substring to look for; must not be empty
     * @return the number of non-overlapping occurrences of {@code token} in {@code line}
     */
    public static int countSubString(String line, String token){
        int count = 0;
        int index = line.indexOf(token);

        while (index != -1) {
            count++;
            index = line.indexOf(token, index + token.length());
        }
        return count;
    }

    /**
     * Converts the given string to upper case using {@link String#toUpperCase()}.
     *
     * @param obj the string to convert; must not be {@code null}
     * @return the upper-case version of the string
     */
    public static String toUpperCaseString(String obj){
        return obj.toUpperCase();
    }

    /**
     * Converts a {@link StringBuilder} content to upper case in place.
     * Only Latin letters {@code 'a'-'z'} are converted.
     *
     * @param obj the builder to modify; must not be {@code null}
     * @return the same builder instance, with lower-case Latin letters converted to upper case
     */
    public static StringBuilder toUpperCaseStringBuilder(StringBuilder obj){
        for(int i = 0; i < obj.length(); i++){
            if(obj.charAt(i) >= 'a' && obj.charAt(i) <= 'z'){
                char temp = (char) (obj.charAt(i) - 32);
                obj.setCharAt(i, temp);
            }
        }
        return obj;
    }

    /**
     * Pads the given string on the right with {@code '*'} characters
     * until its length reaches 20. A string that is already 20 characters
     * or longer is returned unchanged.
     *
     * @param obj the string to pad; must not be {@code null}
     * @return the padded string
     */
    public static String words(String obj){
        while(obj.length() < 20){
            obj += "*";
        }
        return obj;
    }

    /**
     * Removes every {@code 'a'} character from the given string.
     *
     * @param obj the source string; must not be {@code null}
     * @return a new string without the letter {@code 'a'}
     */
    public static String replace(String obj){
        obj = obj.replace("a", "");
        return obj;
    }

    /**
     * Removes {@code 'a'} characters from the given {@link StringBuilder} in place.
     * <p>
     * Note: the index is not decremented after {@code deleteCharAt}, so when two
     * {@code 'a'} characters are adjacent, the second one is skipped.
     *
     * @param obj the builder to modify; must not be {@code null}
     * @return the same builder instance after removal
     */
    public static StringBuilder replace(StringBuilder obj){
        for (int i = 0; i < obj.length(); i++){
            if(obj.charAt(i) == 'a'){
                obj.deleteCharAt(i);
            }
        }
        return obj;
    }

    /**
     * Replaces every {@code 'a'} character with {@code '*'}.
     *
     * @param obj the source string; must not be {@code null}
     * @return a new string where each {@code 'a'} is replaced by {@code '*'}
     */
    public static String replacing_a(String obj){
        return obj.replace("a", "*");
    }

    /**
     * Finds the longest word in a sentence. Words are separated by spaces,
     * and the characters {@code '.'}, {@code ','} and {@code ':'} are ignored.
     * If several words have the same maximum length, the first one is returned.
     *
     * @param obj the sentence to analyse; must not be {@code null}
     * @return the longest word without punctuation
     */
    public static String maxWord(String obj){
        String maxW = "";
        String[] text = obj.split(" ");
        for (int i = 0; i < text.length; i++) {
            text[i] = text[i].replace(".", "");
            text[i] = text[i].replace(",", "");
            text[i] = text[i].replace(":", "");
        }
        for (String s : text) {
            if (maxW.length() < s.length()) {
                maxW = s;
            }
        }
        return maxW;
    }

    /**
     * Finds the index of the first occurrence of a character in a string.
     *
     * @param obj the string to search in; must not be {@code null}
     * @param c   the character to look for
     * @return the zero-based index of the first occurrence, or {@code -1} if not found
     */
    public static int symbol_count(String obj, char c){
        int index = -1;
        for(int i = 0; i < obj.length(); i++){
            if(obj.charAt(i) == c){
                index = i;
                break;
            }
        }
        return index;
    }

    //stringov
    /**
     * Prints the substring from the beginning of the line up to and including
     * the character at index {@code n} ({@link String} version).
     * Prints {@code "Wrong index"} if the line is {@code null} or {@code n}
     * is outside the range {@code 0..line.length()-1}.
     *
     * @param line the source string
     * @param n    the last index (inclusive) of the substring
     */
    public static void printSubLine(String line, int n) {
        if (line == null || n < 0 || n >= line.length()) {
            System.out.println("Wrong index");
            return;
        }
        String sub = line.substring(0, n + 1);
        System.out.println(sub);
    }

    /**
     * Splits a sentence by commas and returns the longest part
     * after trimming leading and trailing whitespace.
     * If several parts have the same maximum length, the first one is returned.
     *
     * @param sentence the comma-separated sentence
     * @return the longest trimmed part, or an empty string if the input is {@code null} or empty
     */
    public static String findLongest(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return "";
        }

        String[] parts = sentence.split(",");
        String longest = "";

        for (String part : parts) {
            String word = part.trim();
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    // StringBuilderov
    /**
     * Prints the substring from the beginning of the builder up to and including
     * the character at index {@code n} ({@link StringBuilder} version).
     * Prints {@code "Wrong index"} if the builder is {@code null} or {@code n}
     * is outside the range {@code 0..line.length()-1}.
     *
     * @param line the source builder
     * @param n    the last index (inclusive) of the substring
     */
    public static void printSubLine(StringBuilder line, int n) {
        if (line == null || n < 0 || n >= line.length()) {
            System.out.println("Wrong index");
            return;
        }
        String sub = line.substring(0, n + 1);
        System.out.println(sub);
    }

    /**
     * Checks that a string is neither {@code null} nor empty.
     * A string containing only whitespace is considered non-empty.
     *
     * @param str the string to check
     * @return {@code true} if {@code str} is not {@code null} and its length is greater than 0
     */
    public static boolean isNotNullAndNotEmpty(String str) {
        return str != null && !str.isEmpty();
    }

    /**
     * Entry point. Demonstrates all the methods of this class, one numbered
     * exercise at a time. Exercise 6 reads a word from the console.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        //arajadranq 1
        System.out.println("Expression 1");
        System.out.println(concat("hello", "world"));        // helloworld
        System.out.println(concat(1, 2, "hello"));           // 12hello
        System.out.println(concat("1", 2, "hello"));         // 12hello
        System.out.println(concat("hello", 1, 2, "world"));  // hello12world

        //arajadranq 2
        System.out.println("\nExpression 2");
        String livingPlace = "We are living in Armenia\n";
        newLine(livingPlace);

        //arajadranq 3
        System.out.println("\nExpression 3");
        String word = "sample";
        System.out.println(Reverse(word));

        //arajadranq 4
        System.out.println("\nExpression 4");
        String token = "in", line = "We are living in an yellow submarine. We don't  have anything";
        System.out.println(countSubString(line, token));

        //arajadranq 5
        System.out.println("\nExpression 5");
        //String
        System.out.println(toUpperCaseString("hello World"));
        //StringBuilder
        System.out.println(toUpperCaseStringBuilder(new StringBuilder("hello world")));

        //arajadranq 6
        System.out.println("\nExpresion 6");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write the word");
        String Word = scanner.nextLine();
        System.out.println(words(Word));
        scanner.close();

        //arajadranq 7
        System.out.println("\nExpression 7");
        //String
        System.out.println(replace("We are living in an yellow submarine. We don't  have anything"));
        //StringBuilder
        System.out.println((replace(new StringBuilder("We are living in an yellow submarine. We don't  have anything"))));

        //arajadranq 8
        System.out.println("\nExpression 8");
        System.out.println(replacing_a("We are living in an yellow submarine. We don't  have anything"));

        //arajadranq 9
        System.out.println("\nExpression 9");
        System.out.println(maxWord("We are living in an yellow submarine. We don't  have anything"));

        //arajadranq 10
        System.out.println("\nExpression 10");
        int index = symbol_count("We are living in an yellow submarine. We don't  have anything", 'a');
        if (index == -1)
            System.out.println("Index not found");
        System.out.println("Index " + index);

        //arajadranq 11
        System.out.println("\nExpression 11");
        String s = "Hello, World!";
        StringBuilder sb = new StringBuilder("Hello, World!");
        printSubLine(s, 4);
        printSubLine(sb, 4);

        //arajadranq 12
        System.out.println("\nExpression 12");
        System.out.println(isNotNullAndNotEmpty("Hello")); // true
        System.out.println(isNotNullAndNotEmpty(""));      // false
        System.out.println(isNotNullAndNotEmpty(null));    // false
        System.out.println(isNotNullAndNotEmpty("   "));   // true

        //arajadranq 13
        System.out.println("\nExpression 13");
        String actual = "We, are, living, in an, yellow, submarine, We don't,  have anything";
        System.out.println(findLongest(actual)); // have anything
    }
}