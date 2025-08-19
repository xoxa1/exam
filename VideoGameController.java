package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.VideoGame;
import util.JsonReader;

import java.util.List;

public class VideoGameController {

    @FXML private TableView<VideoGame> table;
    @FXML private TableColumn<VideoGame, String> nameCol;
    @FXML private TableColumn<VideoGame, String> platformCol;
    @FXML private TableColumn<VideoGame, Integer> yearCol;
    @FXML private TableColumn<VideoGame, String> genreCol;
    @FXML private TableColumn<VideoGame, String> publisherCol;
    @FXML private TableColumn<VideoGame, Double> globalSalesCol;

    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        platformCol.setCellValueFactory(new PropertyValueFactory<>("platform"));
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        publisherCol.setCellValueFactory(new PropertyValueFactory<>("publisher"));
        globalSalesCol.setCellValueFactory(new PropertyValueFactory<>("global_sales"));

        List<VideoGame> games = JsonReader.loadGames("src/main/resources/VideoGames (2).json");
        ObservableList<VideoGame> observableList = FXCollections.observableArrayList(games);
        table.setItems(observableList);
    }
}
