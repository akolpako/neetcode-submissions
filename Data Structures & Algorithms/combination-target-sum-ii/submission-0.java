class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       List<List<Integer>> results = new ArrayList<>();

        Arrays.sort(candidates);

        backtrack(candidates, 0, target, new ArrayList<>(), 0, results);

        return results;
    }

    private void backtrack(int[] nums, int i, int target, 
                            List<Integer> currentCombi,
                            int currentCombiSum,
                            List<List<Integer>> results) {
        if (currentCombiSum == target) {
            results.add(new ArrayList<>(currentCombi));
            return;
        }

        Set<Integer> visitedOnThisLevel = new HashSet<>();
        for (int j = i; j < nums.length; j++) {
            if (visitedOnThisLevel.contains(nums[j])) {
                continue;
            }
            visitedOnThisLevel.add(nums[j]);
            if(currentCombiSum + nums[j] <= target) {

                currentCombiSum += nums[j];
                currentCombi.add(nums[j]);

                backtrack(nums, j + 1, target, currentCombi, currentCombiSum, results);

                currentCombiSum -= nums[j];
                currentCombi.removeLast();
            } else {
                break;
            }
        }
    }
}
