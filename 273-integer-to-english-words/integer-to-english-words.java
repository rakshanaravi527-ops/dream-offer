class Solution {
    private static final String[] BELOW_TWENTY = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
        "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] TENS = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    private static final String[] THOUSANDS = {
        "", "Thousand", "Million", "Billion"
    };

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }

        StringBuilder sb = new StringBuilder();
        int scaleIndex = 0;
        long n = num;

        while (n > 0) {
            int chunk = (int) (n % 1000);
            if (chunk != 0) {
                String chunkWords = helper(chunk).trim();
                String segment = THOUSANDS[scaleIndex].isEmpty()
                    ? chunkWords
                    : chunkWords + " " + THOUSANDS[scaleIndex];

                if (sb.length() > 0) {
                    sb.insert(0, segment + " ");
                } else {
                    sb.append(segment);
                }
            }
            n /= 1000;
            scaleIndex++;
        }

        return sb.toString();
    }

    private String helper(int n) {
        if (n == 0) {
            return "";
        }
        if (n < 20) {
            return BELOW_TWENTY[n] + " ";
        }
        if (n < 100) {
            return TENS[n / 10] + " " + helper(n % 10);
        }
        return BELOW_TWENTY[n / 100] + " Hundred " + helper(n % 100);
    }
}