package com.Learning.Learning;

public class GenericClass<T>{

    private T contents;

    public T emptyData(){
        return contents;
    }

    public void setData(T t){
        this.contents=contents;
    }
}
