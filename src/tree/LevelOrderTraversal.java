package tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;


public class LevelOrderTraversal {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void levelOrderTraversal(Node node) {        //1. REMOVE 2.PRINT 3.ADD IN QUEUE
		Queue<Node> queue = new ArrayDeque<>();
		queue.add(node);
		
		while (!queue.isEmpty()) {
			node = queue.remove();
			System.out.print(node.data + " ");
			
			for (Node child : node.children) {
				queue.add(child);
			}
		}
		System.out.println(".");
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
			levelOrderTraversal(root);

	}

}
