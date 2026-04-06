package dsa;

import java.util.Arrays;

public class ZeroMove {
	public static void main(String args[])
	{
		int[] arr=new int[] {1,0,9,0,8,0,7,0,6,0,5,3,2};
		int ind=0;
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0)
			{
				arr[ind]=arr[i];
				ind++;
			}
		}
		while(ind<arr.length)
		{
			arr[ind]=0;
			ind++;
		}
		
		for(int n:arr)
		{
			System.out.print(n+" ");
		}
		
		
	}

}
