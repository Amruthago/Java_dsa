package dsa;

public class KandeneAlgo {
	public static void main(String a[])
	{
		int[] arr= {-2,-4,5,2,4,-4,-5,-5,4,5};
		int max=arr[0];
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum+=arr[i];
			max=Math.max(max, sum);
			if(sum<0)
			{
				sum=0;
			}
		}
		System.out.println(max);
	}

}
