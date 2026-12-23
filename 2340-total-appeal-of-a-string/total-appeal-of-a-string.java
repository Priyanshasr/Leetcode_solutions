
import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long ans = 0;
        long current = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            current += i - lastSeen[ch];
            ans += current;

            lastSeen[ch] = i;
        }

        return ans;
    }
}

