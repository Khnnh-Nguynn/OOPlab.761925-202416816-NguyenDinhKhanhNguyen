package hust.soict.dsai.aims.order;

import java.util.ArrayList;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;

public class Order {
	private ArrayList<Media> orderedItems = new ArrayList<Media>();
	
	public Order(Cart cart) {
		orderedItems.addAll(cart.getItemsOrdered());
	}
	
	public ArrayList<Media> getOrderedItems() {
		return orderedItems;
	}
	
	public float totalCost() {
		float total = 0;
		for(Media m : orderedItems) {
			total += m.getCost();
		}
		return total;
	}
	
	public void print() {
		System.out.println("***********************ORDER***********************");
		for(Media m : orderedItems) {
			System.out.println(m.toString());
		}
		System.out.println("Total: " + totalCost() + "$");
		System.out.println("**************************************************");
	}
}
