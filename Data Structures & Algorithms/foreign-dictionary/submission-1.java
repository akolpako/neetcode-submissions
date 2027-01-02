class Solution {
    public String foreignDictionary(String[] words) {
        try {
            List<Rule> rules = collectRules(words);
            Set<Character> chars = collectChars(words);
            AlphabetBuilder alphabetBuilder = new AlphabetBuilder(rules, chars);
            return alphabetBuilder.build();
        } catch(IllegalArgumentException ex) {
            return "";
        }
    }

    private List<Rule> collectRules(String[] words) {
        List<Rule> rules = new ArrayList<>();
        for (int i = 0; i < words.length - 1; i++) {
            String wordBefore = words[i];
            String wordAfter = words[i + 1];
            Rule rule = collectRule(wordBefore, wordAfter);

            if (rule != null) {
                rules.add(rule);
            }
        }

        return rules;
    }

    private Set<Character> collectChars(String[] words) {
        Set<Character> chars = new HashSet<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                Character c = word.charAt(j);
                chars.add(c);
            }
        }

        return chars;
    }

    private Rule collectRule(String wordBefore, String wordAfter) {
        int i = 0;

        while(i < wordBefore.length() && i < wordAfter.length()) {
            Character before = wordBefore.charAt(i);
            Character after = wordAfter.charAt(i);

            if (before != after) {
                return new Rule(before, after);
            }

            i++;
        }

        if (wordBefore.length() > wordAfter.length()) {
            throw new IllegalArgumentException("Broken dictionary");
        }

        return null;
    }

    private static class AlphabetBuilder {
        private final List<Rule> rules;
        private final Set<Character> chars;

        private AlphabetBuilder(List<Rule> rules, Set<Character> chars) {
            this.rules = rules;
            this.chars = chars;
        }

        public String build() {
            Map<Character, Node> alphabetIndex = new HashMap<>();

            for (Character c : chars) {
                Node node = new Node(c);
                alphabetIndex.put(c, node);
            }

            for(Rule rule : rules) {
                Node before = alphabetIndex.get(rule.before);
                Node after = alphabetIndex.get(rule.after);
                before.next.add(after);
            }

            StringBuilder result = new StringBuilder();
            Set<Node> done = new HashSet<>();
            for (Node curr : alphabetIndex.values()) {
                dfs(curr, result, new HashSet<>(), done);
            }

            return result.reverse().toString();            
        }

        private void dfs(Node curr, StringBuilder str, Set<Node> path, Set<Node> done) {
            if (done.contains(curr)) {
                return;
            }
            if (path.contains(curr)) {
                throw new IllegalArgumentException("Broken dictionary");
            }
            path.add(curr);

            Iterator<Node> nextIter = curr.next.iterator();
            while(nextIter.hasNext()) {
                Node next = nextIter.next();
                dfs(next, str, path, done);
                nextIter.remove();
            }

            str.append(curr.c);
            done.add(curr);
        }
    }

    private record Rule(Character before, char after){}

    private static class Node {
        private final Character c;
        private List<Node> next = new ArrayList<>();

        private Node(Character c) {
            this.c = c;
        }
    }
}
