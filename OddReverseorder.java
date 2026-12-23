import java.util.*;
class OddReverseorder
{
    public static int countodd(int[] arr)
    {
        int count = 0;
        for (int i=0; i<=arr.length-1;i++)
        {
            if (arr[i] % 2 != 0)
                count++;
        }
        return count;
    }

    public static int[] checkodd(int[] arr)
    {
        int[] brr = new int[countodd(arr)];
        int index = brr.length-1;
        for (int i=0; i<=arr.length-1; i++)
        {
            if (arr[i] % 2 != 0)
                brr[index--] = arr[i];
        }
        return brr;
    }

    public static void main(String[] args)
    {
        int[] arr = {2, 5, 7, 6, 8};
        System.out.println(Arrays.toString(arr));
        int[] brr = checkodd(arr);
        System.out.println(Arrays.toString(brr));
    }
	
}
