class ProdOfOddElements 
{
	public static int ProdOfOddElements(int [] arr)
	{
		int prod=1;
		for (int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
			if (ele%2!=0)
		
			prod=prod*ele;
		}
			return prod;
	}
	public static void main(String[] args) 
	{
		int [] arr={1,3,2,4,6};
		int prod = ProdOfOddElements(arr);
		if(prod!=0)
		System.out.println("product of odd elements = " + prod);
		else
			System.out.println("no prod elements");
	}
}
