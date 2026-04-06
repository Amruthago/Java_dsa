package dsa;

public class FndName {
	public static void main(String a[])
	{
		String[] s=new String[] {"sky", "is","blue","and","cloudy"};
		String target="is";
		boolean found=false;
		for(String nam: s)
		{
			if(nam.equals(target))
			{
				found=true;
				break;
			}
		}
		System.out.println(found? "prrsebt" : "absent");
	}

}
