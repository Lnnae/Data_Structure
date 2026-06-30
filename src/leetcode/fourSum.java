package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/21
 */
/*
* 请你找出并返回满足下述全部条件且不重复的四元组
* [nums[a], nums[b], nums[c], nums[d]]
* （若两个四元组元素一一对应，则认为两个四元组重复）
*
* */
public class fourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
            /*
            *   输入：nums = [1,0,-1,0,-2,2], target = 0
                输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]

                输入：nums = [2,2,2,2,2], target = 8
                输出：[[2,2,2,2]]
            * */
        Arrays.sort(nums);// -2 -1 0, 0, 1,2
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 3; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;    //去重
            for (int k = i + 1; k < nums.length-2; k++) {
                if (k > i + 1 && nums[k] == nums[k-1]) continue;    //去重

                int left = k + 1;
                int right = nums.length - 1;


                while (left < right  ) {
                    long sum = (long)nums[i] + nums[k] + nums[left] + nums[right];
                    if (sum < target){
                        left++;
                    }else if (sum > target)
                    {
                        right--;
                    }
                    else {
                        res.add(List.of(nums[left], nums[i], nums[k], nums[right]));
                        while (left < right && nums[left] == nums[left+1]) left++;
                        while (left < right && nums[right] == nums[right-1]) right--;
                        left++;
                        right--;
                    }
                }
            }
        }
        return res;
    }


    public static void main(String[] args) {
        var ints = new int[]{-1,-1,0,1,2,-4};
        new fourSum().fourSum(ints,0);
    }
    }
