class ProdOfElements 
{
	public static int ProdOfElements(int [] arr)
	{
		int prod=1;
		for (int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
			prod=prod*ele;
		}
			return prod;
	}
	public static void main(String[] args) 
	{
		int [] arr={1,3,2,4,6};
		int prod = ProdOfElements(arr);
		System.out.println("Total prod = " + prod);
	}
}
