package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/22
 */
//接雨水  前后缀解
public class trap42 {
    public int trap(int[] height) {
        int n = height.length;
        int[] preMax = new int[n];
        for (int i = 1; i < n; i++) {
            preMax[i] = Math.max(preMax[i - 1], preMax[i]);
        }
        int[] sufMax = new int[n];
        sufMax[n-1] = height[n-1];
        for (int i = n-2; i >= 0; i--) {
            sufMax[i]=Math.max(sufMax[i+1],sufMax[i]);
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans += Math.min(preMax[i], sufMax[i]) - height[i]; // 累加每个水桶能接多少水
        }
        return ans;

    }
}
