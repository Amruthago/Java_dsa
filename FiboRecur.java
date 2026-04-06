package dsa;

public class FiboRecur {
	public static int fibonc(int n)
	{
		if(n<=1) {
			return n;
			
		}
		  
		
		return fibonc(n-1)+fibonc(n-2);
	}
	public static void main(String a[])
	{
		System.out.println(fibonc(5));
	}

}
