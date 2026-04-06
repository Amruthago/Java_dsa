package dsa;
import java.util.*;
public class QueueOperation {
	public static void main(String[] a)
	{
	Queue<Integer>q=new LinkedList<>();
	//INSERTING ELEMENTS
	q.add(34);
	q.add(4);
	q.add(24);
	q.add(54);
	q.add(64);
	q.offer(78);
	q.offer(56);
	System.out.println("all elements: "+q);
	System.out.println("remove element : "+q.poll());
	System.out.println("remove the element: "+q.remove());
	System.out.println("fetch elements: "+q.peek());
	System.out.println("fetch elemt: "+q.element());
	System.out.println("is emepty : "+q.isEmpty());
	System.out.println("elemts size: "+q.size());
	}
}
