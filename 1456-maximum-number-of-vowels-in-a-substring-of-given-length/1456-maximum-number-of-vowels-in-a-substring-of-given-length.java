class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;

        // pehli window
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                count++;
            }
        }

        int maxcount = count;

        // window slide karo
        for (int j = k; j < s.length(); j++) {
            if (isVowel(s.charAt(j))) {        // naya character andar aaya
                count++;
            }
            if (isVowel(s.charAt(j - k))) {    // purana character bahar gaya
                count--;
            }
            maxcount = Math.max(maxcount, count);
        }
        return maxcount;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}