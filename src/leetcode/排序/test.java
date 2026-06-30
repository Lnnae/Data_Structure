package leetcode.排序;

/**
 * @author 韩伟Q
 */
public class test {

    public static void main(String[] args) {
        int i[] = {1, 3, 2, 2, 4, 3, 5};
        process(i, 0, i.length - 1);
        for (int num : i) {
            System.out.print(num + " ");
        }

    }
    public static void process(int[] arr, int L, int R) {
        if (L == R) {
            return;
        }
        //求出middle中间
        int mid = L + ((R - L) >> 1);
        process(arr, L, mid);
        process(arr, mid + 1, R);
        merge(arr,L,mid,R);

    }

    public static void merge(int[] arr, int L, int M, int R) {
        int[] help = new int[R - L + 1];
        int i = 0;
        int p1 = L;
        int p2 = M + 1;
        //防止越界
        while (p1 <= M && p2 <= R) {
            help[i++] = arr[p1] <= arr[p2] ? arr[p1++] : arr[p2++];
        }
        while (p1 <= M) {
            help[i++] = arr[p1++];
        }
        while (p2 <= R) {
            help[i++] = arr[p2++];
        }
        for (int j = 0; j < help.length; j++) {
            arr[L + j] = help[j];
        }

    }

}
