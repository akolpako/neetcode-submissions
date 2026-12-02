class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        backtrack(new BracketsCounter(n), result);

        return result;
    }

    private void backtrack(BracketsCounter counter, List<String> result) {
        if (counter.finished()) {
            result.add(counter.path());
            return;
        }

        if (counter.canOpenBracket()) {
            counter.open();

            backtrack(counter, result);

            counter.removeLast();
        }

        if (counter.canCloseBracket()) {
            counter.close();

            backtrack(counter, result);

            counter.removeLast();
        }

    }

    private static class BracketsCounter {
        private final int totalBrackets;
        private int openedBrackets;
        private int closedBrackets;
        private final StringBuilder path;

        private BracketsCounter(int totalBrackets) {
            this.totalBrackets = totalBrackets;
            this.path = new StringBuilder();
        }

        private boolean canOpenBracket() {
            return openedBrackets < totalBrackets;
        }

        private boolean canCloseBracket() {
            return closedBrackets < openedBrackets;
        }

        private void open() {
            path.append('(');
            openedBrackets++;
        }

        private void removeLast() {
            int last = path.length() - 1;
            if (path.charAt(last) == '(') {
                openedBrackets--;
            } else {
                closedBrackets--;
            }
            path.deleteCharAt(last);
        }

        private void close() {
            path.append(')');
            closedBrackets++;
        }

        private boolean finished() {
            return closedBrackets == totalBrackets;
        }

        private String path() {
            return path.toString();
        }

    }
}
