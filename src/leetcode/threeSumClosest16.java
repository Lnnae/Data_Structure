package leetcode;

import java.util.Arrays;

/**
 * @author 韩伟庆
 * @data 2026/6/20
 */
public class threeSumClosest16 {
        public int threeSumClosest(int[] nums, int target) {
            Arrays.sort(nums);
        /*
        *   输入：nums = [-1,2,1,-4], target = 1
            输出：2
            解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2)。
        *   你从 nums 中选出三个在 不同下标位置 的整数，使它们的和与 target 最接近。
            返回这三个数的和。
        * */
            int ans = nums[0] + nums[1] + nums[2];
            for (int k = 0; k < nums.length - 2; k++) {

                int i = k + 1;
                int j = nums.length - 1;

                while (i < j) {

                    int sum = nums[k] + nums[i] + nums[j];

                    if (Math.abs(sum - target) < Math.abs(ans - target)) {
                        ans = sum;
                    }
                    if(sum == target){
                        return target;
                    }
                    if (sum < target) {
                        i++;
                    } else {
                        j--;
                    }
                }


            }
            return ans;
        }
}