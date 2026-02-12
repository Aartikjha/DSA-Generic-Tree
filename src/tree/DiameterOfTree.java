package tree;

import java.util.ArrayList;
import java.util.Stack;

public class DiameterOfTree {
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
	static int diameter = 0;
	static int calculateDiamReturnHeight(Node node) {
		int dht = -1;      //deepest height
		int sdht = -1;      // second deepest height
		
		for (Node child : node.children) {
			int ch = calculateDiamReturnHeight(child);  //  ch - child height
			if (ch > dht) {
				sdht = dht;
				dht = ch;
			} else if(ch > sdht){
				sdht = ch;
			}
		}
		int total = dht + sdht + 2;
		if (total > diameter) {
			diameter = total;
		}
		dht += 1;
		return dht;
		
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
					root = temp;                    // if there's no element in stack , will consider as root .
				}
				stack.push(temp);
			}
		}
		   display(root);
		   int h = calculateDiamReturnHeight(root);
		   System.out.println(h);
	}

}

//Time & Space Complexity
//
//Time: O(n) (each node visited once)
//
//Space: O(h) recursion stack

//Diameter of Generic Tree – Approach (Short Notes)

//Use post-order traversal
//At every node:
//Find deepest height (dht) and second deepest height (sdht) among children
//Diameter passing through current node:

//dht + sdht + 2
//Update global diameter if this value is maximum
//Return height to parent:
//height = dht + 1


//Return what parent needs (height)
//👉 Update what problem asks (diameter)
