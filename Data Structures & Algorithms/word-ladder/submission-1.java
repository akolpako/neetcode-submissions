class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<String> queue = new ArrayDeque<>();
        boolean[] used = new boolean[wordList.size()];

        queue.offer(beginWord);

        int levelSize = 1;
        int level = 1;

        while(!queue.isEmpty()) {
            String next = queue.poll();
            levelSize--;

            if (isFinished(next, endWord)) {
                return level;
            }

            transform(queue, next, used, wordList);

            if (levelSize == 0) {
                levelSize = queue.size();
                level++;
            }
        }

        return 0;
    }

    private static boolean isFinished(String currWord, String endWord) {
        return currWord.equals(endWord);
    }

    private void transform(Queue<String> queue,
                            String currWord,
                            boolean[] used,
                            List<String> wordList) {
        for (int i = 0; i < wordList.size(); i++) {
            if (used[i]) {
                continue;
            }
            String nextWord = wordList.get(i);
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
}
