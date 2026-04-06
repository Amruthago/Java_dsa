package dsa;

import java.util.*;

public class CharFreqCount {
	public static void main(String a[])
	{
		String s="succcess";
		Map<Character,Integer>map=new HashMap<>();
		for(char c: s.toCharArray())
			
		{
			map.put(c,map.getOrDefault(c,0)+1);

			}
		System.out.println(map);
		int max=0;
		char  maxCh='\0';
		for(Map.Entry<Character,Integer>entry: map.entrySet())
		{
			if(entry.getValue()>max)
			{
				max=entry.getValue();
				maxCh=entry.getKey();
				
			}
			else if(entry.getValue()==max)
			{
				if(entry.getKey()<maxCh)
				{
					max=entry.getValue();
					maxCh=entry.getKey();
				}
			
			}
		}
			System.out.println(max+" "+maxCh);
		
	}

}
