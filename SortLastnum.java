package dsa;

public class SortLastnum {
	public static void main(String a[])
	{
		int[] arr= new int[] {23,49,22,36};
		int n=arr.length;
	
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1-i;j++)
			{
				if((arr[j] %10)>(arr[j+1]%10))
				{
					int temp1=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp1;
				}
			}
		}
		for(int num: arr)
		{
			System.out.println(num);
		}
	}

}
