package dsa;
public class MInSubstring {
	public static String minWindow(String s,String t)
	{
		int map[]=new int[246];
		for(char c: t.toCharArray())
		{
			map[c]++;
		}
		int left=0;
		int count=t.length();
		int start=0;
		int minLEn=Integer.MAX_VALUE;
		for(int right=0;right<s.length();right++)
		{
			if(map[s.charAt(right)]>0)
			{
				count--;
			}
			map[s.charAt(right)]--;
			while(count==0)
			{
				if(right-left+1<minLEn)
				{
					minLEn=right-left+1;
				start=left;
				}
				map[s.charAt(left)]++;
				if(map[s.charAt(left)]>0)
				{
					count++;
				}
                  left++;				
                  
			}
		}
		if(minLEn==Integer.MAX_VALUE)
		{
			return "";
		}else {
			return s.substring(start, minLEn+start);
		}
	}
	public static void main(String[] a)
	{
		String s="beachbhacb";
		String t="abc";
		String res=minWindow(s,t);
		System.out.println(res);
	}

}
