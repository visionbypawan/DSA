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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int i=0;
        int s=0,e=inorder.length-1;
        return function(i,s,e,preorder,inorder);

        
    }
    public static TreeNode function(int i,int s,int e,int[] preorder, int[] inorder){
        if(s>e){
            return null;
        }
        TreeNode node = new TreeNode(preorder[i]);
        int j = s;
        while (j <= e && inorder[j] != preorder[i]) {
            j++;
        }
        int leftsize=j-s;
        node.left=function(i+1,s,j-1,preorder,inorder);
        node.right=function(i+1+leftsize,j+1,e,preorder,inorder);
        return node;
        
    }
}