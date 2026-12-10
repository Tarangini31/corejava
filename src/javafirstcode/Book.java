package javafirstcode;

public class Book {
    String title;
	double price;

	Book(String title, double price) {
		this.title = title;
		this.price = price;
	}

	public static void main(String[] args) {

		Book s = new Book("Atomic habits", 200);
		s.display();
		
	}
	
	   void display() {
		  
          System.out.println("title of the book is:"+ title);
          System.out.println("price of the book is:"+ price);

}
}





