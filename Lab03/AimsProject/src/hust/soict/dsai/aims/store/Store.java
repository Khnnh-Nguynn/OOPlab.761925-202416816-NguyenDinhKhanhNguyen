package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Store {
    private DigitalVideoDisc[] itemsInStore = new DigitalVideoDisc[100];
    private int qtyInStore = 0;

    public void addDVD(DigitalVideoDisc disc) {
        if (qtyInStore >= itemsInStore.length) {
            System.out.println("The store is full.");
        } else {
            itemsInStore[qtyInStore] = disc;
            qtyInStore++;
        }
    }

    public void removeDVD(DigitalVideoDisc disc) {
        boolean found = false;
        for (int i = 0; i < qtyInStore; i++) {
            if (itemsInStore[i] == disc) {
                found = true;
                for (int j = i; j < qtyInStore - 1; j++) {
                    itemsInStore[j] = itemsInStore[j + 1];
                }
                itemsInStore[qtyInStore - 1] = null;
                qtyInStore--;
                break;
            }
        }
        if (!found) {
            System.out.println("DVD not found in the store.");
        }
    }
    
    public void showStore() {
		System.out.println("***********************STORE***********************");
		System.out.println("Ordered Items: ");
    	for (int i = 0; i < 100; i++) {
    		int dvdindex = i+1;
    		String dvdinfo = itemsInStore[i].toString();
    		System.out.println(dvdindex + "." + " - " + dvdinfo);
    	}
    }
}