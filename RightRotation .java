import java.util.*;
class RightRotation 
{
	public static void RightRotation(int [] arr)
	{
		int lastindex=arr.length-1;
		int temp=arr[lastindex];
			for (int i=lastindex-1;i>=0;i--)
			{
			arr[i+1]=arr[i];
			}
			arr[lastindex]=temp;
	}
	public static void main(String[] args) 
	{
		int [] arr={5,7,9,5,0,1};
        System.out.println(Arrays.toString(arr));
		RightRotation(arr);
		System.out.println(Arrays.toString(arr));
	}
}
