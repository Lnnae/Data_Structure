package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/25
 */
//归并排序
public class sortArray_guibingpaixu {
    public static int[] help = new int[50001];

    public int[] sortArray(int[] nums) {
        if (nums.length > 1) {
            //sort(nums, 0, nums.length - 1);
            sort2(nums);
        }
        return nums;
    }

    //非递归版本
    public static void sort2(int arr[]) {
        int length = arr.length;                    //step <<= 1 等价于 step *= 2
        for (int l, m, r, step = 1; step < length; step <<= 1) {
            l = 0;
            while (l < length) {
                m = l + step - 1;   // 找到左边段的末尾
                if (m + 1 >= length) {
                    break;
                }
                r = Math.min(l + (step << 1), length - 1);// 找到右边段的末尾
                merge(arr, l, m, r);
                l = r + 1;
            }
        }
    }


    public static void sort(int[] arr, int l, int r) {
        if (l == r) {
            return;
        }
        //先求中间值
        int m = (l + r) / 2;
        sort(arr, l, m);
        sort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    //merge:合并
    public static void merge(int[] arr, int l, int m, int r) {
        int i = l;    //左
        int a = l;    //help指
        int b = m + 1;  //中间

        while (a <= m && b <= r) {  // 双指针比大小，谁小谁进
            help[i++] = arr[a] <= arr[b] ? arr[a++] : arr[b++];
        }
        while (a <= m) { //左边的剩余
            help[i++] = arr[a++];
        }
        while (b <= r) { //右边的剩余 都给到help
            help[i++] = arr[b++];
        }
        for (int j = l; j <= r; j++) { //拷贝到arr数组中
            arr[j] = help[j];
        }
    }

    public static void main(String[] args) {
        int[] ints = new int[500];
    }
}
