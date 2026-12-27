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

    class Pair {
        TreeNode node;
        long idx;

        Pair(TreeNode node, long idx) {
            this.node = node;
            this.idx = idx;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        Queue<Pair> que = new LinkedList<>();

        que.offer(new Pair(root, 0));

        int maxWidth = 0;

        while (!que.isEmpty()) {

            int n = que.size();

            long l = que.peek().idx;
            long r = 0;

            for (int i = 0; i < n; i++) {

                Pair p = que.poll();

                TreeNode node = p.node;
                long idx = p.idx;

                r = idx;

                if (node.left != null) {
                    que.offer(new Pair(node.left, 2 * idx + 1));
                }

                if (node.right != null) {
                    que.offer(new Pair(node.right, 2 * idx + 2));
                }
            }

            maxWidth = Math.max(maxWidth, (int)(r - l + 1));
        }

        return maxWidth;
    }
}