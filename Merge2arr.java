package dsa;

import java.util.*;

public class Merge2arr {
	public static void main(String args[])
	{
		int[] a1= {1,4,6,7,2};
		int[] a2= {2,6,89,4567,56789,8765};
		int[] a3=new int[a1.length+a2.length];
		
		for(int i=0;i<a1.length;i++)
		{
			a3[i]=a1[i];
		}
		for(int  j=0;j<a2.length-1;j++)
		{
			a3[a2.length+j]=a2[j];
		}
		
		Arrays.sort(a3);
		for(int n:a3)
		{
			System.out.print(n+" ");
		}
	}

}
