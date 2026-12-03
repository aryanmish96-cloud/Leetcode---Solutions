/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int answer;
    int curr;
public int kthSmallest(TreeNode root, int k) {
    curr = 0; 
    inorder(root, k);
    return answer;
}

private void inorder(TreeNode node, int k) {
    if (node == null || curr >= k) return;

    inorder(node.left, k);

    if (curr >= k) return;
    curr++;
    if (curr == k) {
        answer = node.val;
        return;
    }

    inorder(node.right, k);
}
    
}