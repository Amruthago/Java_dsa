package dsa;
import java.util.*;

 class Node
	{
		Node next;
		int data;
	
	
	public Node(Node next1,int data1)
	{
		this.next=next1;
		this.data=data1;
	}
	public Node(int data1)
	{
		this.next=null;
		this.data=data1;
	}
	
	
	 public static void printLL(Node head)
	 {
		 while(head!=null)
		 {
			 System.out.print(head.data+" ");
			 head=head.next;
		 }
	 }
	 
	 public static void deletNode(Node head)
	 {
		 while(head.next!=null)
		 {
			 head=head.next;
			 System.out.print(head.data+" ");
			 
		 }
		 System.out.println();
		 return;
		 
	 }
	 public static Node reverse(Node head)
	 {
		 if(head==null)return null;
		 if(head.next==null)return null;
		 Node prev=null;
		 Node currnode=head;
		 while(currnode.next!=null)
		 {
			 Node front=currnode.next;
			 currnode.next=prev;
			 prev=currnode;
			 currnode=front;
			 
		 }
		 head=prev;
		 return head;
	 }
	 public static Node Deletpos(Node head, int pos)
	 {
		 Node n=head;
		 for(int i=1;i<pos-1;i++)
		 {
			 n=n.next;
			 
		}
		 Node del=n.next;
		 Node nextt=del.next;
		 n.next=nextt;
		 return head;
	 }
	
}
	public class LinkedlistDel {
		public static void main(String[] a)
		{
			int[] arr= {2,5,7,8,5};
			Node head=new Node(arr[0]);
			Node temp=head;
			for(int i=1;i<arr.length;i++)
			{
				temp.next=new Node(arr[i]);
				temp=temp.next;
			}
			System.out.println("the original list :");
			Node.printLL(head);
			System.out.println(" ");
			
			System.out.println("afer deleting 1st node: ");
			Node.deletNode(head);
			
			head=Node.reverse(head);
			Node.printLL(head);
		}
	}
	
	
