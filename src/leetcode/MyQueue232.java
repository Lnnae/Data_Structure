package leetcode;

import java.util.Stack;

/**
 * @author 韩伟庆
 * @data 2026/6/25
 */
public class MyQueue232 {
    Stack<Integer> in = new Stack<>();
    Stack<Integer> out = new Stack<>();
    public void push(int x) {
        //进
        in.push(x);
    }

    public int pop() {
        //出
        if (out.isEmpty()){
            while(!in.isEmpty()){
               out.push(in.pop());
            }
        }
        return out.pop();
    }

    public int peek() {
        if (out.isEmpty()){
            while (!in.isEmpty()){
                out.push(in.pop());
            }
        }
        return out.peek();
    }

    public boolean empty() {
        return out.isEmpty() && in.isEmpty();
    }
}
