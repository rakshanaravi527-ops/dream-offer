class Solution {
    private int idx = 0;

    public String decodeString(String s) {
        idx = 0;
        return decode(s);
    }

    private String decode(String s) {
        StringBuilder result = new StringBuilder();
        int count = 0;

        while (idx < s.length()) {
            char ch = s.charAt(idx);

            if (Character.isDigit(ch)) {
                count = count * 10 + (ch - '0');
                idx++;
            } else if (ch == '[') {
                idx++; // skip '['
                String inner = decode(s);
                for (int i = 0; i < count; i++) {
                    result.append(inner);
                }
                count = 0;
                idx++; // skip ']'
            } else if (ch == ']') {
                return result.toString();
            } else {
                result.append(ch);
                idx++;
            }
        }

        return result.toString();
    }
}