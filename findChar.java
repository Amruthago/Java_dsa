package dsa;

public class findChar {
	public static void main(String a[])
	{
		String s="amrutha";
		char target='u';
		
		for(char c: s.toCharArray())
		{
			if(target==c)
			{
				System.out.println("element found");
				return;
			}
			
		}
		System.out.println("not found");
	}

}
