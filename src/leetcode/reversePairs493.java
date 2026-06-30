package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/29
 */
public class reversePairs493 {
    public static int MAX = 50001;
    public static int[] help = new int[MAX];

    public int reversePairs(int[] nums) {
        return counts(nums,0, nums.length-1);
    }

    public static int counts(int arr[], int l, int r) {

        if (l == r) {
            return 0;
        }
        int m = (l + r) / 2;
        return counts(arr, l, m) + counts(arr, m + 1, r) + merge(arr,l,m,r);
    }

    public static int merge(int arr[], int l, int m, int r) {
        int ans = 0;
        //统计
        //当左边大于右边的两倍, j往右移
        for (int i = l, j = m + 1; i <= m; i++) {
            while (j <= r && (long) arr[i] > (long) arr[j] * 2) {
                j++;
            }
            //ans
            ans += j - m - 1;
        }
        //merge过程
        int i = l;
        int a = l;
        int b = m + 1;
        while (a <= m && b <= r) {
            help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
        }
        while (a <= m) {
            help[i++] = arr[a++];
        }
        while (b <= r) {
            help[i++] = arr[b++];
        }
        for (int j = l; j <= r; j++) {
            arr[j] = help[j];
        }
        return ans;
    }

}
