package dsa;

public class ChangeString {
	public static int Change(String s,int k)
	{
		int map[]=new int[26];
		int left=0;
		int maxlen=0;
		int maxfreq=0;
		for(int right=0;right<s.length();right++)
		{
			char ch=s.charAt(right);
			map[ch-'A']++;
			maxfreq=Math.max(maxfreq, map[ch-'A']);
			
			if((right-left+1)-maxfreq>k)
			{
				map[s.charAt(left)-'A']--;
				left++;
			}
			maxlen=Math.max(maxlen, right-left+1);
		}
		return maxlen;
	}
	public static void main(String[] a)
	{
		String s="AABABCC";
		int k=2;
		int res=Change(s,k);
		System.out.println(res);
	}

}
