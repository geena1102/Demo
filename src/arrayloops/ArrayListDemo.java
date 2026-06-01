package arrayloops;

import java.util.*;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList mylist=new ArrayList<>();
		ArrayList<Integer> mylist1=new ArrayList<>();
		List mylist2=new ArrayList();
	
		//List mylist2=new ArrayList();
		mylist.add(10);
		mylist.add("geena");
		mylist.add(10.4);
		mylist.add(null);
		System.out.println(mylist);
		System.out.println(mylist.size());
		mylist.remove(0);
		System.out.println(mylist);
		for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		for(Object a:mylist)
		{
			System.out.println(a);
		}
		Iterator it=mylist.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		

	}

}
