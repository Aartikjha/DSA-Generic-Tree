package tree;

import java.util.ArrayList;
import java.util.Stack;


public class MaximumSubtreeSum {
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
		static int maxSum = Integer.MIN_VALUE;
		static int maxSumNode = 0;
		
		public static int returnSumCalculateMaxSum(Node node) {    
	         int sum = 0;
	         for (Node child : node.children) {
	        	 int childSum = returnSumCalculateMaxSum(child);
	        	 sum += childSum;
	         }
	         sum += node.data; 
	      // TRAVEL AND CHANGE STRATEGY
	         if (sum > maxSum) {
	        	 maxSum = sum;
	        	 maxSumNode = node.data;
	         }
	         return sum;
		}
		//for each node:

//First, compute sums of all child subtrees
//Add the current node’s value
//This gives subtree sum rooted at node
		
//		This is the “travel and change” strategy:
//		You travel through the tree
//		You change global variables when a better answer appears
	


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
		   System.out.print("Sum of maximumSUmSubtree : ");
		   System.out.println(returnSumCalculateMaxSum(root));
	}
}

//What sum represents

//For a node X:
//sum(X) = X.data + sum(child1) + sum(child2) + ...

//This is the definition of subtree sum.
//The parent cannot compute its own subtree sum unless each child returns its subtree sum.
