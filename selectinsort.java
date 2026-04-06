package dsa;

public class selectinsort {
	public static void main(String a[]) {
	int arr[]=new int[] {23,45,65,12,56};
	for(int i=0;i<arr.length-1;i++)
	{
		int min=i;
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[j]<arr[min])
			{
				min=j;
				
			}
		}
		int temp=arr[i];
		arr[i]=arr[min];
		arr[min]=temp;
	}
	for(int num: arr)
	{
		System.out.println(num);
	}
	}

}
