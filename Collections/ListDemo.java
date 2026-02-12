package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> listArray = new ArrayList<>();
		listArray.add("Hello");
		listArray.add("World");
		listArray.add("Java");
		
		Iterator iterator = listArray.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		//forEach
		listArray.forEach((String a)-> System.out.println(a));
	
		
		
		
		

	}

}
