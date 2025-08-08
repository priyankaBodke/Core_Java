package colletion_rev;

import java.util.HashMap;
import java.util.Map;

public class MapFrequency {

	public static void main(String[] args) {
	Map<Character,Integer> map=new HashMap<Character,Integer>();
	String str="sid*#dh@i";
	for(char c:str.toCharArray()) {
		if(map.containsKey(c)) {
			map.put(c,map.get(c)+1);
		}
		else {
			map.put(c, 1);
		}
	}
	//System.out.print(map);
	for(Map.Entry<Character, Integer> e:map.entrySet()) {
		System.out.println(e.getKey()+" = "+e.getValue());
	}
	}
}
		
