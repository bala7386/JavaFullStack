import java.util.*;
class DescendingOrder
{
	public static void DescendingOrder(int[] arr)
	{
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
			{
				if(arr[i]<arr[j])
				{
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}

				
			}
		}
	}
	public static void main(String[]args)
	{
		int[]arr={9,5,3,4,2,1};
		DescendingOrder(arr);
		System.out.println(Arrays.toString(arr));
	}
}
