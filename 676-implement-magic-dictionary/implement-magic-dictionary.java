class MagicDictionary {

    Set<String> set;

    public MagicDictionary() {
        set = new HashSet<>();
    }

    public void buildDict(String[] dictionary) {
        for (String word : dictionary) {
            set.add(word);
        }
    }

    public boolean search(String searchWord) {

        for (String word : set) {

            if (word.length() != searchWord.length()) {
                continue;
            }

            int count = 0;

            for (int i = 0; i < word.length(); i++) {

                if (word.charAt(i) != searchWord.charAt(i)) {
                    count++;
                }

                if (count > 1) {
                    break;
                }
            }

            if (count == 1) {
                return true;
            }
        }

        return false;
    }
}