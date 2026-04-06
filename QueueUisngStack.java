package dsa;
import java.util.*;
public class QueueUisngStack {


	Stack<Integer>s1=new Stack<>();//input stack
	Stack<Integer>s2=new Stack<>();//output stack
	
	
	public void push(int a)
	
	{
		s1.push(a);
		
	}
	public int peek()
	{
		if(s2.isEmpty())
		{
			while(!s1.isEmpty())
			{
				s2.push(s1.pop());
			}
		}
		return s2.peek();
		
	}
	
	
	public boolean empty()
{
		return s1.isEmpty() && s2.isEmpty();
		}
	
	public int pop() {
		peek();
		return s2.pop();
		
	}
	public static void main(String[] a)
	{
		QueueUisngStack q=new QueueUisngStack();
		q.push(12);
		q.push(2);
		q.push(112);
		q.push(72);
		q.push(82);
		System.out.println("peek element: "+q.peek());
		System.out.println("pop elemnts: "+q.pop());
		System.out.println("empty elemnts: "+q.empty());
	}
}

