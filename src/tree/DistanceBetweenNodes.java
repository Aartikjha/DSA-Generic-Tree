package tree;

import java.util.ArrayList;
import java.util.Stack;


public class DistanceBetweenNodes {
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
	public static int distanceBetweenNodes(Node node, int d1, int d2) {
		ArrayList<Integer> p1 = nodeToRootPath(node, d1);
		ArrayList<Integer> p2 = nodeToRootPath(node, d2);
		
		int i = p1.size()-1;
		int j = p2.size()-1;
		
		while (i >= 0 && j >= 0 && p1.get(i) == p2.get(j)) {
			i--;
			j--;
		}
		i++;
		j++;
		return i+ j;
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
		   
		   int distance = distanceBetweenNodes(root , 70, 110);
		   System.out.println(distance);

	

	}

}
//Approach :
//Distance Between Two Nodes Logic
//Find node-to-root paths for both nodes:
//p1 → path of d1
//p2 → path of d2
//Start comparing both paths from the root side (end of lists).
//Move backwards while nodes are common.
//Stop when values differ.
//The remaining nodes in both paths represent the distance.
