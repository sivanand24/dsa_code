import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StringBasedProblem {
    //ramson note problem
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] count = new int[26];
        for(char c : magazine.toCharArray()){
            count[c - 'a']++;
        }
        for(char c : ransomNote.toCharArray()){
            if(count[c - 'a'] == 0){
                return false;
            }
            count[c - 'a']--;
        }
        return true;
    }
    //find unique character in the string
    public int firstUniqChar(String s) {
        int[] count = new int[26];
        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }
        for(int i = 0; i <s.length(); i++){
            if(count[s.charAt(i) - 'a']== 1){
                return i;
            }
        }
        return -1;
    }
    //length of the last word
    public int lengthOfLastWord(String s) {
        int i = s.length() -1;
        while( i>=0 && s.charAt(i) == ' '){
            i--;
        }
        int j = i;
        while( j>=0 && s.charAt(j) != ' '){
            j--;
        }
        return i -j;
    }
    // Roman to Integer
    public int romanToInt(String s) {
        HashMap<Character ,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int total = 0;
        for(int i = 0; i < s.length(); i++){
            if(i + 1 < s.length() && map.get(s.charAt(i)) < map.get(s.charAt(i + 1))){
                total = total - map.get(s.charAt(i));
            }
            else {
                total = total + map.get(s.charAt(i));
            }
        }

        return total;
    }
    //2697. Lexicographically Smallest Palindrome
    public String makeSmallestPalindrome(String s) {
        char[] cs = s.toCharArray();
        int i = 0;
        int j = cs.length -1;
        while(i <j){
            cs[i] = cs[j] = (char) Math.min(cs[i], cs[j]);
            i++;
            j--;
        }
        return new String(cs);
    }
    //robot return to origin
    public boolean judgeCircle(String moves) {
        int y =0;
        int x = 0;
        for(char c :moves.toCharArray()){
            if( c == 'U') y++;
            else if(c == 'D') y--;
            else if(c == 'L') x--;
            else if(c == 'R') x++;
        }
        return y == 0 && x == 0;
    }
    //Number of Changing Keys
    public int countKeyChanges(String s) {
        int ans = 0;
        for (int i = 1; i < s.length(); ++i) {
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(i - 1))) {
                ++ans;
            }
        }
        return ans;
    }
    //words containing the character
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(x) != -1) {
                result.add(i);
            }
        }
        return result;
    }
    //maximum words in a sentence problem
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        for (String s : sentences) {
            int words = 1;
            for (char c : s.toCharArray()) {
                if (c == ' ') words++;
            }
            if (words > maxWords) maxWords = words;
        }
        return maxWords;
    }
    //find the first palindromic string in an array
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            if (isPalindrome(word)) {
                return word;
            }
        }
        return "";
    }

    private boolean isPalindrome(String word) {
        int left = 0;
        int right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
