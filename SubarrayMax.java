package dsa;

public class SubarrayMax {
	public static void main(String a[])
	{
		int[] arr= {2,1,5,1,3,2};
		int k=3;
		int sum=0;
		int n=arr.length;
		int max=arr[0];
		for(int i=0;i<k;i++)
			
		{
			sum+=arr[i];
		}
		max=sum;
		for(int j=k;j<n;j++)
		{
			sum=sum+arr[j]-arr[j-k];
			max=Math.max(max,sum);
		}
		System.out.println(max);
	}

}


