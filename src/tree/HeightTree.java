package tree;

import java.util.ArrayList;
import java.util.Stack;

public class HeightTree {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static int height(Node node) {
		int height = -1;               // initially it is -1, as it's edge based height if we need node based it will be 0.
		
		for (Node child : node.children) {
			int childHeight = height(child);
			height = Math.max(childHeight, height);
		}
		height = height + 1;
		return height;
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
			  

			   int height = height(root);
			   System.out.println("Height of the Generic Tree  : "+ height);

	}

}
