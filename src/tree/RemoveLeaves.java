package tree;

import java.util.ArrayList;
import java.util.Stack;

public class RemoveLeaves {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void removeLeaves(Node node) {
		for (int i = node.children.size()-1; i >= 0; i--) {                                         // Pre-order traversal
			Node child = node.children.get(i);
			if (child.children.size() == 0) {
				node.children.remove(child);
			}
		}
		for (Node child : node.children) {
			removeLeaves(child);
		}
		
		
	}
	public static void display(Node node) {
	    System.out.print(node.data + " -> ");
	    for (Node child : node.children) {
	        System.out.print(child.data + ", ");
	    }
	    System.out.println();

	    for (Node child : node.children) {
	        display(child);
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
			  display(root);
			 removeLeaves(root);
			 display(root);

	}

}
//if we remove elements in arraylist, loop should start from end otherwise will get error.
