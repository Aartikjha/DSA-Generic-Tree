package tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;


public class LevelOrderLinewiseTraversal {
	private static class Node {
		int data;
		ArrayList<Node> children = new ArrayList<>();
	}
	public static void levelOrderLinewiseTraversal(Node node) {        //1. REMOVE 2.PRINT 3.ADD IN QUEUE
		Queue<Node> mainQueue = new ArrayDeque<>();
		mainQueue.add(node);
		Queue<Node> childQueue =  new ArrayDeque<>();
		
		while (!mainQueue.isEmpty()) {
			node = mainQueue.remove();
			System.out.print(node.data + " ");
			
			for (Node child : node.children) {
				childQueue.add(child);
			}
			if (mainQueue.size() == 0) {
				mainQueue = childQueue;
				childQueue = new ArrayDeque<>();
				System.out.println();
			}
		}
		System.out.println(".");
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
			levelOrderLinewiseTraversal(root);


	}

}



//✅ Approach (Two Queues Method)
//
//Create two queues-----------------
//mainQueue → stores nodes of the current level
//childQueue → stores nodes of the next level
//
//Add the root node to mainQueue
//Repeat until mainQueue is empty
//Remove one node from mainQueue
//Print its data

//Add all its children to childQueue
//When current level is finished

//If mainQueue becomes empty:
//Print a new line
//Assign childQueue to mainQueue
//Create a new empty childQueue
//Continue the process until all levels are printed
