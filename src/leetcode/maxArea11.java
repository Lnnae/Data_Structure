package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/21
 */
public class maxArea11 {
    //时间为5ms
//    public int maxArea(int[] height) {
//        int ans =0;
//        int left=0;
//        int right = height.length-1;
//        while (left < right){
//
//            int S=0;
//            if (height[left] <= height[right])
//            {
//                 S= Math.min(height[left],height[right]) * (right-left);
//                left++;
//            }else if(height[left]>height[right]){
//                 S = Math.min(height[left],height[right]) * (right-left);
//                right--;
//            }
//            ans = Math.max(ans,S);
//        }
//        return ans;
//    }
//    //时间为3ms
    public int maxArea(int[] height) {
        int ans =0;
        int left=0;
        int right = height.length-1;
        while (left < right){

            int S=0;
            if (height[left] <= height[right])
            {
                S= height[left] * (right-left);
                left++;
            }else if(height[left]>height[right]){
                S= height[right] * (right-left);
                right--;
            }
            ans = Math.max(ans,S);
        }
        return ans;
    }
}
