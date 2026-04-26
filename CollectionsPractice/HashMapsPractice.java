package CollectionsPractice;
import java.util.HashMap;

public class HashMapsPractice {
    public static void main(String args[]) {
        HashMap<Integer, String> rnoName = new HashMap<>();
        rnoName.put(1,"Saksham");
        rnoName.put(2,"Sneha");
        rnoName.put(3,"Piyush");
        rnoName.put(4,"Parth");
        rnoName.put(5,"Dolphy");
        System.out.println("===========KEYS===========");
        for(Integer key: rnoName.keySet()){
            System.out.print(key+" ");
        }
        System.out.println("\n===========VALUES===========");
        for(Integer key: rnoName.keySet()){
            System.out.print(rnoName.get(key)+" ");
        }
        System.out.println("\n===========KEY:VALUES===========");
        for(Integer key: rnoName.keySet()){
            System.out.print(key+":"+rnoName.get(key)+" ");
        }

        
    }
}
