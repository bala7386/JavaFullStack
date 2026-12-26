

import java.util.*;
public class SplitArray 
{
	public static int countEven(int[]arr)
	{
		int count=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	public static void CopyElements(int[]arr,int[]arrE,int[]arrO)
	{
		int indexE=0;
		int indexO=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				arrE[indexE++]=arr[i];
			else
				arrO[indexO++]=arr[i];
		}
	}
	public static void main(String [] args)
	{
		int [] arr= {2,3,5,6,7,9,8};
		System.out.println(Arrays.toString(arr));
		int ce = countEven(arr);
		if(ce==0 || ce==arr.length)
			System.out.println("cannot split");
		int co=arr.length-ce;
		 int [] arrE=new int [ce];
		 int[] arrO=new int [co];
		 CopyElements(arr,arrE,arrO);
		 System.out.println(Arrays.toString(arrE));
		 System.out.println(Arrays.toString(arrO));
		 
				
				
		}
	}


