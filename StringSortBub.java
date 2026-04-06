package dsa;

public class StringSortBub {
	public static void main(String a[])
	{
		String []arr= {"bahubali", "rana", "devasena", "kiran"};
		int n=arr.length;
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1-i;j++)
			{
				
				if(arr[j].length()>arr[j+1].length())
				{
					String temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
			}
		}
		for(String s: arr)
		{
			System.out.print(s+" ");
		}
	}

}
