import java.util.*;
class LeftRotation
{
	public static void LeftRotation(int [] arr)
{
		int temp=arr[0],lastindex=arr.length-1;
		for(int i=1;i<=arr.length-1;i++)
	{
			arr[i-1]=arr[i];
	}
	arr[lastindex]=temp;
}
public static void main(String [] args)
	{
	int [] arr={2,4,3,5,7,9};
	LeftRotation(arr);
	System.out.println(Arrays.toString(arr));
	}
}




	
