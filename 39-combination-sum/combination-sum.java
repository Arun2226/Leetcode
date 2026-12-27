class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        
           List<List<Integer>> ans = new ArrayList<>();

        backtrack(0, candidates, target, new ArrayList<>(), ans);

        return ans;
    }

    private void backtrack(int index, int[] candidates, int target,
                           List<Integer> current, List<List<Integer>> ans) {

        // Base case
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        if (index == candidates.length || target < 0) {
            return;
        }

        // Pick the current element
        current.add(candidates[index]);

        backtrack(index, candidates,
                  target - candidates[index], current, ans);

        // Backtrack
        current.remove(current.size() - 1);

        // Not pick the current element
        backtrack(index + 1, candidates, target, current, ans);
                           }
}