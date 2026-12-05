class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i = 0,j = 0,c = 0;
        StringBuilder word = new StringBuilder();
        while (i < word1.length() && j < word2.length()){
            if (c % 2 == 0){
                word.append(word1.charAt(i));
                i++;
            }
            else{
                word.append(word2.charAt(j));
                j++;
            }
            c++;
        }
        
        while (i < word1.length()){
            word.append(word1.charAt(i));
            i++;
        }

        while (j < word2.length()){
            word.append(word2.charAt(j));
            j++;
        }

        return word.toString();
    }
}