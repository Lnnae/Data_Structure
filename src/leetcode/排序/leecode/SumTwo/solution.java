package leetcode.排序.leecode.SumTwo;

/**
 * @author 韩伟Q
 */
/*
* 给定一个整数数组 nums 和一个整数目标值 target，
* 请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
*
*   输入：nums = [2,7,11,15], target = 9
    输出：[0,1]
    解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
*
*
* */
public class solution {
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int t = 0; t < nums.length ; t++) {
                if(( nums[i] + nums[t]) == target){
                    return new int[]{i,t};
            }
        }

    }
        return new int[0];
}
//public static int[] twoSum(int[] nums, int target) {
//    HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
//
//    for (int i = 0; i < nums.length-1; i++) {
//            objectObjectHashMap.put(nums[i],i);
//            for (int t = 0; t < objectObjectHashMap.size() ; t++) {
//                if ()
//            }
//        }
//
//    }
//    return new int[0];
//}

    public static void main(String[] args) {
       var nums = new int[4];
        int taget = 18;
        nums[0] = 2;
        nums[1] = 7;
        nums[2] = 11;
        nums[3] = 15;
        int[] ints = twoSum(nums, taget);
        for (int anInt : ints) {
            System.out.println(anInt);
        }
    }
}
