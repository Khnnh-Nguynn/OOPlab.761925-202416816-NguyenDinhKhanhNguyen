package hust.soict.dsai.aims.screen.customer.controller;

import java.io.IOException;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.order.Order;
import hust.soict.dsai.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CartController {

	@FXML
	private TableView<Media> tblMedia;

	@FXML
	private TableColumn<Media, Integer> colMediaId;

	@FXML
	private TableColumn<Media, String> colMediaTitle;

	@FXML
	private TableColumn<Media, String> colMediaCategory;

	@FXML
	private TableColumn<Media, Float> colMediaCost;

	@FXML
	private Button btnPlay;

	@FXML
	private Button btnRemove;

	@FXML
	private Label costLabel;

	@FXML
	private TextField tfFilter;

	@FXML
	private RadioButton radioBtnFilterId;

	@FXML
	private RadioButton radioBtnFilterTitle;

	private Cart cart;
	private Store store;

	public CartController(Store store, Cart cart) {
		this.store = store;
		this.cart = cart;
	}

	@FXML
	public void initialize() {
		colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
		colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
		colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
		colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

		if (cart.getItemsOrdered() != null) {
			tblMedia.setItems(cart.getItemsOrdered());
		}

		btnPlay.setVisible(false);
		btnRemove.setVisible(false);

		costLabel.setText(cart.totalCost() + " $");

		// update total cost whenever cart changes
		cart.getItemsOrdered().addListener((javafx.collections.ListChangeListener<Media>) c -> {
			costLabel.setText(cart.totalCost() + " $");
		});

		// show/hide buttons based on selected item
		tblMedia.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Media>() {
			@Override
			public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
				updateButtonBar(newValue);
			}
		});

		// filter
		tfFilter.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				showFilteredMedia(newValue);
			}
		});
	}

	void updateButtonBar(Media media) {
		if (media == null) {
			btnPlay.setVisible(false);
			btnRemove.setVisible(false);
		} else {
			btnRemove.setVisible(true);
			if (media instanceof Playable) {
				btnPlay.setVisible(true);
			} else {
				btnPlay.setVisible(false);
			}
		}
	}

	void showFilteredMedia(String filterText) {
		if (filterText == null || filterText.isEmpty()) {
			tblMedia.setItems(cart.getItemsOrdered());
			return;
		}

		FilteredList<Media> filteredList = new FilteredList<>(cart.getItemsOrdered());

		if (radioBtnFilterId.isSelected()) {
			try {
				int id = Integer.parseInt(filterText.trim());
				filteredList.setPredicate(media -> media.getId() == id);
			} catch (NumberFormatException e) {
				filteredList.setPredicate(media -> false);
			}
		} else {
			filteredList.setPredicate(media -> media.getTitle().toLowerCase().contains(filterText.toLowerCase()));
		}

		tblMedia.setItems(filteredList);
	}

	@FXML
	void btnPlayPressed(ActionEvent event) {
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		if (media instanceof Playable) {
			try {
				((Playable) media).play();
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setTitle("Playing");
				alert.setHeaderText(null);
				alert.setContentText("Now playing: " + media.getTitle());
				alert.showAndWait();
			} catch (PlayerException e) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Error");
				alert.setHeaderText(null);
				alert.setContentText(e.getMessage());
				alert.showAndWait();
			}
		}
	}

	@FXML
	void btnRemovePressed(ActionEvent event) {
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		cart.removeMedia(media);
		updateButtonBar(null);
	}

	@FXML
	void btnPlaceOrderPressed(ActionEvent event) {
		Order order = new Order(cart);
		order.print();
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Order Placed");
		alert.setHeaderText(null);
		alert.setContentText("Order placed! Total: " + order.totalCost() + " $");
		alert.showAndWait();
	}

	@FXML
	void btnViewStorePressed(ActionEvent event) {
		try {
			final String STORE_FXML_FILE_PATH = "/hust/soict/dsai/aims/screen/customer/view/Store.fxml";
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
			ViewStoreController viewStoreController = new ViewStoreController(store, cart);
			fxmlLoader.setController(viewStoreController);
			Parent root = fxmlLoader.load();

			Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			stage.setScene(new Scene(root));
			stage.setTitle("Store");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
