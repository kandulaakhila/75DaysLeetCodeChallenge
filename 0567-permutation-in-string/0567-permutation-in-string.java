class Solution {
    public boolean checkInclusion(String s1, String s2) {
      //optimal solution
       int m = s1.length();
        int n = s2.length();

        if (m > n) {
            return false;
        }

        // Frequency arrays
        int[] s1Freq = new int[26];
        int[] windowFreq = new int[26];

        // Count characters of s1
        for (int i = 0; i < m; i++) {
            s1Freq[s1.charAt(i) - 'a']++;
        }

        // Count first window of s2
        for (int i = 0; i < m; i++) {
            windowFreq[s2.charAt(i) - 'a']++;
        }

        // Compare first window
        if (Arrays.equals(s1Freq, windowFreq)) {
            return true;
        }

        // Slide the window
        for (int i = m; i < n; i++) {

            // Add new character
            windowFreq[s2.charAt(i) - 'a']++;

            // Remove old character
            windowFreq[s2.charAt(i - m) - 'a']--;

            // Compare frequencies
            if (Arrays.equals(s1Freq, windowFreq)) {
                return true;
            }
        }

        return false;
    }
}