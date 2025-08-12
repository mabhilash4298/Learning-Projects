package com.Learning.Learning;

public class Book {
	
	private String pageNumber;
	private class BookReader{
		public String getPage() {
			
		    return pageNumber;
		}
	}
	public static void main(String[] args) {
//        Book book = new Book();
//        BookReader reader = book.new BookReader();
//        System.out.println("Page number: " + reader.getPage());
		
		Book b=new Book();
System.out.println(b.pageNumber.length());
        
	}

}
