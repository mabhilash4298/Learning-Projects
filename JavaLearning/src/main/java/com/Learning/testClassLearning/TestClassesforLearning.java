package com.Learning.testClassLearning;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class TestClassesforLearning {


    public static void main(String[] args) {

//        Date d=new Date();
//        Date d2=new Date();
//        d2.setDate(3);
//
//        d.before(d2);
//        System.out.println(new Date(d.getTime())+" "+d.getDate()+" "+d.getDay());
//
//        System.out.println(d2.toString());
//
//        String input = "abc123abc456abcxcetabc";
//        int occurrences = input.split("abc", -1).length - 1;
//
//        String[] arr=input.split("abc", -1);
//        System.out.println("arrayLength after split "+arr.length);
//
//        for(String a: arr){
//            System.out.println(a);
//        }
//
//        System.out.println(occurrences);
//
//        Set<String> cl=Calendar.getAvailableCalendarTypes();
//
//        Iterator it=cl.iterator();
//        while (it.hasNext()){
//
//            System.out.println(it.next());
//
//
//
//        }

        Pattern p = Pattern.compile(args[0]);
        Matcher m = p.matcher(args[1]);
        boolean b = false;
        while(b = m.find()) {
            System.out.print(m.start() + m.group());
//        System.out.println(cl.getTime());
//        System.out.println(cl.);
        }


    }
}
