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

            counter.deleteLastOpened();
        }

        if (counter.canCloseBracket()) {
            counter.close();

            backtrack(counter, result);

            counter.deleteLastClosed();
        }

    }

    private static class BracketsCounter {
        int totalBrackets;
        int openedBrackets;
        int closedBrackets;
        StringBuilder path;

        private BracketsCounter(int totalBrackets) {
            this.totalBrackets = totalBrackets;
            this.openedBrackets = 0;
            this.closedBrackets = 0;
            this.path = new StringBuilder();
        }

        private boolean canOpenBracket() {
            return totalBrackets - openedBrackets > 0;
        }

        private boolean canCloseBracket() {
            return openedBrackets - closedBrackets > 0;
        }

        private void open() {
            path.append("(");
            openedBrackets++;
        }

        private void deleteLastOpened() {
            path.deleteCharAt(path.length() - 1);
            openedBrackets--;
        }

        private void close() {
            path.append(")");
            closedBrackets++;
        }

        private void deleteLastClosed() {
            path.deleteCharAt(path.length() - 1);
            closedBrackets--;
        }

        private boolean finished() {
            return openedBrackets == totalBrackets && closedBrackets == totalBrackets;
        }

        private String path() {
            return path.toString();
        }

    }
}
