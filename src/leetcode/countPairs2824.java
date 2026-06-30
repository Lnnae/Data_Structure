package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/20
 */
public class countPairs2824 {
    public int countPairs(List<Integer> nums, int target) {
        /*
        *   输入：nums = [-1,1,2,3,1], target = 2
            输出：3
            解释：总共有 3 个下标对满足题目描述：
            - (0, 1) ，0 < 1 且 nums[0] + nums[1] = 0 < target
            - (0, 2) ，0 < 2 且 nums[0] + nums[2] = 1 < target
            - (0, 4) ，0 < 4 且 nums[0] + nums[4] = 0 < target
            注意 (0, 3) 不计入答案因为 nums[0] + nums[3] 不是严格小于 target 。
        * */
        int res = 0;
        /*
        *   两个for循环，类似于冒泡
        *   (0,x),(1,x)..
        * */
        for (int i = 0; i < nums.size()-1; i++) {
            for (int t = 0; t < nums.size() ; t++) {
                    if(i < t && nums.get(i) + nums.get(t) < target){
                            res++;
                    }
            }
        }

        return res;
     }
}
