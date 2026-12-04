// import java.util.Arrays;

class Solution {
    public boolean isAnagram(String s, String t) {
        char[] first=s.toCharArray();
        char[] second=t.toCharArray();

        Arrays.sort(first);
        Arrays.sort(second);

        boolean result=Arrays.equals(first, second);

        return result;
    }
}
