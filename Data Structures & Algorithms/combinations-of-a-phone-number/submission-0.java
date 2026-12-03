class Solution {

    private static final char[] NUM_2 = new char[]{'a','b','c'};
    private static final char[] NUM_3 = new char[]{'d','e','f'};
    private static final char[] NUM_4 = new char[]{'g','h','i'};
    private static final char[] NUM_5 = new char[]{'j','k','l'};
    private static final char[] NUM_6 = new char[]{'m','n','o'};
    private static final char[] NUM_7 = new char[]{'p','q','r','s'};
    private static final char[] NUM_8 = new char[]{'t','u','v'};
    private static final char[] NUM_9 = new char[]{'w','x','y','z'};

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        backtrack(digits, 0, new StringBuilder(), result);

        return result;
    }

    private void backtrack(String digits, int i, StringBuilder path, List<String> result) {
        if (i == digits.length()) {
            if (path.length() > 0) {
                result.add(path.toString());
            }
            return;
        }

        char digit = digits.charAt(i);
        char[] possibleChars = findPossibleChars(digit);

        for (char c : possibleChars) {
            path.append(c);

            backtrack(digits, i + 1, path, result);

            path.deleteCharAt(path.length() - 1);
        }
    }

    private char[] findPossibleChars(char digit) {
        return switch(digit) {
            case '2' -> NUM_2;
            case '3' -> NUM_3;
            case '4' -> NUM_4;
            case '5' -> NUM_5;
            case '6' -> NUM_6;
            case '7' -> NUM_7;
            case '8' -> NUM_8;
            case '9' -> NUM_9;
            default -> throw new RuntimeException("illegal char");
        };
    }
}
