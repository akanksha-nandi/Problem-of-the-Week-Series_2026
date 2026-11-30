class Level1_FindWordsThatCanBeFormedByCharacters {
    public int countCharacters(String[] words, String chars) {
        int lengthSum = 0;
        int[] count = new int[26];

        for (int i = 0; i < chars.length(); i++) 
            count[chars.charAt(i) - 'a']++;
        
        for (String word: words) {
            int[] wordCount = new int[26];
            boolean good = true;

            for (int i = 0; i < word.length(); i++) 
                wordCount[word.charAt(i) - 'a']++;

            for (int i = 0; i < 26; i++) {
                if (count[i] < wordCount[i]) {
                    good = false;
                    break;
                }
            }

            if (good) lengthSum += word.length();
        }

        return lengthSum;
    }
}
