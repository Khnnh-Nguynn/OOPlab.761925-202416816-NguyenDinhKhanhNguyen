module hust.soict.dsai.aims {
	requires javafx.controls;
	requires javafx.fxml;

	opens hust.soict.dsai.aims.screen.customer to javafx.fxml;
	opens hust.soict.dsai.aims.screen.customer.controller to javafx.fxml;
	opens hust.soict.dsai.aims.media to javafx.base;

	exports hust.soict.dsai.aims;
	exports hust.soict.dsai.aims.media;
	exports hust.soict.dsai.aims.cart;
	exports hust.soict.dsai.aims.store;
	exports hust.soict.dsai.aims.order;
	exports hust.soict.dsai.aims.exception;
	exports hust.soict.dsai.aims.screen.customer;
	exports hust.soict.dsai.aims.screen.customer.controller;
}
