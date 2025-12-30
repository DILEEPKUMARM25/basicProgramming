package Map1;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MapHash {
	//package MapSolution;
	    public static void main(String[] args) {
	        HashMap<Integer, String> a = new HashMap<>();
	        a.put(25, "hii");
	        a.put(30, "aa");
	        a.put(28, "bb");

	        HashMap<Integer, String> b = new HashMap<>();
	        b.put(26, "caf");
	        b.put(31, "vsf");
	        b.put(29, "vxg");

	        a.putAll(b);

	        for (Entry<Integer, String> m : a.entrySet()) {
	            System.out.println(m.getKey());
	        }
	    }
	}


