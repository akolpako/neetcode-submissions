class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> results = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(nums, 0, target, new ArrayList<>(), 0, results);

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

        for (int j = i; j < nums.length; j++) {
            if(currentCombiSum + nums[j] <= target) {

                currentCombiSum += nums[j];
                currentCombi.add(nums[j]);

                backtrack(nums, j, target, currentCombi, currentCombiSum, results);

                currentCombiSum -= nums[j];
                currentCombi.removeLast();
            } else {
                break;
            }
        }
    }
}
