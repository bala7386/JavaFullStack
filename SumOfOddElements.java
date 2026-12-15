class SumOfOddElements 
{
	public static int SumOfOddElements(int [] arr)
	{
		int sum=0;
		for (int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
			if (ele%2!=0)
			sum=sum+ele;
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		int [] arr={1,3,2,4,5,6};
		int sum=SumOfOddElements(arr);
		if(sum!=0)
		System.out.println("sum of odd elements = " + sum);
		else
			System.out.println(" no odd elements ");
	}
}
	

