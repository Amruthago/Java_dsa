package dsa;

import java.util.Arrays;

public class TargetBinary {
	public static void main(String a[])
	{
		int[] arr= {3,7,8,9,11,14};
		int n=arr.length;
		int target=9;
		Arrays.sort(arr);
		int left=0;
		int right=n-1;
		while(left<=right)
		{
			int mid=left+(right-left)/2;
			if(arr[mid]==target)
			{
				System.out.println("foound");
				return;
			}
			else if(arr[mid]>target)
			{
				right=mid-1;
				
			}
			else
			{
				left=mid+1;
			}
			
			
		}
	}

}
