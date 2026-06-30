package com.LinkedList;


public class Main {
	public static void main(String[] args) {
		new Main().LinkedList();
	}
	public void LinkedList(){
		List<Integer> list = new LinkedList<>();
		list.add(20);
		list.add(80);
		list.add(0,15);
		list.add(30);
		list.add(40);
		list.add(list.size(),99);
		System.out.println(list);

	}
}
