package dsa;

public class Bubblesrt {
	public static void main(String[] a) {
	int arr[]=new int[] {1,13,11,3};
	int n=arr.length;
	boolean swapped;
	int count=0;
	for(int i=0;i<n-1;i++)
	{
		swapped=false;
		
		for(int j=0;j<n-1-i;j++)
		{
			if(arr[j]>arr[j+1])
			{
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
				swapped=true;
				count++;
			}
			
		}
		if(!swapped)break;
	}
	System.out.println("the swap count is:  "+ count);
	for(int num: arr) {
	System.out.println(num);
	}
	}
	

}
