import java.util.*;
class PrintEvenElements

{
	public static void printEvenElements(int arr[])
	{
		System.out.println("Even Elements");
		for (int i=0;i<=arr.length-1 ;i++ )
		{
			int ele = arr[i];
			if (ele%2==0)
			{
				System.out.println(ele);
			}
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of an Array");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		for (int i=0;i<=arr.length-1 ;i++ )
		{
			System.out.println("Enter the value for the index "+i);
			arr[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(arr));
		
		printEvenElements(arr);
	}
}
