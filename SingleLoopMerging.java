

import java.util.Arrays;

public class SingleLoopMerging {
	public static int[] singleloopmerging(int[]arr,int[]brr)
	{
		int [] crr=new int[arr.length+brr.length];
		int index=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(i<=arr.length-1)
				crr[i]=arr[i];	
		else
			crr[i]=brr[index++];
	}
		return crr;
	}
	public static void main(String [] args)
	{
		int [] arr= {2,5,7,9};
		System.out.println(Arrays.toString(arr));
		int [] brr= {6,7,8};
		System.out.println(Arrays.toString(brr));
		int []crr=singleloopmerging(arr,brr);
		System.out.println(Arrays.toString(crr));
		
		
		
	}

}
