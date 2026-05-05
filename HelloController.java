package com.example.fovarosgui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.Collections;
import java.util.Scanner;

public class HelloController {
    @FXML
    public TextField fovarosTfield;
    @FXML
    public TextField lakossagTfield;
    @FXML
    public ListView varosokView;

    ObservableList<Fovaros> varosok = FXCollections.observableArrayList();

    private FileChooser fc = new FileChooser();

    public void initialize(){
        fc.setInitialDirectory(new File("./"));
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV fájlok","*.csv"));
    }

    public void szures() {
        int varosIndex = varosokView.getSelectionModel().getSelectedIndex();
        Fovaros selected = varosok.get(varosIndex);
        fovarosTfield.setText(selected.getFovaros());
        lakossagTfield.setText(String.format("%d fő",selected.getFovarosLakossag()));
    }

    public void onMegnyitasClick(ActionEvent actionEvent) {
        File fbe = fc.showOpenDialog(varosokView.getScene().getWindow());
        varosokView.getItems().clear();
        readData(fbe);
        System.out.println("beolvasott adatok: " + varosok.size());
        Collections.sort(varosok,(a, b) -> a.getNev().compareTo(b.getNev()));
        varosok.forEach((obj)->varosokView.getItems().add(obj));
        varosokView.getSelectionModel().select(0);
        szures();
    }

    public void readData(File fbe){
        varosok.clear();
        try(Scanner scanner = new Scanner(fbe)){
            scanner.nextLine();
            while (scanner.hasNextLine()){
                varosok.add(new Fovaros(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }


    public void onKilepesClick(ActionEvent actionEvent) {
        Platform.exit();
    }


    public void onNevjegyClick(ActionEvent actionEvent) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Névjegy");
        info.setHeaderText(null);
        info.setContentText("Főváros v1.0.0\n (C) Kandó");
        info.showAndWait();

    }
}
