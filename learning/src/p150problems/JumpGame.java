package p150problems;

public class JumpGame {
        // public boolean canJump(int[] nums) {
        //     return canJumpFrom(0,nums);
        // }

        // boolean canJumpFrom(int index,int[] nums){
        //     if(index >= nums.length-1){
        //         return true;
        //     }

        //     int jumpVal = nums[index];
        //     for(int i=1; i<=jumpVal;i++){
        //         if(canJumpFrom(i+index, nums)){
        //             return true;
        //         }
        //     }
        //     return false;
        // }
        // above code is not best cz TLE hits and still kinda On^2
        //with below greedy, the soln is much faster in leetcode submissions
        public boolean canJump(int[] nums) {
        int farthest = 0;
        int len = nums.length-1;
        for(int i=0;i<=len;i++){
            if(farthest>=i){
                int maxJumpFromHere = nums[i];
                farthest = Math.max(farthest, (maxJumpFromHere+i));
                if(farthest>=len){
                    return true;
                }
            }
            
        }

        return farthest>=len;
    }
}
