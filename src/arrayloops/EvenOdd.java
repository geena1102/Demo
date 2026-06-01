package arrayloops;

public class EvenOdd {

	public static void main(String[] args) {
		int[] numbers= {10,20,50,3,5,1,7};
		int ec=0,oc=0;
		for(int num :numbers)
		{
			if(num%2==0)
			{
				ec++;
			}
			else
			{
				oc++;
			}
		}
		System.out.println("No of even numbers are: "+ec);
		System.out.println("No of odd num are: "+oc);
	}

}
