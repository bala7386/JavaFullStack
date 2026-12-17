class SumOfNonPrimeElements 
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
	public static int SumOfNonPrimeElements(int [] arr)
	{
		int sum=0;
			for(int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
				if(checkNonprimeElements(ele))
					sum=sum+ele;
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		int [] arr={11,9,5};

			int sum=SumOfNonPrimeElements(arr);
			if(sum!=0)
		System.out.println("sum of non prime elemengts = " + sum);
			else
				System.out.println("no prime elements");
	}
}


