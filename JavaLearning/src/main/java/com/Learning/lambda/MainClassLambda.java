package com.Learning.lambda;

import jdk.jfr.Frequency;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.*;
import java.util.stream.Collectors;

public class MainClassLambda {
    public static void main(String[] args) {
//duplicateRemove();

//duplicateRemoveFlag();
//
//        CopyOnWriteArrayList<Integer> a = new CopyOnWriteArrayList<>();
//        a.add(1);
//        a.add(4);
//        a.add(10);
//        System.out.println(a);

//duplicateStream();


        String name="Hello World";
        String[] nameArray=name.split(" ");
        StringBuffer sb1=new StringBuffer();

        for(String b:nameArray){
            StringBuffer sb=new StringBuffer();
            sb.append(b).reverse();
            sb1.append(sb);
            sb1.append(" ");

        }
        System.out.println(sb1.toString().trim());

        String reverse="";
        for(int i=0; i<nameArray.length;i++){
            char[] charArray=nameArray[i].toCharArray();
            int right=charArray.length-1;
            int left=0;
            while(left<right){
                char temp=charArray[left];
                charArray[left]=charArray[right];
                charArray[right]=temp;
                left++;
                right--;

            }
            reverse+=(new String(charArray));
            reverse+=" ";

        }
        System.out.println(reverse.trim());

        String x = "big surprise";
        System.out.println( x.toString() );

    }

    public static  void duplicateStream(){
        String name="ABHILASH KUMAR";
//        Map<Character,Long> duplicateCheckcount=name.chars().mapToObj(ch->(char)ch ).filter(cha->cha!=' ').
//        collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//
//        duplicateCheckcount.entrySet().stream().filter(e->e.getValue()>1).
//        forEach(e-> System.out.println(e.getKey()+"     "+e.getValue()));

            char[] charArray=name.replace(" ","").toCharArray();
//            Map<Character,Integer> map=new TreeMap<>();
//
//            for(char c:charArray){
//                if(c!=' ')
//                map.put(c, map.getOrDefault(c, 0)+1);
//            }
//
//        Set<Map.Entry<Character, Integer>> entryValues= map.entrySet();
//            for(Map.Entry<Character,Integer> e: entryValues){
//                if(e.getValue()>1) System.out.println(e.getKey()+"     "+e.getValue());
//
//            }
//
//        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
//        for(Map.Entry<Character,Integer> e: entryValues){
//            System.out.println(e.getKey()+"     "+e.getValue());


        char[] unique =new char[charArray.length];
        int[] fre=new int[charArray.length];
        int uniqueIndex=0;

        for(int i=0;i<charArray.length;i++){
            char current=charArray[i];
            boolean found=false;
            for(int j=0;j<uniqueIndex;j++){
                if(current==unique[j]){
                    fre[j]++;
                    found=true;
                    break;

                }

            }
            if(!found) {
                unique[uniqueIndex] = current;
                fre[uniqueIndex] =1;
                uniqueIndex++;
            }
        }

        for (int i = 0; i < uniqueIndex - 1; i++) {
            for (int j = 0; j < uniqueIndex - i - 1; j++) {
                if (unique[j] > unique[j + 1]) {
                    // Swap characters
                    char tempChar = unique[j];
                    unique[j] = unique[j + 1];
                    unique[j + 1] = tempChar;

                    // Swap frequencies
                    int tempFreq = fre[j];
                    fre[j] = fre[j + 1];
                    fre[j + 1] = tempFreq;
                }
            }
        }

        for(int i=0;i<unique.length;i++){
            System.out.println(unique[i]+" "+fre[i]);
        }

            }





    public static void duplicateRemoveFlag(){
        int[] values = {2, 1, 5, 2, 6, 7, 6, 8, 1};
        int n = values.length;
        int[] flag=new int[n];

        for(int i=0;i<n;i++){
            if(flag[i]==1)
                    continue;

            for(int j=i+1;j<n;j++){
                if(values[i]==values[j]){
                    flag[j]+=1;
                }
            }
        }

        for(int i=0;i<n;i++){
            if(flag[i]==1){
                System.out.println(values[i]);;
            }
        }



    }



    public static void  duplicateRemove() {
        int[] values = {2, 1, 5, 2, 6, 7, 6, 8, 1};
        int n = values.length;

        Arrays.sort(values);
        System.out.println(Arrays.toString(values));
        if (n == 0 || n == 1) {
            return;
        }
        int j = 0;
        for(int i=1;i<n;i++){
            if(values[i]!=values[j]){
                j++;
                values[j]=values[i];

            }
        }

        for(int i=0;i<=j;i++){
            System.out.println(values[i]);
        }
    }
    public static void question(){
        SupplierClass<LocalDate> s2=LocalDate::now;
        LocalDate d=s2.getObject();
        System.out.println(d);

        Function<Integer ,Integer> s3=s -> {
            return s*2;
        };
        System.out.println(s3.apply(3));

        Predicate<Integer> p=integer -> {return integer>10;};

        System.out.println(p.test(3));

        List<Integer> nums = Arrays.asList(-4, -2, 0, 1, 2, 3, 4, 6);

        Predicate<Integer> evenNumber=n->{return n%2==0;};
        Predicate<Integer> postiveNumber=n->{return n>0;};
        List<String> names = Arrays.asList("Alice", "amazingZ", "BOBZ", "Zebra", "Ant", "Jazz");

        System.out.println("+++++++++++++++++++++++++++++++++++++");
        Predicate<String> startA=n->{return n.startsWith("A");};
        Predicate<String> endsWithZ=n->{return n.endsWith("Z");};
        names.stream().filter(startA.or(endsWithZ)).forEach(System.out::println);

        System.out.println("+++++++++++++++++++++++++++++++++++++");
        List<String> usernames = Arrays.asList("Sam", "John123", "Anna Smith", "Mark", "No_Space");

        Predicate<String> userNameCheck=name->{
            return !name.trim().contains(" ") && name.length()>5;
        };


        usernames.stream().filter(userNameCheck).forEach(System.out::println);

        BiFunction<Integer,Integer,Integer> bi=(integer, integer2) -> {return integer+integer2;
        };

        Integer c=bi.apply(3,5);
        System.out.println(c);

        List<Integer> prices = Arrays.asList(200, 499, 500,500, 750, 1000, 1200);

        Predicate<Integer> pricesCheck=n->{return n>=500 && n<=1000;};
        prices.stream().filter(pricesCheck).forEach(System.out::println);

        List<Employee> employees = List.of(
                new Employee("Alice", 30),
                new Employee("Bob", 22),
                new Employee("Arjun", 38),
                new Employee("Alex", 45),
                new Employee("Anita", 26)
        );

        Predicate<Employee> pName=employee -> {return employee.getName().startsWith("A");};
        Predicate<Employee> pAge=employee -> {return employee.getAge()<40&&employee.getAge()>25;};

        Predicate<Boolean> booleanPredicate=booleantest->{return booleantest.booleanValue();};
        System.out.println(prices.stream().count());
        Map<Integer,Long> duplicateCheckcount=prices.stream().collect(Collectors.groupingBy(co->co,Collectors.counting()));

        System.out.println(duplicateCheckcount);


        duplicateCheckcount.entrySet().stream().filter(ci->ci.getValue()>1).forEach(System.out::println);


        List<Integer> uniqueValues=new ArrayList<>();

        for(Integer in:prices){
            if(!uniqueValues.contains(in)){
                uniqueValues.add(in);
            }else{
                System.out.println("element is duplicate "+in);


            }
        }
        System.out.println(uniqueValues);

    }



   static class Employee {
        String name;
        int age;

        public Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age){
            this.age=age;
        }
    }
}
