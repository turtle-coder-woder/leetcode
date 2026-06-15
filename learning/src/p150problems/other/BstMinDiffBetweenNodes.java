package p150problems.other;

import easyCollection.TreeNode;

public class BstMinDiffBetweenNodes {
    /*
    BST
    +
    minimum difference
    =
    Inorder Traversal
    +
    Compare with previous node only
     */
    int min = Integer.MAX_VALUE;
    Integer last = null;
    public int getMinimumDifference(TreeNode root) {
        if(root==null){
            return min;
        }

        getMinimumDifference(root.left);
        if(last!=null){
            min = Math.min(Math.abs(root.val-last),min);
        }
        last=root.val;
        getMinimumDifference(root.right);
        return min;
    }
}
