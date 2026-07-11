package p150problems.batista;

import java.util.Arrays;

public class PathExistenceQueries {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        boolean ans[] = new boolean[queries.length];

        DSFU dsfu = new DSFU(n);
        for(int i=0;i<n;i++){
            dfs(i,dsfu,maxDiff,nums);
        }

        for(int i=0;i<queries.length;i++){
            int x = queries[i][0];
            int y = queries[i][1];
            ans[i] = dsfu.find(x)==dsfu.find(y);
        }
        return ans;
    }

    private void dfs(int i, DSFU dsfu, int maxDiff, int[] nums) {
        for(int x=i+1;x<nums.length;x++){
            if((nums[x]-nums[i])<=maxDiff){
                dsfu.union(i,x);
            }else{
                return;
            }
        }
    }

    class DSFU {
        int[] parent;

        DSFU(int n) {
            parent = new int[n];
            Arrays.fill(parent, -1);
        }

        int find(int x) {
            if (parent[x] == -1) {
                return x;
            }
            parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int x, int y) {
            int px = find(x);
            int py = find(y);

            if (px != py) { //agar ye ek set m ni hai tabhi jodna hai
                parent[py] = px;
            }

        }
    }




}
