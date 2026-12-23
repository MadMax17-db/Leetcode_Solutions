
import java.util.*;

class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long current = 0;
        long result = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            current += i - lastSeen[c];
            result += current;

            lastSeen[c] = i;
        }

        return result;
    }
}
