package p150problems.other;

import easyCollection.TreeNode;

public class CountNodesInCompleteTree {
    public int countNodes(TreeNode root) {
        int leftHeight = countHeight(root,"left");
        int rightHeight = countHeight(root,"right");
        if(leftHeight==rightHeight){
            //means it a perfect binary tree
            return ((int)Math.pow(2,rightHeight))-1;
        }

        return 1+countNodes(root.left)+countNodes(root.right);
    }

    int countHeight(TreeNode root, String mode){
        int ans=0;
        while(root!=null){
            ans++;
            if(mode=="left"){
                root=root.left;
            }else{
                root=root.right;
            }
        }
        return ans;
    }
}
