package ArrayListEG;

import java.util.ArrayList;

public class CollectionsPractice {
    public static void main(String[] args){

        ArrayList<String> stringArrayList = new ArrayList<>();
        stringArrayList.add("orange");
        stringArrayList.add("white");
        stringArrayList.add("green");
        stringArrayList.add("blue");

        System.out.println("The size of arraylist is "+stringArrayList.size());
        checkIfColorExists("green",stringArrayList);
        stringArrayList.remove("blue");
        System.out.println("After removing blue: "+ stringArrayList);
        stringArrayList.remove(2);
        System.out.println("After removing 1st index: "+ stringArrayList);
        //Add an element-blue at index 0
        stringArrayList.add(0,"blue");
        System.out.println("After adding blue at 0th index: "+ stringArrayList);

        //Add an entire collection to existing collection
        // stringArrayList2
        ArrayList<String> stringArrayList2 = new ArrayList<>();
        stringArrayList2.add("orange");
        stringArrayList2.add("pink");
        stringArrayList2.add("purple");
        //merging two collections - appends after last element
        stringArrayList.addAll(stringArrayList2);
        System.out.println("Printing merged collection: "+stringArrayList);
        // stringArrayList3
        ArrayList<String> stringArrayList3 = new ArrayList<>();
        stringArrayList3.add("orange3");
        stringArrayList3.add("pink3");
        stringArrayList3.add("purple3");
        //merging two collections at specified index - appends after specified index
        stringArrayList.addAll(3,stringArrayList3);
        System.out.println("Printing merged collection at specific index - 3rd index: "+stringArrayList);
        stringArrayList.clear(); // clears all elements
        System.out.println("Size of current list : "+stringArrayList.size());
        if(stringArrayList.isEmpty()){
            System.out.println("List is empty");
        }
    }

    private static void checkIfColorExists(String color, ArrayList<String> stringArrayList) {
        int index = stringArrayList.indexOf(color);
        if(stringArrayList.contains(color)){
            System.out.println(color + " Color Exists at "+index);
        }else{
            System.out.println(color + " Color Not found. The index is "+index);
        }
    }

}
 
