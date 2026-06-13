package p150problems.other;

import easyCollection.TreeNode;

import java.util.*;

public class LCA {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null || root==p || root==q){
            return root; //branch ends here
        }

        TreeNode eitherSearchedInLeft = lowestCommonAncestor(root.left,p,q);
        TreeNode eitherSearchedInRight = lowestCommonAncestor(root.right,p,q);
        if(eitherSearchedInLeft!=null && eitherSearchedInRight!=null){
            //means left and right m ek-ek tha toh ye hi LCA hai
            return root;
        }

        //nahi toh jo null ni hai use return kr do
        return eitherSearchedInLeft==null ? eitherSearchedInRight: eitherSearchedInLeft;

    }
}
