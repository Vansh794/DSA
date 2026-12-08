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
    public static void inorder(TreeNode root , ArrayList<Integer> arr){
        if(root == null) return;
        inorder(root.left, arr);
        arr.add(root.val);
        inorder(root.right,arr);
    }
    public TreeNode bstToGst(TreeNode root) {
        ArrayList<Integer> arr = new ArrayList<>();
        inorder(root,arr);
        int sum =0;
        for(int i = arr.size()-1; i >= 0 ;i--){
            sum+= arr.get(i);
            arr.set(i,sum);
        }
        updateTree(root,arr,new int[]{0});
        return root;
    }
    public void updateTree(TreeNode root, ArrayList<Integer> arr, int[] index){
        if(root == null ) return;
        updateTree(root.left,arr, index);
        root.val = arr.get(index[0]);
        index[0]++;
        updateTree(root.right,arr,index);
    }
}