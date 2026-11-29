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
    int preOrderIndex ;
    HashMap<Integer,Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preOrderIndex = 0;
         
        for(int i = 0 ; i<inorder.length ;i++){
            map.put(inorder[i],i);
        }
        return buildTree(preorder , inorder , 0 ,inorder.length-1);
    }
   private TreeNode buildTree(int[]preorder , int[] inorder , int left , int right){
        if(left>right){
            return null;
        }
       
        int rootValue = preorder[preOrderIndex++];
        TreeNode root = new TreeNode(rootValue);
        int rootIndex = map.get(rootValue);
        root.left = buildTree(preorder , inorder ,left,rootIndex-1);
        root.right = buildTree(preorder , inorder , rootIndex+1,right);

        return root;
    }
}