package dsa;
import java.util.*;
public class StringCheck {
	public static void main(String a[])
	{
		String s=")])}";
		Stack<Character>st=new Stack<>();
		for(char ch: s.toCharArray())
		{
			if(ch=='[' || ch=='{' || ch=='(')
			{
				st.push(ch);
			}
		
	
			else
				{
				
				char val=st.pop();
				if(st.isEmpty())System.out.println( true);
				
	
		if(val!='('&& ch==')' || val!='{'&& ch=='}' || ch==']' && val!='[')
		{
			System.out.println( false);
			break;
		}
		}
			}
		System.out.println(true);
	}

}
