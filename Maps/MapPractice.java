package Maps;

import java.util.*;

public class MapPractice {
    public static void main(String[] args){
        HashMap<String,String> stringHashMap = new HashMap<>();
        stringHashMap.put("color1","orange");
        stringHashMap.put("color2","white");
        stringHashMap.put("color3","green");
        stringHashMap.putIfAbsent("color3","orange");
        stringHashMap.putIfAbsent("color4","blue");

        System.out.println(stringHashMap.get("color2"));

        System.out.println("Iterating using keySet");
        Set<String> keySet = stringHashMap.keySet();
        for(String id:keySet){
            System.out.println("key: "+ id +" value: "+stringHashMap.get(id));
        }

        System.out.println("Iterating using Map.Entry(row)");
        Set<Map.Entry<String, String>> entries = stringHashMap.entrySet();
        for(Map.Entry row:entries){
            System.out.println("key: " + row.getKey() +" value "+row.getValue() );
        }

        Collection<String> values = stringHashMap.values();
        ArrayList<String> stringArrayList = new ArrayList<>(values);
        HashSet<String> stringHashSet = new HashSet<>(values);

        System.out.println(stringHashMap.get("test"));
        System.out.println(stringHashMap.getOrDefault("test","default"));

        LinkedHashMap<String,String> stringLinkedHashMap = new LinkedHashMap<>();

        TreeMap<String,String> stringTreeMap = new TreeMap<>();
        stringTreeMap.put("b","alphabet b");
        stringTreeMap.put("c","alphabet c");
        stringTreeMap.put("e","alphabet e");
        stringTreeMap.put("a","alphabet a");
        System.out.println("=============TreeSet=============");
        for(Map.Entry<String,String> rows: stringTreeMap.entrySet()){
            System.out.println(rows.getKey());
        }

        for(String key: stringTreeMap.keySet()){
            System.out.println(stringTreeMap.get(key));
        }

    }
}
 