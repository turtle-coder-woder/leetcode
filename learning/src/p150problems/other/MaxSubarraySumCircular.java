package p150problems.other;

/*
Mental Model:

Circular max subarray has only 2 possibilities:

1. Normal subarray
   -> Kadane Max

2. Wrap-around subarray
   -> Take entire array and remove the minimum-sum middle segment
   -> totalSum - KadaneMin

Answer = max(KadaneMax, totalSum - KadaneMin)

Edge Case:
If minSubarray == totalSum,
then all elements are negative.
Wrapping would create an empty subarray,
so return KadaneMax directly.
*/
public class MaxSubarraySumCircular {
    public int maxSubarraySumCircular(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int totalSum = nums[0];
        int max = nums[0];
        int runningSum = max;
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            if (runningSum < 0) {
                runningSum = 0;
            }
            runningSum += num;
            totalSum += num;
            max = Math.max(max, runningSum);
        }
        max = Math.max(max, runningSum);

        //now we got maximum subarray difference
        int min = nums[0];
        runningSum = min;
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            if (runningSum > 0) {
                runningSum = 0;
            }
            runningSum += num;
            min = Math.min(min, runningSum);
        }

        if (min == totalSum) {
            //all negatives so just return max, this is the edge case
            return max;
        }
        int circularAns = totalSum - min;
        int normalKadaneAns = max;
        return Math.max(normalKadaneAns, circularAns);
    }
}
