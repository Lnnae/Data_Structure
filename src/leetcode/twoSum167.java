package leetcode;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/20
 */
//该数组已按 非递减顺序排列
public class twoSum167 {                    //9
    public int[] twoSum(int[] numbers, int target) {
//        numbers = [2,7,11,15], target = 9
//
//        输出：[1,2]
        //获取number的最后一个
        int end = numbers.length - 1;
        int first = 0;
        int max = numbers[end];
        //获取Number的第一个
        int min = numbers[first];
        while (true) {
            int sum = max + min;
            if (sum == target) {
                break;

            }
            if (sum < target) {
                first++;
            }else {
                end--;
            }
        }
        return new int[]{first + 1, end + 1};
    }

}
