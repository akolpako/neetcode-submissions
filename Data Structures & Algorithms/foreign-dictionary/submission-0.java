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
            char before = wordBefore.charAt(i);
            char after = wordAfter.charAt(i);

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
            Node root = new Node('#');

            Map<Character, Node> alphabetIndex = new HashMap<>();

            Node prev = root;
            for (Character c : chars) {
                Node node = new Node(c);
                alphabetIndex.put(c, node);
                node.insertAfter(prev);
            }

            int maxIterations = chars.size() + 1;
            for (int i = 1; i <= maxIterations; i++) {

                boolean changed = false;
                for(Rule rule : rules) {
                    Node before = alphabetIndex.get(rule.before);
                    Node after = alphabetIndex.get(rule.after);

                    if (before.isAfter(after)) {
                        changed = true;
                        after.extract();
                        after.insertAfter(before);
                    }
                }

                if (!changed) {
                    break;
                }
                if (i == maxIterations) {
                    throw new IllegalArgumentException("Broken dictionary");
                }
            }

            return nodesChainToString(root);
        }

        private String nodesChainToString(Node root) {
            Node curr = root.next;
            StringBuilder str = new StringBuilder();
            while(curr != null) {
                str.append(curr.c);
                curr = curr.next;
            }
            return str.toString();
        }
    }

    private record Rule(char before, char after){}

    private static class Node {
        private final char c;
        private Node next;
        private Node prev;

        private Node(char c) {
            this.c = c;
        }

        public boolean isAfter(Node target) {
            Node curr = target;
            while(curr != null) {
                if (curr == this) {
                    return true;
                }
                curr = curr.next;
            }
            return false;
        }

        private void extract() {
            if (prev != null) {
                prev.next = next;
            }
            if (next != null) {
                next.prev = prev;
            }
        }

        private void insertAfter(Node prev) {
            this.prev = prev;
            this.next = prev.next;
            prev.next = this;
            if (this.next != null) {
                this.next.prev = this;
            }
        }
    }
}
