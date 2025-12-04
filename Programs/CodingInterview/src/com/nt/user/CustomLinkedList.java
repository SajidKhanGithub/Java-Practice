package com.nt.user;

public class CustomLinkedList {
	
	Node head;
	
	static class Node{
		int data;
		Node next;
		
		//constructor declared to accept value for data
		public Node(int data) {
			this.data = data;
			next = null;
			
		}
	}
	
	//elements adding functionality
	//this method accept linked list data & after adding returns the same linked list
	public static CustomLinkedList insert(CustomLinkedList list, int data) {
		
		//1st element is added to the list through newNode
		Node newNode = new Node(data);
		
		//logic to add 1st element to list
		if(list.head == null) {
			list.head = newNode;
		}
		//if there are elements in the node then else part executes
		else {
			//if we add new element then traverse the element from 1st element to last & then add to the list
			Node last = list.head;
			
			//add null to the last element
			while(last.next != null) {
				last = last.next;
			}
			last.next = newNode;
		}
		
		return list;
	}
	public static void printList(CustomLinkedList list) {
		Node currentNode = list.head;
		System.out.println("listLinkedlist");
		
		while(currentNode != null) {
			System.out.println(currentNode.data);
			currentNode = currentNode.next;
		}
	}

	public static void main(String[] args) {
		CustomLinkedList list = new CustomLinkedList();
		insert(list, 1);
		
		insert(list, 3);
		insert(list, 4);
		insert(list, 2);
		printList(list);
		
		

	}

}
