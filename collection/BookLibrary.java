package collection;

public class BookLibrary {

	public static void main(String[] args) {
		
		Library book=new Library();
	while(true)
	{
		IO.println("1. Add Book");
		IO.println("2. Display Books");
		IO.println("3. Update Quantity");
		IO.println("4. Delete Book");
		IO.println("5. Exit");
		
		int choice=Integer.parseInt(IO.readln("Choose an option: "));
		switch(choice)
		{
		
		case 1->
		{
			String title=IO.readln("Enter Title: ");
			String author=IO.readln("Enter Author: ");
			long isbn=Long.parseLong(IO.readln("Enter ISBN: "));
			double price=Double.parseDouble(IO.readln("Enter Price: "));
			int quantity=Integer.parseInt(IO.readln("Enter Quantity: "));
			Book b=new Book(title, author, isbn, price, quantity);
			book.addBook(b);			
		}
		case 2->
		{
			book.displayAllBooks();
		}
		case 3->
		{
			long isbn=Long.parseLong(IO.readln("Enter ISBN: "));
			IO.println("Updating quantity of book : ");
			int newQuantity=Integer.parseInt(IO.readln("Enter new Quantity:- "));
			book.updateBookQuantityByISBN(isbn,newQuantity);
		}
		case 4->
		{
			String title=IO.readln("Enter Book Title: ");
			book.deleteBookByTitle(title);
			
		}
		case 5->
		{
			IO.println("Exiting from the Application. Thank you!!!");
			System.exit(0);
		}
		
		}
	}

	}

}
