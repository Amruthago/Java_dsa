package dsa;
import java.util.*;
public class NumbinaSear {
	public static void main(String a[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the size of the array: ");
		int n=sc.nextInt();
		int[] arr= new int[n];
		int mid=0;
		System.out.println("enter the values: ");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
			
		}
		sc.close();
		int target=40;
		int left=0;
				int right=arr.length-1;
		Arrays.sort(arr);
		while(left<=right)
		{
			mid=left+(right-left)/2;
			
			if(target==arr[mid])
			{
				System.out.println("found");
				return;
			}
			else if(target>arr[mid])
			{
				left=mid+1;
			
			}
			else
			{
				right=mid-1;
			}
		}
		
		
	}

}
