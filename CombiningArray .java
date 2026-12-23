

import java.util.Arrays;

public class CombiningArray 
{
	public static int[] combiningarray(int [] arr,int [] brr)
	{
		int crr[]=new int[arr.length+brr.length];
				int index=arr.length;
		for(int i=0;i<=arr.length-1;i++)
		{
			crr[i]=arr[i];
		}
		for(int i=0;i<=brr.length-1;i++)
		{
			crr[index++]=brr[i];
		}
		return crr;
	}
	public static void main(String [] args)
	{
		int [] arr= {2,5,7,9};
		System.out.println(Arrays.toString(arr));
		int [] brr= {6,7,8};
		System.out.println(Arrays.toString(brr));
		int [] crr=combiningarray(arr,brr);
		System.out.println(Arrays.toString(crr));
	}
		
	

}
