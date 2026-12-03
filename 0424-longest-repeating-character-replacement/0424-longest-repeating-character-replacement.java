class Solution {
    public int characterReplacement(String s, int k) {
     //better solution
      int n = s.length();

        int[] freq = new int[26];

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {

            freq[s.charAt(right) - 'A']++;

            int maxFreq = 0;

            for (int f = 0; f < 26; f++) {
                maxFreq = Math.max(maxFreq, freq[f]);
            }

            while ((right - left + 1) - maxFreq > k) {

                freq[s.charAt(left) - 'A']--;

                left++;

                maxFreq = 0;

                for (int f = 0; f < 26; f++) {
                    maxFreq = Math.max(maxFreq, freq[f]);
                }
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}