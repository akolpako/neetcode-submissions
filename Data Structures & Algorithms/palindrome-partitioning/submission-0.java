class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();

        backtrack(s, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(String s, 
                           int start,
                           List<String> group, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(group));
            return;
        }

        for(int i = start; i < s.length(); i++) {
            if (isPalindrom(s, start, i)) {
                group.add(s.substring(start, i + 1));

                backtrack(s, i + 1, group, result);

                group.removeLast();
            }
        }
    }

    private boolean isPalindrom(String s, int start, int end) {
        while(start < end) {
            char cs = s.charAt(start);
            char ce = s.charAt(end);
            if (cs != ce) {
                return false;
            }
            
            start++;
            end--;
        }

        return true;
    }
}
