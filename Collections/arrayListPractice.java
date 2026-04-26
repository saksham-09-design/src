package Collections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.Collections;

public class arrayListPractice {
    public static void main(String args[]){
        ArrayList<Integer> intArrayList = new ArrayList<>();
        intArrayList.add(15);
        intArrayList.add(16);
        intArrayList.add(11);
        intArrayList.add(10);
        intArrayList.add(14);
        intArrayList.add(18);
        intArrayList.add(19);
        intArrayList.add(12);
        intArrayList.add(13);
        intArrayList.add(17);
        intArrayList.add(19);
        intArrayList.add(12);
        intArrayList.add(13);
        intArrayList.add(17);

        System.out.println(intArrayList.getFirst());
        System.out.println(intArrayList.getLast());
        System.out.println(intArrayList.get(intArrayList.size()/2));

        intArrayList.remove(Integer.valueOf(15));
        intArrayList.remove(Integer.valueOf(10));

        if(intArrayList.contains(14))
            System.out.println("Number Found!");

        if(intArrayList.contains(14)){
            intArrayList.set(intArrayList.indexOf(14),23);
            System.out.println("14 changed to 23");
        }


        for(Integer n : intArrayList){
            System.out.print(n+" ");
        }

        //Remove Duplicates
        ArrayList<Integer> dupArrayList = new ArrayList<>(new HashSet<>(intArrayList));
        System.out.println("\nWithout Duplicate List: ");
        for(Integer n : dupArrayList){
            System.out.print(n+" ");
        }

        //Remove Duplicates + Sorting
        ArrayList<Integer> sortedArrayList = new ArrayList<>(new TreeSet<>(intArrayList));
        
        System.out.println("\nSorted List: ");
        for(Integer n : sortedArrayList){
            System.out.print(n+" ");
        }

        System.out.println("\n"+Collections.frequency(intArrayList, Integer.valueOf(12)));
    }
}
