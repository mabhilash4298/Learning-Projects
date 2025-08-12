package com.Learning.classes;

public class OuterClass {
    private String name="Hello";
abstract class abstractClass{
    abstract void classabscratc() ;


}

    class InnerClass{
        public void innerClassMethod(){
            System.out.println(name);
        }

        abstractClass ac=new abstractClass() {
            @Override
            void classabscratc() {
                System.out.println("abscract");
            }
        };

    }

    public void innerclassCreation(){
        class innerMethodClass{

            public void there(){
                System.out.println("Inner Method");

            }

        }
        innerMethodClass imc=new innerMethodClass();
        imc.there();


    }

}
