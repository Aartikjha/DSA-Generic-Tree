package tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;


public class LinearizeGenericTree {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void linearize(Node node) { 
		for (Node child: node.children) {
			linearize(child);
		}
		while (node.children.size() > 1) {
		Node last =node.children.remove(node.children.size()-1); // removing last child
		Node secondLast = node.children.get(node.children.size()-1);
		Node secondLastTail = getTail(secondLast);
		secondLast.children.add(last);
	}
	}
	private static Node getTail(Node node) {
		while(node.children.size()== 1) {
			node = node.children.get(0);
		}
		return node;
	
	}
	public static Node linearize2(Node node) {
		if (node.children.size() == 0) {
			return node;
		}
		Node lastTail = linearize2(node.children.get(node.children.size()-1));
		while(node.children.size() > 1) {
			Node last =node.children.remove(node.children.size()-1); // removing last child
			Node secondLast = node.children.get(node.children.size()-1);
			Node secondLastTail = linearize2(secondLast);
			secondLastTail.children.add(last);
		}
		   return lastTail;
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
			linearize2(root);
			 display(root);
			 


	}

}
