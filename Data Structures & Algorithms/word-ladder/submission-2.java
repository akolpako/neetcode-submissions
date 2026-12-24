class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<String> queue = new ArrayDeque<>();
        boolean[] used = new boolean[wordList.size()];
        WordsIndex wordsIndex = new WordsIndex(wordList);

        queue.offer(beginWord);

        int levelSize = 1;
        int level = 1;

        while(!queue.isEmpty()) {
            String next = queue.poll();
            levelSize--;

            if (next.equals(endWord)) {
                return level;
            }

            transformToNextWordsAndAppend(
                queue, next, used, wordsIndex
            );

            if (levelSize == 0) {
                levelSize = queue.size();
                level++;
            }
        }

        return 0;
    }

    private static void transformToNextWordsAndAppend(Queue<String> queue,
                                                      String currWord,
                                                      boolean[] used,
                                                      WordsIndex wordsIndex) {
        List<String> nextCandidates = wordsIndex.neighboursOf(currWord);
        for (String nextWord : nextCandidates) {
            int i = wordsIndex.indexOf(nextWord);
            if (used[i]) {
                continue;
            }
            if (canBeTransformed(currWord, nextWord)) {
                used[i] = true;
                queue.offer(nextWord);
            }
        }
    }

    private static boolean canBeTransformed(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
            }
            if (diff > 1) {
                return false;
            }
        }
        return true;
    }

    private static class WordsIndex {
        private final Map<String, List<String>> templatesToWords;
        private final Map<String, List<String>> wordsToTemplates;
        private final Map<String, Integer> wordsToIndex;

        private WordsIndex(List<String> wordList) {
            this.templatesToWords = new HashMap<>();
            this.wordsToTemplates = new HashMap<>();
            this.wordsToIndex = new HashMap<>();
            for (int i = 0; i < wordList.size(); i++) {
                String word = wordList.get(i);
                this.add(word);
                this.wordsToIndex.put(word, i);
            }
        }

        private void add(String word) {
            List<String> templates = templatesOf(word);

            for (String template : templates) {
                templatesToWords.computeIfAbsent(template, t -> new ArrayList<>())
                    .add(word);
            }
        }

        private int indexOf(String word) {
            return wordsToIndex.get(word);
        }

        private List<String> neighboursOf(String word) {
            return templatesOf(word)
                .stream()
                .map(t -> templatesToWords.getOrDefault(t, Collections.emptyList()))
                .flatMap(Collection::stream)
                .toList();
        }

        private List<String> templatesOf(String word) {
            if (wordsToTemplates.containsKey(word)) {
                return wordsToTemplates.get(word);
            }
            List<String> templates = new ArrayList<>();
            for (int i = 0; i < word.length(); i++) {
                StringBuilder builder = new StringBuilder(word);
                builder.setCharAt(i, '.');
                templates.add(builder.toString());
            }
            wordsToTemplates.put(word, templates);
            return templates;
        }
    }
}
