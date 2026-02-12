package tree;

import java.util.ArrayList;
import java.util.Stack;

public class MultiSolver {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}

    static int size;
    static int min;
    static int max;
    static int height;
    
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
   public static void multiSolver(Node node, int depth) {
	   size++;
	   min = Math.min(min, node.data);
	   max = Math.max(max, node.data);
	   height = Math.max(height, depth);
	   
	   for (Node child : node.children) {
		   multiSolver(child, depth + 1);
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
		   size = 0;
		   min = Integer.MAX_VALUE;
		   max = Integer.MIN_VALUE;
		   height = 0;
		   
		   multiSolver(root, 0);
		   System.out.println("Size: " + size);
		   System.out.println("min: " + min);
		   System.out.println("Max: " + max);
		   System.out.println("Height: " + height);
	}

}
//MultiSolver – Short Approach Note

//Perform a single DFS traversal of the generic tree.
//Maintain global variables for size, minimum, maximum, and height.
//At each node:
//
//Increment size.
//Update minimum and maximum using node data.
//Update height using the current depth.

//Recursively call the function for all children with depth + 1.
//This computes all required properties in one traversal.
