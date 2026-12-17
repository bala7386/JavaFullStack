class SumOfPrimeElements 
{
	public static boolean checkprimeElements(int num)
	{
		int count=0;
		for (int i=1;i<=num;i++ )
		{
			if(num%i==0)
				count++;
		}
		return count==2;
	}
	public static int SumOfPrimeElements(int [] arr)
	{
		int sum=0;
			for(int i=0;i<=arr.length-1;i++)
		{
			int ele=arr[i];
				if(checkprimeElements(ele))
					sum=sum+ele;
		}
		return sum;
	}
	public static void main(String [] args) 
	{
		int [] arr={2,5,7,9,11};

			int sum=SumOfPrimeElements(arr);
			if(sum!=0)
		System.out.println("sum of prime elemengts = " + sum);
			else
				System.out.println("no prime elements");
	}
}


