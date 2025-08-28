package graphs;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap<Integer,Integer> map=new TreeMap<>(Collections.reverseOrder());
		map.put(5, 11);
		map.put(6, 110);
		map.put(51, 1);
		map.put(15, 101);
		map.put(50, 191);
		System.out.println(map);
		Set s1=map.entrySet();
		Iterator i1=s1.iterator();
		while(i1.hasNext()){
			Map.Entry m=(Map.Entry)i1.next();
			System.out.println(m.getValue());
			System.out.println(m.getKey());
			
		}
		for(Integer j : map.keySet()) {
			System.out.println(map.get(j));
			
		}
		for(Map.Entry m1:map.entrySet()) {
			System.out.println(m1.getValue());
			
		}

	}

}
