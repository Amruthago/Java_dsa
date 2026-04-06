package dsa;

public class Stringss {
public static void main(String a[])
{
	String nam1="Amrutha";
	String nam2="Ammu";
	System.out.println(nam1.charAt(0));
	System.out.println(nam1.length());
	System.out.println(nam1.codePointAt(0));
	System.out.println(nam1.codePointBefore(1));
	System.out.println(nam1.codePointCount(4, 5));
	System.out.println(nam1.compareTo(nam2));//0->if its equal, +ve->its bigger,-ve->its lesser
	System.out.println(nam1.compareToIgnoreCase(nam2));
}
}
