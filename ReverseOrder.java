import java.util.*;
class ReverseOrder
{
	public static int[] ReverseOrder(int [] arr)
	{
		int [] brr=new int[arr.length];
		int index=brr.length-1;
		for(int i=0;i<=arr.length-1;i++)
		{
			brr[index--]=arr[i];
		}
		return brr;
	}
	public static void main(String [] args)
	{
		int [] arr={2,4,7,9,3};
		System.out.println(Arrays.toString(arr));
		int [] brr=ReverseOrder(arr);
		System.out.println(Arrays.toString(brr));
	}
}
		
