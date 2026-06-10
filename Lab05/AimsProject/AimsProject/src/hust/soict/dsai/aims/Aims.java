package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

public class Aims {
	public static void main(String[] args) {
		Store store = new Store();
		
		DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 18.99f);
		DigitalVideoDisc dvd2 = new DigitalVideoDisc("Harry Potter", "Fantasy", "Chris Columbus", 152, 24.99f);
		DigitalVideoDisc dvd3 = new DigitalVideoDisc("Interstellar", "Sci-fi", "Christopher Nolan", 0, 20.0f);
		
		CompactDisc cd1 = new CompactDisc("Abbey Road", "Rock", "The Beatles", 15.99f);
		cd1.addTrack(new Track("Come Together", 259));
		cd1.addTrack(new Track("Something", 183));
		cd1.addTrack(new Track("Here Comes the Sun", 185));
		
		Book book1 = new Book("Clean Code", "Technology", 45.0f);
		book1.addAuthor("Robert C. Martin");
		
		store.addMedia(dvd1);
		store.addMedia(dvd2);
		store.addMedia(dvd3);
		store.addMedia(cd1);
		store.addMedia(book1);
		store.print();
		
		Cart cart = new Cart();
		try {
			cart.addMedia(dvd1);
			cart.addMedia(dvd2);
			cart.addMedia(cd1);
			cart.addMedia(book1);
		} catch (LimitExceededException e) {
			System.err.println(e.getMessage());
		}
		cart.print();
		
		// test play
		try {
			dvd1.play();
		} catch (PlayerException e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		
		// test play with bad length -> should throw exception
		try {
			dvd3.play();
		} catch (PlayerException e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		
		try {
			cd1.play();
		} catch (PlayerException e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
		}
		
		// test remove
		cart.removeMedia(dvd2);
		cart.print();
		
		// test removeAuthor
		try {
			book1.removeAuthor("Someone Else");
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
