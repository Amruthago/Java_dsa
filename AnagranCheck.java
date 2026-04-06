package dsa;
import java.util.*;
public class AnagranCheck {
	public static void main(String a[])
	{
		String s1="silent";
	char[] ch=s1.toCharArray();
	int left=0;
	int right=s1.length()-1;
	while(left<right)
	{
		char ss=ch[left];
		ch[left]=ch[right];
		ch[right]=ss;
		left++;
		right--;
	}
	for(char c: ch)
	{
		System.out.print(c+" ");
		
	}
	}

}
