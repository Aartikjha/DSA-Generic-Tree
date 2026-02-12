package tree;


import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;

public class LevelOrderZigZag {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void levelOrderZigzagTraversal(Node node) {        //1. REMOVE 2.PRINT 3.ADD IN STACK
		Stack<Node> mainStack = new Stack<>();
		mainStack.push(node);
		Stack<Node> childStack =  new Stack<>();
		int level = 1;
		
		while (!mainStack.isEmpty()) {
			node = mainStack.pop();
			System.out.print(node.data + " ");
			
			if (level % 2 == 1) {
			  for (int i = 0; i < node.children.size(); i++) {
				Node child = node.children.get(i);
				childStack.push(child);
			 }
			} else {
				for (int i = node.children.size() - 1; i >= 0; i--) {
					Node child = node.children.get(i);
					childStack.push(child);
				}
			}
			if (mainStack.size() == 0) {
				mainStack = childStack;
				childStack = new Stack<>();
				level++;
				System.out.println();
			}
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int[] arr = {10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1, -1};
			Node root = null;
			Stack <Node> stack = new Stack<>();
			for (int i = 0; i < arr.length; i++) {
				if (arr[i] == -1) {
					stack.pop();
				} else {
					Node temp = new Node();          // will create new node
					temp.data = arr[i];               // set the value in new node
					
					if (stack.size() > 0) {            // if stack size is greater than 0 then will add children to the top element of stack
						stack.peek().children.add(temp);
					} else {
						root = temp;                    // if it's no element in stack , will consider as root .
					}
					stack.push(temp);
				}
				
			}
			levelOrderZigzagTraversal(root);


	}

}
