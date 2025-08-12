package com.Learning.designPatterns;

public class SingleTonClass {


    /**
     *     * private: restricts access to within the class only
     	   * static: ensures the variable is shared across all instances (class-level)
     */


    private static SingleTonClass instance;

    /**
Creating the Private Constructor which not possible to create Object outside the class with new

* */

    private SingleTonClass(){
        System.out.println("Object is Created");

    }


    /**
     public class we can create outside the class and without creating the Object\
     and Object will create only when there is no instance Object is created.
          * */
    public static   synchronized  SingleTonClass getInstance(){
        if(instance==null){
            instance=new SingleTonClass();

        }
    return instance;
    }

}
