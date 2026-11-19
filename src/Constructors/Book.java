package Constructors;

public class Book {
	int bookid;
	String tittle;
	String author;
	double price;
	
	public Book() {
		bookid=101;
		tittle="Java programming";
		author="James Gosling";
		price=650;
	}
	public void display() {
		System.out.println("bookid:"+bookid);
		System.out.println("tittle:"+tittle);
		System.out.println("author:"+author);
		System.out.println("price:"+price);
		
	}
	public static void main(String[] args) {
    Book b1=new Book();
    Book b2=new Book();
    b2.display();

	}

}
