package dsa;
import java.util.*;

public class CollectionExample {
	public static void main(String a[])
	{
	ArrayList<String> al=new ArrayList<>();
	al.add("amrutha");
	al.add("chadanaa");
	al.add("fayeedaa");
	al.add("ertyuibn");
	al.add("oiuytre");
	System.out.println(al);
	
	ListIterator<String> itr = al.listIterator();
	while(itr.hasNext())
	{
		if(itr.next().equals("ertyuibn"))
		{
			itr.set("aejun");
		}
	}
	
	System.out.println(al);
	

}
}
