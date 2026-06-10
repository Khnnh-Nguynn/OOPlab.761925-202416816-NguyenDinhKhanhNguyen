package hust.soict.dsai.aims.screen.customer;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.screen.customer.controller.ViewStoreController;
import hust.soict.dsai.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AimsCustomerApp extends Application {

	private static Store store;
	private static Cart cart;

	@Override
	public void start(Stage primaryStage) throws Exception {
		final String STORE_FXML_FILE_PATH = "/hust/soict/dsai/aims/screen/customer/view/Store.fxml";

		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
		ViewStoreController viewStoreController = new ViewStoreController(store, cart);
		fxmlLoader.setController(viewStoreController);
		Parent root = fxmlLoader.load();

		primaryStage.setTitle("Store");
		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}

	public static void main(String[] args) {
		store = new Store();
		cart = new Cart();

		DigitalVideoDisc dvd1 = new DigitalVideoDisc(
				"Harry Potter and the Philosopher's Stone (2001)", "Fantasy", "Chris Columbus", 120, 3.0f);
		DigitalVideoDisc dvd2 = new DigitalVideoDisc(
				"Harry Potter and the Chamber of Secrets (2002)", "Fantasy", "Chris Columbus", 161, 3.5f);
		DigitalVideoDisc dvd3 = new DigitalVideoDisc(
				"Harry Potter and the Prisoner of Azkaban (2004)", "Fantasy", "Alfonso Cuaron", 142, 5.0f);
		DigitalVideoDisc dvd4 = new DigitalVideoDisc(
				"Harry Potter and the Goblet of Fire (2005)", "Fantasy", "Mike Newell", 157, 4.5f);
		DigitalVideoDisc dvd5 = new DigitalVideoDisc(
				"Harry Potter and the Order of the Phoenix (2007)", "Fantasy", "David Yates", 138, 6.5f);
		DigitalVideoDisc dvd6 = new DigitalVideoDisc(
				"Harry Potter and the Half-Blood Prince (2009)", "Fantasy", "David Yates", 153, 5.8f);
		DigitalVideoDisc dvd7 = new DigitalVideoDisc(
				"Harry Potter and the Deathly Hallows - Part 1 (2010)", "Fantasy", "David Yates", 146, 6.3f);
		DigitalVideoDisc dvd8 = new DigitalVideoDisc(
				"Harry Potter and the Deathly Hallows - Part 2 (2011)", "Fantasy", "David Yates", 130, 7.0f);

		CompactDisc cd1 = new CompactDisc("Abbey Road", "Rock", "The Beatles", 8.0f);
		cd1.addTrack(new Track("Come Together", 259));
		cd1.addTrack(new Track("Something", 183));
		cd1.addTrack(new Track("Here Comes the Sun", 185));

		Book book1 = new Book("Green Eggs and Ham", "Children", 3.3f);
		book1.addAuthor("Dr. Seuss");

		store.addMedia(dvd1);
		store.addMedia(dvd2);
		store.addMedia(dvd3);
		store.addMedia(dvd4);
		store.addMedia(dvd5);
		store.addMedia(dvd6);
		store.addMedia(dvd7);
		store.addMedia(dvd8);
		store.addMedia(cd1);
		store.addMedia(book1);

		launch(args);
	}
}
