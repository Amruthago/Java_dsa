package dsa;

public class Insertionsort {
	public static void main(String a[])
	{
	int arr[] =new int[] {21,16,11,3};
	for(int i=1;i<arr.length;i++)
	{
		int num=arr[i];
		int j=i-1;
		while(j>=0 && arr[j]>num)
		{
			arr[j+1]=arr[j];
			j--;
		}
		arr[j+1]=num;
	}
for(int n: arr)
{
	System.out.println(n);
}
}
}
