package dsa;

public class targetNum {
	public static void main(String a[])
	{
int[] arr=new int[] {1,2,3,4,5,8,4,234};
int target=8;
int index=0;
for(int i=0;i<arr.length;i++)
{
	if(arr[i]==target)
	{
		index=i;
		System.out.println(index);
	}
	
}
}
}
