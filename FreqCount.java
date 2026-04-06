package dsa;

public class FreqCount {
	public static void main (String a[]){
	int count[]=new int[10];
	int arr1[]=new int[] {1,2,3,1,2,3,1,2};
	int num=0;
	
	
for(int i=0;i<arr1.length;i++)
{
	num=arr1[i];
	count[num]++;
}
	for(int i=0;i<count.length;i++)
	{
		if(count[i]>0)
		{
		System.out.println(i+"-- " +count[i]);
	}
	}
	}

}
