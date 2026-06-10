package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED = 20;
	
	private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
	
	public ObservableList<Media> getItemsOrdered() {
		return itemsOrdered;
	}
	
	public void addMedia(Media m) throws LimitExceededException {
		if(itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
			//TODO add media into cart
			itemsOrdered.add(m);
		} else {
			throw new LimitExceededException("ERROR: The number of media has reached its limit");
		}
	}
	
	public void removeMedia(Media m) {
		if(itemsOrdered.contains(m)) {
			itemsOrdered.remove(m);
		}
	}
	
	public float totalCost() {
		float total = 0;
		for(Media m : itemsOrdered) {
			total += m.getCost();
		}
		return total;
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered items:");
		for(Media m : itemsOrdered) {
			System.out.println(m.toString());
		}
		System.out.println("Total cost: " + totalCost() + "$");
		System.out.println("**************************************************");
	}
}
