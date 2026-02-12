package tree;

import java.util.ArrayList;
import java.util.Stack;

public class PredecessorAndSuccessor {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void display (Node node) {
		String str = node.data + "->";
		for (Node child : node.children) {
			str += child.data + ",";
		}
		str += ".";
		System.out.println(str);
		
		for (Node child : node.children) {
			display(child);
		}
	}
	static int state;
	static Node predecessor;
	static Node successor;
	public static void predecessorAndSuccessor(Node node, int data) {
		if (state == 0) {
			if (node.data == data) {
				state = 1;
			} else {
				predecessor = node;
			}
		} else if (state == 1) {
			state = 2;
			successor = node;
		} 
		for (Node child : node.children) {
			predecessorAndSuccessor(child, data);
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
		   predecessor = null;
		   successor = null;
		  predecessorAndSuccessor(root, 90);
		  if (predecessor == null) {
			  System.out.println("Predecessor Not Found");
		  } else {
			  System.out.println("Predecessor Found : " + predecessor.data);
		  }
		  if (successor == null) {
			  System.out.println("Successor Not Found");
		  } else {
			  System.out.println("Successor Found : " + successor.data);
		  }
	}

}
