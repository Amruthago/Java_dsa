package dsa;

public class StringreverRec {
	public static String srinrever(String str)
	{
		int n=str.length();
		if(str.length()<=1)
		{
			return str;
		}
		return str.charAt(n-1)+(srinrever(str.substring(n,n-1)));
	}
	public static void main(String a[])
	{
		System.out.println(srinrever("abcd"));
	}

}
