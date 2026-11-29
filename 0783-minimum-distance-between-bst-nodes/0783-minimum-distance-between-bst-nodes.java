class Solution {
    public int minDiffInBST(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        collect(root, values);

        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i < values.size(); i++) {
            for (int j = i + 1; j < values.size(); j++) {
                minDiff = Math.min(minDiff,
                        Math.abs(values.get(i) - values.get(j)));
            }
        }

        return minDiff;
    }

    private void collect(TreeNode node, List<Integer> values) {
        if (node == null) return;

        values.add(node.val);
        collect(node.left, values);
        collect(node.right, values);
    }
}