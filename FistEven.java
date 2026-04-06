package dsa;

public class FistEven {
	public static void main(String a[])
	{
		int[] arr=new int[] {1,4,3,2,5};
		int index=0;
		int num=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]% 2==0)
			{
				index=i;
				num=arr[i];
				break;
			}
		}
		System.out.println("fist even no: "+ num+" index at "+index);
	}

}
