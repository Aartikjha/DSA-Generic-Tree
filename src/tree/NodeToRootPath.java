package tree;

import java.util.ArrayList;
import java.util.Stack;


public class NodeToRootPath {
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
	public static ArrayList<Integer> nodeToRootPath(Node node, int data) {
		if (node.data == data) {
			ArrayList<Integer> list = new ArrayList<>();
			list.add(node.data);
			return list;
			}
		for (Node child : node.children) {
			ArrayList<Integer> pathToChild = nodeToRootPath(child, data);
			if (pathToChild.size() > 0) {
			pathToChild.add(node.data);
			return pathToChild;
			}
		}
		return new ArrayList<>();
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
		   System.out.println(nodeToRootPath(root, 110));

	}

}

//3Node to Root Path Logic (Recursive DFS)
//The function nodeToRootPath(Node node, int data) returns an ArrayList<Integer>.
//
//🔹 Base Case
//
//If the current node’s data matches the given value:
//Create a new list.
//Add the node’s data to the list.
//Return the list.
//
//🔹 Recursive Case
//
//Recursively call the function for each child.
//If a child returns a non-empty path:
//Add the current node’s data to that path.
//Return the updated path.
//
//🔹 Failure Case
//If the value is not found in the current node or any of its children:
//Return an empty list.
