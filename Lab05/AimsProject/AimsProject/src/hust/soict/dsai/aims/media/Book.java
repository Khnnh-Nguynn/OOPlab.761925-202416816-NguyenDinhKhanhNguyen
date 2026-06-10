package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class Book extends Media {
	private ArrayList<String> authors = new ArrayList<String>();
	
	public Book() {
		super();
	}
	
	public Book(String title) {
		super(title);
	}
	
	public Book(String title, String category, float cost) {
		super(title, category, cost);
	}
	
	public ArrayList<String> getAuthors() {
		return authors;
	}
	
	public void addAuthor(String author) {
		if(!authors.contains(author)) {
			authors.add(author);
		}
	}
	
	public void removeAuthor(String author) throws Exception {
		if(!authors.contains(author)) {
			throw new Exception("ERROR: " + author + " is not in the author list!");
		}
		authors.remove(author);
	}
	
	@Override
	public String toString() {
		return "Book [id=" + getId() + ", title=" + getTitle() + ", category=" + getCategory()
				+ ", cost=" + getCost() + ", authors=" + authors + "]";
	}
}
