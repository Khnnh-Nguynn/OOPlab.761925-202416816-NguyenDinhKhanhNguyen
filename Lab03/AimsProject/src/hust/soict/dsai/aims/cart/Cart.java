package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Cart {
	
	public static final int MAX = 20;
	private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX];
	public int qtyOrdered = 0;

    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (qtyOrdered >= MAX) {
            System.out.println("The cart is full.");
        } else {
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered++;
            System.out.println("The disc has been added.");
            
            if (qtyOrdered == MAX - 1) {
                System.out.println("The cart is almost full.");
            }
        }
    }


    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        boolean found = false;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i] == disc) {
                found = true;

                for (int j = i; j < qtyOrdered - 1; j++) {
                    itemsOrdered[j] = itemsOrdered[j + 1];
                }
                itemsOrdered[qtyOrdered - 1] = null;
                qtyOrdered--;
                System.out.println("The disc has been removed.");
                break;
            }
        }
        if (!found) {
            System.out.println("No such disc in the cart.");
        }
    }

    public float totalCost() {
        float total = 0f;
        for (int i = 0; i < qtyOrdered; i++) {
            total += itemsOrdered[i].getCost();
        }
        return total;
    }
    
    public void addDigitalVideoDisc(DigitalVideoDisc [] dvdList) {
	    for (DigitalVideoDisc disc : dvdList) {
    		if (qtyOrdered >= MAX) {
	            System.out.println("The cart is full.");
	        } else {
	        	itemsOrdered[qtyOrdered] = disc;
	            qtyOrdered++;
	            System.out.println("The disc has been added.");
	            
	            if (qtyOrdered == MAX - 1) {
	                System.out.println("The cart is almost full.");
	            }
	        }
	    }
    }
    
	/*
	 * public void addDigitalVideoDisc(DigitalVideoDisc... dvds) { for
	 * (DigitalVideoDisc disc : dvds) { addDigitalVideoDisc(disc); } }
	 */
    
    public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2) {
        addDigitalVideoDisc(dvd1);
        addDigitalVideoDisc(dvd2);
    }
    
    public void searchById(int id) {
        boolean found = false;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i].getId() == id) {
                System.out.println("Found DVD: " + itemsOrdered[i].toString());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No match");
        }
    }
    
    public void searchByTitle(String title) {
        boolean found = false;
        for (int i = 0; i < qtyOrdered; i++) {
        	String currentTitle = itemsOrdered[i].getTitle();
            if (currentTitle.equals(title)) {
                System.out.println("Found DVD: " + itemsOrdered[i].toString());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No match");
        }
    }

    
    public void printCart() {
    	float cost = totalCost();
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items: ");
    	for (int i = 0; i < qtyOrdered; i++) {
    		int dvdindex = i+1;
    		String dvdinfo = itemsOrdered[i].toString();
    		System.out.println(dvdindex + "." + " - " + dvdinfo);
    	}
    	System.out.println("Total cost: " + cost);
    }
    
}

