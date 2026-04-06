package dsa;

public class FiboItera {
	public static void main(String a[])
	{
		int sum=0;
		int b=1;
		for(int i=0;i<5;i++)
		{
			int n=sum+b;
			sum=b;
			b=n;
			System.out.println(n);
		}
		
	}

}
