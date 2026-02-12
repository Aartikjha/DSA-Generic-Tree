package tree;

import java.util.ArrayList;
import java.util.Stack;


public class IterativePrePostTraversal {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	static class Pair {
		Node node;
		int state;
		
		Pair(Node node, int state) {
			this.node = node;
			this.state = state;
		}
	}
	public static void iterativeTraversal(Node node) {
		Stack<Pair> st = new Stack<>();
		st.push(new Pair(node, -1));
		
		String pre = "";
		String post = "";
		
		while(!st.isEmpty()) {
			Pair top = st.peek();
			if (top.state == -1) {
				pre += top.node.data +" ";
				top.state++;
			}
			else if (top.state == top.node.children.size()) {
				post += top.node.data + " ";
				st.pop();
			} else {
				Pair cp = new Pair(top.node.children.get(top.state), -1);
				st.push(cp);
				
				top.state++;
			}
		}
		System.out.println("Pre Traversal: "+pre);
		System.out.println("Post Traversal: "+post);
		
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
		   iterativeTraversal(root);


	}

}
