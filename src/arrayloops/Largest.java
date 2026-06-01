package arrayloops;

public class Largest {

	public static void main(String[] args) {
		int num[]= {1,8,7,12,10};
		int large = 0;
		int temp=0;
		for(int nums:num)
		{
			if(nums>temp)
			{
				large=nums;
				temp=nums;
			}
		}
		System.out.println("Largest num is"+large);
		

	}

}
