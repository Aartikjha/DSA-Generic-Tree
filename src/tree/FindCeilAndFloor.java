package tree;

import java.util.ArrayList;
import java.util.Stack;


public class FindCeilAndFloor {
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
		static int ceil;
		static int floor;
		
		public static void ceilAndFloor(Node node, int data) {    // TRAVEL AND CHANGE STRATEGY
			
			if (node.data > data) {      //smallest value in the tree that is strictly greater than data
				if (node.data < ceil) {
					ceil = node.data;
				}
			}
			if (node.data < data) {         //largest value in the tree that is strictly smaller than data        
				if (node.data > floor) {
					floor = node.data;
				}
			}
			for (Node child : node.children) {
				ceilAndFloor(child, data);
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
		   ceil = Integer.MAX_VALUE;
		   floor = Integer.MIN_VALUE;
		   
		   ceilAndFloor(root, 5);
		   System.out.println("CEIL: " + ceil);
		   System.out.println("FLOOR: " + floor);
		 
	}

}

//Approach You Used: Traversal + Update (Travel and Change)

//solution follows the “Travel and Change” strategy on a Generic Tree.

// traverse every node in the tree
//At each node, you compare its value with the given data
// Based on the comparison, you update global answers (ceil and floor)
//Ceil → “closest bigger value”

//Floor → “closest smaller value”
