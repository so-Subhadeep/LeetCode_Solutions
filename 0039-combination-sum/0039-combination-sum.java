
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    void backtrack(int[] arr, int target, int index,
                   List<Integer> curr, List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if (target < 0 || index == arr.length) {
            return;
        }

        curr.add(arr[index]);
        backtrack(arr, target - arr[index], index, curr, ans);

        curr.remove(curr.size() - 1);
        backtrack(arr, target, index + 1, curr, ans);
    }
}
