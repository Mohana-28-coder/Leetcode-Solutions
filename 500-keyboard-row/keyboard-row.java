class Solution {
    public String[] findWords(String[] words) {
        String[] rows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        List<String> result = new ArrayList<>();

        for (String word : words) {
            int row = -1;
            boolean isValid = true;

            for (char c : word.toLowerCase().toCharArray()) {
                for (int i = 0; i < rows.length; i++) {
                    if (rows[i].indexOf(c) != -1) {
                        if (row == -1) {
                            row = i;
                        } else if (row != i) {
                            isValid = false;
                            break;
                        }
                    }
                }
                if (!isValid) {
                    break;
                }
            }

            if (isValid) {
                result.add(word);
            }
        }

        return result.toArray(new String[0]);
    }
}