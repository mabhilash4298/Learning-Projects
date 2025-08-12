package com.Learning.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ListClassMethods {

    public static void main(String[] args) {
        List<String> l= Arrays.asList("Arun","Raju","Ravi","Abhi");
        ArrayList<String> l2=new ArrayList<>();
        l2.addAll(l);
        listArrayListAdd(l2,"Kiran","Arun");
        System.out.println("++++++++++++++++++");
        l2.addAll(l);
        listArrayListAdd(l2,"Kiran","Abhiq");
        System.out.println("LinkedList ++++++++++++++++++");
        LinkedList<String> linkL=new LinkedList<>();
        linkL.addAll(l);
        listLinkedListAdd(linkL,"Kiran","Arun");
        System.out.println("LinkedList ++++++++++++++++++");
        linkL.addAll(l);
        listLinkedListAdd(linkL,"Kiran","Abhiq");

        List<?> listb=new ArrayList<>();

    }
/*
List Methods
1. add(object);
2. remove(object) or remove(index);
3. contains(object);
4. indexof(object);
5. isempty();
6. size();
7.addAll(collection);
8. set(index object);
9. clear();
10. iterator();
11. removeALL();
12. retainALL();



 */
    public static void listArrayListAdd(ArrayList l,Object value,Object value2){

        l.add(value);
        System.out.println("Adding Elements "+l);

        l.remove(l.get(2));
        System.out.println("After Removing 2nd Index "+l);

        System.out.println("Getting 2nd Index Element "+l.get(2));

        System.out.println("Checking wether element is present or not "+l.contains(value2));

        for(Object b: l){
            System.out.println(b);
        }

        l.clear();

        System.out.println("After clearing "+l);


    }

    public static void listLinkedListAdd(LinkedList l, Object value, Object value2){

        l.add(value);
        System.out.println("Adding Elements "+l);

        l.remove(l.get(2));
        System.out.println("After Removing 2nd Index "+l);

        System.out.println("Getting 2nd Index Element "+l.get(2));

        System.out.println("Checking wether element is present or not "+l.contains(value2));

        for(Object b: l){
            System.out.println(b);
        }

        l.clear();

        System.out.println("After clearing "+l);


    }


}
