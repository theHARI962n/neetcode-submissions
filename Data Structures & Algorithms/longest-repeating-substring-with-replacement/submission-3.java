class Solution {
    public int characterReplacement(String s, int k) {

        int[] count = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add current character to the window
            count[s.charAt(right) - 'A']++;

            // Update maximum frequency
            maxFreq = Math.max(
                maxFreq,
                count[s.charAt(right) - 'A']
            );

            // Check if replacements exceed k
            while ((right - left + 1) - maxFreq > k) {

                count[s.charAt(left) - 'A']--;
                left++;
            }

            // Update maximum valid window length
            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }
}