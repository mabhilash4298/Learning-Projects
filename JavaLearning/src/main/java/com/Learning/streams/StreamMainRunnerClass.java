package com.Learning.streams;

import java.time.*;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamMainRunnerClass {

	public static void main(String[] values1) {
		//filterStream();
		//mapStreamList();
		//sortedStream();





		for(String value : values1) {
		             System.out.print(value);
			         }
//		collectStream();
//
//		List<Integer> invoices = Arrays.asList(100, 200, 100, 300, 200, 400, 500, 100);
//
//		Set<Entry<Integer,Long>> enteryset=invoices.stream().collect(Collectors.groupingBy(n->n,
//				Collectors.counting())).entrySet();
//
//		enteryset.stream().filter(n->n.getValue()>1).forEach(n-> System.out.println(n.getKey() +"" +n.getKey()));
//
//
//		Map<Integer,Integer> values=new HashMap<>();
//
//		for(Integer i: invoices){
//			values.put(i,values.getOrDefault(i,0)+1);
//		}
//
//		Set<Entry<Integer,Integer>> en=values.entrySet();
//
//		for(Entry<Integer,Integer> f: en){
//			if(f.getValue()>1){
//				System.out.println(f.getKey() +"  "+f.getKey());
//			}
//		}
//		System.out.println(LocalDate.now());
//		System.out.println(LocalTime.now());
//		System.out.println(LocalDateTime.now());
//		System.out.println(ZonedDateTime.now().minusDays(2));
//		System.out.println(ZonedDateTime.now(ZoneId.of("Europe/Paris")).minusDays(2));
//
//Long tes=	ZoneId.getAvailableZoneIds().stream().count();
//		System.out.println(tes);
//		System.out.println(Period.ofWeeks(3));
//
//		String name="ABHILASH";
//		String finalname = "";
//
//		String lam="Hello World";
//	char[]	namea=name.toLowerCase().toCharArray();
//	List<Character> vowel=Arrays.asList('a','e','i','o','u');
//	for(char x:namea){
//		if(!vowel.contains(x)){
//			finalname+=x;
//		}
//
//
//		Set s = new TreeSet();
//		s.add("7");
//		s.add(9);
//		Iterator itr = s.iterator();
//		while (itr.hasNext())
//			System.out.print(itr.next() + " ");
//	}
//
//		System.out.println(finalname.toString());
//	StringBuffer str=new StringBuffer();
//	for(String test:lam.split(" ")) {
//		char[] val=test.toLowerCase().toCharArray();
//		for (int i = (val.length) - 1; i >= 0; i--) {
//		String reverseString="";
//			if (i == (val.length) - 1) {
//				reverseString+=val[i];
//				str.append(reverseString.toUpperCase());
//
//			} else {
//				str.append(val[i]);
//			}
//
//		}
//str.append(" ");
//
//	}
//		System.out.println(str);
//
//	Locale locale=Locale.getDefault();
//		System.out.println(locale);
	}


	
	public static void filterStream() {
		
		List<Integer> list=Arrays.asList(1,3,5,6,8,1,9,0,1,6,10);
		/*
		 * print the List by filtering the data
		 */
		
		list.stream().filter(n->n<5).forEach(n->System.out.println(n));
		/*
		 * after filter collecting the Data in the Collection
		 */
		List<Integer> collectorList= list.stream().filter(n->n<5).collect(Collectors.toList());
		System.out.println(collectorList);
		
		Set<Integer> collectorSet= list.stream().filter(n->n<5).collect(Collectors.toSet());
		System.out.println(collectorSet);
		
		LinkedList<Integer> collectorLinkedList= list.stream().filter(n->n<5).collect(Collectors.toCollection(LinkedList::new));
		System.out.println(collectorLinkedList);
		
		/*
		 * Chain Filter
		 */
		List<Integer> collectorchainList= list.stream().filter(n->n>3).filter(n->n<8).collect(Collectors.toList());
		System.out.println(collectorchainList);	
		
		
		
	}
	
	public static void mapStreamList() {
		List<String> names=Arrays.asList("Arun","Raju","Kiran","Bheema");
		
		List<Integer> intValues=Arrays.asList(1,5,2,6,7,8,10);
		/*
		 * maping the each value and Performing  the function
		 */
		
		names.stream().map(n->n.toUpperCase()).forEach(n->System.out.println(n));
		
		/*
		 * Performing Summation actions
		 */
		int sumInt=intValues.stream().filter(n->n>7).mapToInt(n->n).sum();
		System.out.println(sumInt);
		
		OptionalDouble avgInt=intValues.stream().filter(n->n>7).mapToInt(n->n).average();
		
		System.out.println(avgInt.orElse(0.0));
		
		OptionalInt maxInt=intValues.stream().filter(n->n>7).mapToInt(n->n).max();
		
		System.out.println(maxInt.orElse(0));
        OptionalInt minInt=intValues.stream().filter(n->n>7).mapToInt(n->n).min();
		
		System.out.println(minInt.orElse(0));
		
		/*
		 * Summary
		 */
		
		IntSummaryStatistics a= intValues.stream().filter(n->n>7).mapToInt(n->n).summaryStatistics();
		System.out.println("Average "+a.getAverage()+" Count  "+a.getCount()+" Max  "+a.getMax()+" Min  "+a.getMin()+" Sum "+a.getSum()+"  "+a.getClass());
		
		
		
}
	
	
	public static void sortedStream() {
		List<Integer> sc=Arrays.asList(3,4,1,6,8,3,9,10,4,11);
		/*
		 * sorted method is used to sort the data in ascending order
		 */
		sc.stream().sorted().forEach(n->System.out.println(n));
		
		/*
		 * We we can also the Compartor in the sorted method to make the sort in Descending order
		 */
		
		sc.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()).forEach(System.out::println);
		
		/*
		 * 
		 */
			
		
	}
	
	
	public static void collectStream() {
		List<Integer> asList=Arrays.asList(3,5,1,6,1,10,7);
		LinkedList list= asList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toCollection(LinkedList::new));;
		System.out.println(list);
	}

	
//    List<String> items = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
//    
//	items.stream()
//            .collect(Collectors.groupingBy(
//                item -> item,
//                Collectors.counting()
//            )).entrySet().stream().filter(n->n.getValue()>1).forEach(n->System.out.println(n.getKey()+"   "+n.getValue()));
//	
////	System.out.println(countMap);
////	
////	Set<Entry<String, Long>> entry=countMap.entrySet();
////	
////	for(Entry<String, Long> e:entry) {
////		if(e.getValue()>1) {
////			System.out.println(e.getKey()+"   "+e.getValue());
////		}
////		
////	}
}
