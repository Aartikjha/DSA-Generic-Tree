package tree;

import java.util.ArrayList;
import java.util.Stack;


public class AreTreeSimilar {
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
	public static boolean areTreeSimilar (Node n1, Node n2) {
		if (n1.children.size() != n2.children.size()) {
			return false;
		}
		for (int i = 0; i < n1.children.size(); i++) {
			Node c1 = n1.children.get(i);
			Node c2 = n2.children.get(i);
			
			if(areTreeSimilar(c1, c2) == false) {
				return false;
			}
			
		}
		return true;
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
		int[] arr2 = {
			    1, 2, 5, -1, 6, -1, -1,
			    3, 7, -1, 8, 9, -1, 10, -1, -1,
			    4, -1, -1,11,12,-1,-1,
			    -1
			};

		Node root2 = null;
		Stack<Node> stack2 = new Stack<>();

		for (int i = 0; i < arr2.length; i++) {
		    if (arr2[i] == -1) {
		        stack2.pop();
		    } else {
		        Node temp = new Node();
		        temp.data = arr2[i];

		        if (stack2.size() > 0) {
		            stack2.peek().children.add(temp);
		        } else {
		            root2 = temp;
		        }
		        stack2.push(temp);
		    }
		}

		   display(root);
		   boolean result = areTreeSimilar(root, root2);
		   System.out.println(result);

	

	}

}

//Base Condition
//
//If the number of children of n1 and n2 is not equal:
//
//Trees are not similar
//
//Return false
//
//🔹 Recursive Comparison
//
//Traverse children index by index
//
//Recursively compare corresponding child nodes
//
//If any pair of children is not similar:
//
//Return false
//
//🔹 Success Case
//
//If all corresponding children are similar:
//
//Return true
