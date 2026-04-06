package dsa;

import java.util.Arrays;

public class IndexBinary {
	public static  int Binary(int[] nums,int left,int right,int target){
		Arrays.sort(nums);
		
		while(left<=right)
		{
			int mid=left+(right-left)/2;
			if(nums[mid]==target)
			{
				
				System.out.println("foound");
				break;
			}
			
			else if(nums[mid]>target)
			{
				right=mid-1;
				
			}
			else 
			{
				left=mid+1;
			}
		}
	
			return left;	
		
		
		
	}
		public static void main(String a[])
		{
			int[] arr= {1,3,5,6};
			
			
			int res=Binary(arr,0,arr.length-1,2);
			System.out.println(res);
		}

	
	}
