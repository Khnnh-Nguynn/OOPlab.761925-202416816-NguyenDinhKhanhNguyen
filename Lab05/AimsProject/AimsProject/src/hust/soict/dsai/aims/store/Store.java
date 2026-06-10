package hust.soict.dsai.aims.store;

import java.util.ArrayList;

import hust.soict.dsai.aims.media.Media;

public class Store {
	public static final int MAX_NUMBER_ORDERABLE = 100;
	
	private ArrayList<Media> itemsInStore = new ArrayList<Media>();
	
	public ArrayList<Media> getItemsInStore() {
		return itemsInStore;
	}
	
	public void addMedia(Media m) {
		if(itemsInStore.size() < MAX_NUMBER_ORDERABLE) {
			itemsInStore.add(m);
			System.out.println("Added: " + m.getTitle());
		} else {
			System.out.println("Store is full!");
		}
	}
	
	public void removeMedia(Media m) {
		if(itemsInStore.contains(m)) {
			itemsInStore.remove(m);
		}
	}
	
	public void print() {
		System.out.println("***********************STORE***********************");
		for(Media m : itemsInStore) {
			System.out.println(m.toString());
		}
		System.out.println("***************************************************");
	}
}
