
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        int[] count = new int[26];

        // Step 1: Count magazine characters
        for (int i = 0; i < magazine.length(); i++) {

            char ch = magazine.charAt(i);

            count[ch - 'a']++;
        }

        // Step 2: Check ransomNote characters
        for (int i = 0; i < ransomNote.length(); i++) {

            char ch = ransomNote.charAt(i);

            if (count[ch - 'a'] == 0) {
                return false;
            }

            count[ch - 'a']--;
        }

        return true;
    }
}
