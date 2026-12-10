
class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        List<List<Integer>> ans = new ArrayList<>();
        findCombinations(0, n, 0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    private void findCombinations(int idx, int n, int sum, int[] arr, int target, List<List<Integer>> ans,
            List<Integer> ds) {
        if (idx == n) {
            if (sum == target) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if (sum + arr[idx] <= target) {

            ds.add(arr[idx]);
            sum += arr[idx];
            findCombinations(idx, n, sum, arr, target, ans, ds);
            ds.remove(ds.size() - 1);
            sum -= arr[idx];
        }
        findCombinations(idx + 1, n, sum, arr, target, ans, ds);
    }
}
