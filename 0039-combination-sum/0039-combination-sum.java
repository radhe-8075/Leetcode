
import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> current = new ArrayList<>();

        findCombination(0, candidates, target, current, ans);

        return ans;
    }

    public void findCombination(
        int index,
        int[] candidates,
        int target,
        List<Integer> current,
        List<List<Integer>> ans
    ) {

        // Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Target exceeded or candidates finished
        if (target < 0 || index == candidates.length) {
            return;
        }

        // Choice 1: Pick current element
        current.add(candidates[index]);

        findCombination(
            index,
            candidates,
            target - candidates[index],
            current,
            ans
        );

        // Backtrack: Remove selected element
        current.remove(current.size() - 1);

        // Choice 2: Skip current element
        findCombination(
            index + 1,
            candidates,
            target,
            current,
            ans
        );
    }
}
