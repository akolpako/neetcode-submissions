class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        boolean[] visited = new boolean[nums.length];

        backTrack(nums, visited, new ArrayList<>(), result);

        return result;
    }

    private void backTrack(int[] nums,
                           boolean[] visited,
                           List<Integer> path, 
                           List<List<Integer>> all) {
        if (path.size() == nums.length) {
            all.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (visited[i]) {
                continue;
            }

            visited[i] = true;
            path.add(nums[i]);
            backTrack(nums, visited, path, all);
            path.removeLast();
            visited[i] = false;
        }
        
    }
}
