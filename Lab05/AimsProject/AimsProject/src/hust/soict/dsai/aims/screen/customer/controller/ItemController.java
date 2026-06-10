package hust.soict.dsai.aims.screen.customer.controller;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.LimitExceededException;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class ItemController {

	@FXML
	private Label lblTitle;

	@FXML
	private Label lblCost;

	@FXML
	private Button btnAddToCart;

	@FXML
	private Button btnPlay;

	private Media media;
	private Cart cart;

	public void setData(Media media, Cart cart) {
		this.media = media;
		this.cart = cart;
		lblTitle.setText(media.getTitle());
		lblCost.setText(media.getCost() + " $");
		if (media instanceof Playable) {
			btnPlay.setVisible(true);
		} else {
			btnPlay.setVisible(false);
			HBox.setMargin(btnAddToCart, new Insets(0, 0, 0, 60));
		}
	}

	@FXML
	void btnAddToCartClicked(ActionEvent event) {
		try {
			cart.addMedia(media);
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("Added to Cart");
			alert.setHeaderText(null);
			alert.setContentText("\"" + media.getTitle() + "\" added to cart!");
			alert.showAndWait();
		} catch (LimitExceededException e) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setTitle("Error");
			alert.setHeaderText(null);
			alert.setContentText(e.getMessage());
			alert.showAndWait();
		}
	}

	@FXML
	void btnPlayClicked(ActionEvent event) {
		try {
			((Playable) media).play();
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("Playing");
			alert.setHeaderText(null);
			alert.setContentText("Now playing: " + media.getTitle());
			alert.showAndWait();
		} catch (PlayerException e) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setTitle("Illegal DVD Length");
			alert.setHeaderText(null);
			alert.setContentText(e.getMessage());
			alert.showAndWait();
		}
	}
}
