package leetcode;

import java.util.Stack;

/**
 * @author 韩伟庆
 * @data 2026/6/24
 */
public class MinStack155 {
    /*
    *   MinStack() 初始化堆栈对象。
        void push(int value) 将元素 value 推入堆栈。
        void pop() 删除堆栈顶部的元素。
        int top() 获取堆栈顶部的元素。
        int getMin() 获取堆栈中的最小元素
    * */
//    Stack<Integer> data;
//    Stack<Integer> min;
//    public MinStack155() {
//         data = new Stack<>();
//         min = new Stack<>();
//
//    }
//
//    public void push(int value) {
//        data.push(value);
//        if (min.isEmpty() || value <= min.peek())
//        {
//            min.push(value);
//        }else{
//            min.push(min.peek());
//        }
//    }
//
//    public void pop() {
//        data.pop();
//        min.pop();
//    }
//
//    public int top() {
//        return data.peek();
//    }
//
//    public int getMin() {
//        return min.peek();
//    }

    public int[] data;
    public int[] min;
    int size= 0;
    //用数组代替栈
    public MinStack155() {
        data = new int[8081];
        min  = new int[8081];
    }

    public void push(int value) {
        data[size]=value;
        if (size==0 || value < min[size-1]){
            min[size]=  value;
        }else {
            min[size] = min[size-1];
        }
        size++;
    }

    public void pop() {
        size--;     //弹出
    }

    public int top() {
        return data[size-1];    //获取顶部
    }

    public int getMin() {
        return min[size-1]; //获取最小的
    }
}
