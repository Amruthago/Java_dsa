package dsa;

import java.util.Arrays;

public class BirCake {
	public static int Candles(int arr[])
	{
		int max=Integer.MIN_VALUE;
		int count=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				
				max=arr[i];
				
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			if(max==arr[i])
			{
				count++;
			}
		}
		return count;
	}
	public static void main(String[] a)
	   {
		int num[]= {1,5,6,7,8,9,9,9,9,4,5};
		int res=Candles(num);
		System.out.println(res);
		}
	}


