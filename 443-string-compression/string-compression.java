class Solution {
    public int compress(char[] chars) {
        int ans = 0; // write index & new length
        int i = 0;   // read index

        while (i < chars.length) {
            char currentChar = chars[i];
            int count = 0;

            // Count consecutive matching characters
            while (i < chars.length && chars[i] == currentChar) {
                i++;
                count++;
            }

            // Write the character itself
            chars[ans++] = currentChar;

            // Write each digit of the count if greater than 1
            if (count > 1) {
                for (char c : Integer.toString(count).toCharArray()) {
                    chars[ans++] = c;
                }
            }
        }

        return ans;
    }
}