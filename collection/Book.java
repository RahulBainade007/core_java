package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class  Book
{
	private String title;
	private String author;
	private long isbn;
	private double price;
	private int quantity;
	
	public Book(String title, String author, long isbn, double price, int quantity) {
		super();
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.price = price;
		this.quantity = quantity;
	}

	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public long getIsbn() {
		return isbn;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String dispalyBook()
	{
		return "title="+title+", author="+author+", isbn="+isbn+", price="+price +", quantity="+quantity;
	}
	
}
class Library 
{
	
	List<Book> books;
	

	public Library() {
		super();
		books= new ArrayList<Book>();
	}
	
	
	public void addBook(Book book)
	{
	    if(searchBookByISBN(book.getIsbn()) == null)
	    {
	        books.add(book);
	        IO.println("Book added Successfully");
	    }
	    else
	    {
	        IO.println("Book with same ISBN already exists");
	    }
	}
	
	private Book searchBookByISBN(long isbn)
	{
		for (Book book : books) {
			if(book.getIsbn()==isbn)
			{
				return book;
			}
		}
		return null;
		
	}
	
	public void displayAllBooks()
	{
		
		for (Book book : books)
		{
		 IO.println(book.dispalyBook());
		}
	}
	
	public void updateBookQuantityByISBN(long isbn,int newQuantity)
	{
	   if(newQuantity<1)
	   {
		   IO.println("invalid new Quantity");
	   }
	   else
	   {
		   for(Book book:books)
		   {
			   if(searchBookByISBN(isbn)!=null)
			   {
				   book.setQuantity(newQuantity);
				   IO.println("Quantity updated successfully.new quantity = "+book.getQuantity());
			   }
			   else
			   {
				   IO.println("Book with this ISBN  Not found....");
			   }
		   }
	   }
	}
	
	public void deleteBookByTitle(String title)
	{
		if(title.isBlank())
		{
			IO.println("Book Title cannot be blank");
		}
		else
		{
			for(Book book:books)
			{
				if(book.getTitle()==title)
				{
					books.remove(book);
					IO.println(title+" book has removed successfully...");
				}
				else
				{
					IO.println("Book with "+title+"cannot be found");
				}
			}
		}
	}
}