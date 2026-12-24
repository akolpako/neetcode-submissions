class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<WordTransformer> queue = new ArrayDeque<>();

        queue.offer(new WordTransformer(beginWord, endWord, wordList, beginWord));

        while(!queue.isEmpty()) {
            WordTransformer next = queue.poll();

            if (next.isFinished()) {
                return next.length;
            }

            next.transform(queue::offer);
        }

        return 0;
    }

    private static class WordTransformer {
        private String beginWord;
        private String endWord;
        private List<String> wordList;
        private boolean[] used;
        private String currWord;
        private int length;

        private WordTransformer(String beginWord, 
                                String endWord, 
                                List<String> wordList,
                                String currWord) {
            this(
                beginWord, endWord, wordList, currWord,
                new boolean[wordList.size()], 0
            );
        }

        private WordTransformer(String beginWord, 
                                String endWord, 
                                List<String> wordList,
                                String currWord,
                                boolean[] used,
                                int length) {
            this.beginWord = beginWord;
            this.endWord = endWord;
            this.wordList = wordList;
            this.currWord = currWord;
            this.used = used;
            this.length = length + 1;
        }

        private String currWord() {
            return currWord;
        }

        private boolean isFinished() {
            return currWord().equals(endWord);
        }

        private void transform(WordsConsumer nextWordsConsumer) {
            String currWord = currWord();
            for (int i = 0; i < wordList.size(); i++) {
                if (used[i]) {
                    continue;
                }
                String nextWord = wordList.get(i);
                if (canBeTransformed(currWord, nextWord)) {
                    this.used[i] = true;
                    nextWordsConsumer.consume(
                        this.transformTo(nextWord)
                    );
                }
            }
        }

        private WordTransformer transformTo(String nextWord) {
            return new WordTransformer(
                this.beginWord, 
                this.endWord, 
                this.wordList,
                nextWord,
                this.used,
                this.length
            );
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
    }

    private interface WordsConsumer {
        void consume(WordTransformer next);
    }
}
