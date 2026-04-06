package dsa;

public class StringPalin {
	public static void main(String args[])
	{
		String s="A man, a plan, a canal : panama";
		if(s.length()==0)System.out.println( "null");
		int left=0;
		int right=s.length()-1;
		while(left<right)
		{
			if(!Character.isLetterOrDigit(s.charAt(left)))
			{
				left++;
			}
			else if(!Character.isLetterOrDigit(s.charAt(right)))
			{
				right--;
			}
			else
			{
				if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right)))
						{
					System.out.println( false);
					break;
						}
				right--;
				left++;
			}
		}
			System.out.println("its palindram");
			
		
		
	}

}
