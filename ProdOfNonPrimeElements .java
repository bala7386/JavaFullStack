class ProdOfNonPrimeElements 
{
	public static boolean checkNonprimeElements(int num)
	{
		int count=0;
		for (int i=1;i<=num;i++ )
		{
			if(num%i!=0)
				count++;
		}
		return count!=2;
	}
	public static int ProdOfNonPrimeElements(int [] arr)
	{
		int prod=1;
			for(int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
				if(checkNonprimeElements(ele))
					prod=prod*ele;
		}
		return prod;
	}
	public static void main(String[] args) 
	{
		int [] arr={2,5,7,9,11};

			int prod=ProdOfNonPrimeElements(arr);
			if(prod!=1)
		System.out.println("prod of non prime elemengts = " + prod);
			else
				System.out.println("no non prime elements");
	}
}


