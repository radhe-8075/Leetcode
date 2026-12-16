
class Solution {
    public int countCharacters(String[] words, String chars) {

        int[] count = new int[26];

        // Step 1: Count characters of chars
        for (int i = 0; i < chars.length(); i++) {

            count[chars.charAt(i) - 'a']++;
        }

        int ans = 0;

        // Step 2: Check every word
        for (int i = 0; i < words.length; i++) {

            int[] temp = count.clone();

            boolean good = true;

            // Step 3: Check each character
            for (int j = 0; j < words[i].length(); j++) {

                char ch = words[i].charAt(j);

                if (temp[ch - 'a'] == 0) {

                    good = false;
                    break;

                } else {

                    temp[ch - 'a']--;
                }
            }

            // Step 4: Add length of good word
            if (good) {
                ans += words[i].length();
            }
        }

        return ans;
    }
}
