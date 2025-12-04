package in.sajid.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SynchronizedArrayList {

	public static void main(String[] args) {
		
		//1. Collections.synchronizedList
		List<String> nameList = Collections.synchronizedList(new ArrayList<String>());
		nameList.add("Java");
		nameList.add("Python");
		nameList.add("Ruby");
		
		// add,remove -- we don't need explicit synchronization
		//to fetch, traverse the values from this list so we have to use explicit synchronization
		synchronized (nameList) {
			
			Iterator<String> it = nameList.iterator();
			
			while(it.hasNext()) {
				System.out.println(it.next());
			}
			
		}
		
		//2. copyOnWriteArrayList -- its a class: ThreadSafe or Synchronized already
		CopyOnWriteArrayList<String> elist = new CopyOnWriteArrayList<String>();
		elist.add("Tom");
		elist.add("Hank");
		elist.add("Steve");
		
		//we don't need explicit synchronization for any operation: add/remove/traverse
		Iterator<String> iter = elist.iterator();
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}

	}

}
