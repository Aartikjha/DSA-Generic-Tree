package tree;

import java.util.ArrayList;
import java.util.Stack;

public class SearchElement {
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
	public static boolean searchElement(Node node, int data) {
		if (node.data == data) {
			return true;
		} 
		for (Node child : node.children) {
			boolean foundInChild = searchElement(child, data);
			 if (foundInChild) {
				 return true;
			 }
		}
		return false;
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
		  
		   boolean result =searchElement(root, 310);
		   System.out.println(result);
		 

	}

}


//Searching an Element (Recursive DFS)

//The search is performed using recursion (Depth First Search).
//Base case:
//If the current node’s data matches the target value, return true.
//
//Recursive case:
//Recursively search in each child of the current node.
//
//If the element is found in any child’s subtree, return true.
//
//If the element is not found in the current node or any of its children, return false.
