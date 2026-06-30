package leetcode;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/20
 */
/*
*   输入：nums = [-1,0,1,2,-1,-4]
    输出：[[-1,-1,2],[-1,0,1]]
    解释：
    nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
    nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
    nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
    不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
* */
public class threesum15 {
        public List<List<Integer>> threeSum(int[] nums) {
            Arrays.sort(nums);//排序后nums = [-1,-1,0,1,2,-4]
            List<List<Integer>> res = new ArrayList<>();
            for (int k = 0; k < nums.length - 2; k++) {
                int f = nums[k];
                if (k > 0 && f == nums[k - 1]) continue; // 跳过重复数字
                if (f + nums[k+1] + nums[k+2] > 0) break;     //如果我第一个数是正数，那么直接break，因为已经排好序了
                if (f + nums[nums.length - 2] + nums[nums.length - 1] < 0) continue;  //去重
                int i = k + 1, j = nums.length - 1;     //双指针
                while (i < j) {
                    int sum = f + nums[i] + nums[j];
                    if (sum < 0) {
                        i++ ;
                    } else if (sum > 0) {
                        j++;
                    } else {
                        res.add(List.of(f, nums[i], nums[j]));
                        while (i < j && nums[i] == nums[++i]) ;
                        while (i < j && nums[j] == nums[--j]) ;
                    }
                }
            }
            return res;
    }

    public static void main(String[] args) {
        var ints = new int[]{-1,-1,0,1,2,-4};
        new threesum15().threeSum(ints);
    }
}
