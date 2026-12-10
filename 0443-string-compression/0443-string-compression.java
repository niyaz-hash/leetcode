class Solution {
    public int compress(char[] chars) {
        int read = 0, write = 0;
        
        while (read < chars.length){
            char x = chars[read];
            int count = 0;
            while (read < chars.length && chars[read] == x){
                read++;
                count++;
            }
            chars[write++] = x;
            if (count > 1){
                if (count > 1){
                    for (char digit : String.valueOf(count).toCharArray()){
                        chars[write++] = digit;
                    }
                }
            }
        }
        return write;
    }
}