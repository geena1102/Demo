package arrayloops;

public class MergeArray {

	public static void main(String[] args) {
		int[]arr1= {1,2,3,4,5};
		int[]arr2= {6,7,8,9,10};
		int[]merge=new int[10];
		for(int i=0;i<arr1.length;i++)
		{
			merge[i]=arr1[i];
		}
		for(int i=0;i<arr2.length;i++)
		{
			merge[arr1.length+i]=arr2[i];
		}
		
		System.out.println("Merged array is ");
		for(int i=0;i<merge.length;i++)
		{
			System.out.println(merge[i]);
		}
		

	}

}
