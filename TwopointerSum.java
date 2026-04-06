package dsa;

import java.util.Arrays;

public class TwopointerSum {
	public static void main (String args[]) {
	int[] arr= {2,5,6,7,8,9,1};
	int trager=10;
	Arrays.sort(arr);
	int left=0;
	
	int right=arr.length-1;
	while(left<right)
		
	{
		int sum=arr[left]+arr[right];
		if(sum==trager)
		{
			System.out.print(arr[left]+" "+arr[right]);
			return;
		}
		else if(sum<trager)
		{
			left++;
			
		}
		else
		{
			right--;
		}
		
		
	}
	}

}
