
import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101];

        for (int bulb : bulbs) {
            state[bulb] ^= 1;
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (state[i] == 1) {
                result.add(i);
            }
        }

        return result;
    }
}
