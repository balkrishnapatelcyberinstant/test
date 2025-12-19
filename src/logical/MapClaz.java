package logical;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class MapClaz {
		public static void main(String[] args) {
			Map<Integer, String> map = new HashMap<>();
			map.put(101, "a");
			map.put(102, "b");
			map.put(103, "c");
			map.put(104, "d");
			System.out.println(map);
			Iterator<Map.Entry<Integer, String>> itr = map.entrySet().iterator();
			while(itr.hasNext()){
				Object obj = itr.next();
			System.out.println(obj);
			}
		}
		
	}