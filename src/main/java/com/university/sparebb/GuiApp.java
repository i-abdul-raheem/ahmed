package com.university.sparebb;

import com.university.sparebb.storage.FileBookingPersistence;
import java.nio.file.Path;
import java.util.ServiceLoader;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX GUI for sprint 3. Keeps UI minimal while reusing sprint 2 logic.
 */
public final class GuiApp extends Application {
  private final BookingManager manager = BookingManager.instance();
  private final ObservableList<Accommodation> accommodations =
      FXCollections.observableArrayList();
  private final ObservableList<User> users = FXCollections.observableArrayList();
  private final Label statusLabel = new Label("Ready.");
  private final Button bookButton = new Button("Book");
  private final Button releaseButton = new Button("Release");

  @Override
  public void start(Stage stage) {
    loadDataFromProvider();
    manager.setPersistence(
        new FileBookingPersistence(
            Path.of(System.getProperty("user.home"), ".sparebb", "bookings.txt")));
    refreshList();
    users.setAll(manager.allUsers());
    VBox root = new VBox(10);
    root.setPadding(new Insets(12));

    Label title = new Label("SpareBB Booking Console");
    title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    ListView<Accommodation> listView = new ListView<>(accommodations);
    listView.setCellFactory(list -> new AccommodationCell());

    ComboBox<User> userPicker = new ComboBox<>(users);
    userPicker.setPromptText("Select user");
    userPicker.getSelectionModel().selectFirst();

    TextArea detailArea = new TextArea();
    detailArea.setEditable(false);
    detailArea.setPrefRowCount(6);

    listView.getSelectionModel()
        .selectedItemProperty()
        .addListener((obs, oldValue, newValue) -> detailArea.setText(describe(newValue)));

    bookButton.setOnAction(event -> bookSelected(listView, userPicker));
    releaseButton.setOnAction(event -> releaseSelected(listView, userPicker));

    HBox controls = new HBox(8, userPicker, bookButton, releaseButton);
    BorderPane pane = new BorderPane();
    pane.setCenter(listView);
    pane.setBottom(detailArea);
    pane.setPadding(new Insets(8, 0, 8, 0));

    root.getChildren().addAll(title, pane, controls, statusLabel);
    Scene scene = new Scene(root, 680, 420);
    stage.setScene(scene);
    stage.setTitle("SpareBB JavaFX Demo");
    stage.show();
  }

  private void loadDataFromProvider() {
    ServiceLoader<DataProvider> loader = ServiceLoader.load(DataProvider.class);
    DataProvider provider = loader.findFirst().orElse(null);
    if (provider == null) {
      statusLabel.setText(
          "No DataProvider found. Register accommodations and users programmatically.");
      disableActions();
      return;
    }
    provider.users().forEach(manager::registerUser);
    provider.accommodations().forEach(manager::registerAccommodation);
    if (manager.allInventory().isEmpty() || manager.allUsers().isEmpty()) {
      statusLabel.setText("DataProvider returned no data; booking actions disabled.");
      disableActions();
    }
  }

  private void bookSelected(ListView<Accommodation> listView, ComboBox<User> userPicker) {
    Accommodation selected = listView.getSelectionModel().getSelectedItem();
    User actor = userPicker.getValue();
    if (selected == null || actor == null) {
      statusLabel.setText("Select an accommodation and user first.");
      return;
    }
    BookingManager.BookingResult result = manager.book(selected.id(), actor.id());
    statusLabel.setText(result.message());
    refreshList();
  }

  private void releaseSelected(ListView<Accommodation> listView, ComboBox<User> userPicker) {
    Accommodation selected = listView.getSelectionModel().getSelectedItem();
    User actor = userPicker.getValue();
    if (selected == null || actor == null) {
      statusLabel.setText("Select an accommodation and user first.");
      return;
    }
    BookingManager.BookingResult result = manager.release(selected.id(), actor.id());
    statusLabel.setText(result.message());
    refreshList();
  }

  private void refreshList() {
    accommodations.setAll(manager.allInventory());
    if (accommodations.isEmpty()) {
      disableActions();
    } else {
      enableActions();
    }
  }

  private String describe(Accommodation accommodation) {
    if (accommodation == null) {
      return "Select an item to see details.";
    }
    return accommodation.listing();
  }

  private void disableActions() {
    bookButton.setDisable(true);
    releaseButton.setDisable(true);
  }

  private void enableActions() {
    bookButton.setDisable(false);
    releaseButton.setDisable(false);
  }

  private static final class AccommodationCell extends ListCell<Accommodation> {
    @Override
    protected void updateItem(Accommodation item, boolean empty) {
      super.updateItem(item, empty);
      if (empty || item == null) {
        setText(null);
        return;
      }
      setText(item.title() + " — " + item.bookedStatus());
    }
  }

  public static void main(String[] args) {
    launch(args);
  }
}
