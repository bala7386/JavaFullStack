

import java.util.Arrays;

public class CopyThreeArrays {
	public static int[] copythreeelements(int[]arr,int[]brr,int[]crr)
	{
		int [] drr=new int[arr.length+brr.length+crr.length];
		int index1=0,index2=0,index3=0;
		for(int i=0;i<=drr.length-1;i++)
		{
			if(i<=arr.length-1)
				drr[i]=arr[index1++];
			else if(i<=(arr.length+brr.length)-1)
				drr[i]=brr[index2++];
			else
				drr[i]=crr[index3++];
		}
		return drr;
		}
	public static void main(String [] args)
	{
		int [] arr= {2,5,7,8,9};
		System.out.println(Arrays.toString(arr));
		int [] brr= {9,8,6};
		System.out.println(Arrays.toString(brr));
		int [] crr= {8,3,2,5};
		System.out.println(Arrays.toString(crr));
		int [] drr=copythreeelements(arr,brr,crr);
		System.out.println(Arrays.toString(drr));
	}
		
	}
	


