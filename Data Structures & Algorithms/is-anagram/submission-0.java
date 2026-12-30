
class Solution {
    public boolean isAnagram(String s, String t) {

            // If lengths are different, they cannot be anagrams
                    if (s.length() != t.length()) {
                                return false;
                                        }

                                                // Array to store frequency of 26 lowercase letters
                                                        int[] count = new int[26];

                                                                // Count characters in s and decrease for characters in t
                                                                        for (int i = 0; i < s.length(); i++) {
                                                                                    count[s.charAt(i) - 'a']++;
                                                                                                count[t.charAt(i) - 'a']--;
                                                                                                        }

                                                                                                                // Check if all character frequencies are zero
                                                                                                                        for (int frequency : count) {
                                                                                                                                    if (frequency != 0) {
                                                                                                                                                    return false;
                                                                                                                                                                }
                                                                                                                                                                        }

                                                                                                                                                                                return true;
                                                                                                                                                                                    }
                                                                                                                                                                                    }
                                                                                                                                                                                    