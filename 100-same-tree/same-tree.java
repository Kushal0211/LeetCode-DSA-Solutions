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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // If both nodes are empty, this part of the trees is equal.
        if (p == null && q == null) {
            return true;
        }

        // If only one is empty, or the values are different, the trees differ.
        if (p == null || q == null || p.val != q.val) {
            return false;
        }

        // Both the left and right parts must also be equal.
        return isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }
}