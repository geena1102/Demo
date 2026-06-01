package arrayloops;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet my=new HashSet();
		my.add("hai");
		my.add(null);
		my.add(50.3);
		System.out.println(my);
		Iterator i=my.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		

	}

}
