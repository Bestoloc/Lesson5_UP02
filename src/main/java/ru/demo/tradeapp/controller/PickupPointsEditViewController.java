package ru.demo.tradeapp.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import ru.demo.tradeapp.model.*;
import ru.demo.tradeapp.service.*;
import ru.demo.tradeapp.util.Manager;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ResourceBundle;

import static ru.demo.tradeapp.util.Manager.MessageBox;

public class PickupPointsEditViewController implements Initializable {
    boolean imageLoaded = false;
    @FXML
    private Button BtnCancel;

    @FXML
    private Button BtnSave;
    private PickupPointService pickupPointService = new PickupPointService();
    @FXML
    private TextField TextFieldAddress;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        if (Manager.currentPickupPoint != null) {

            TextFieldAddress.setText(Manager.currentPickupPoint.getTitle());



        } else {
            Manager.currentPickupPoint = new PickupPoint();
        }
    }

    @FXML
    void BtnCancelAction(ActionEvent event) {
        Stage stage = (Stage) BtnCancel.getScene().getWindow();
        // do what you have to do
        stage.close();
    }

    @FXML
    void BtnSaveAction(ActionEvent event) throws IOException {
        String error = checkFields().toString();
        if (!error.isEmpty()) {
            MessageBox("Ошибка", "Заполните поля", error, Alert.AlertType.ERROR);
            return;
        }
        Manager.currentPickupPoint.setTitle(TextFieldAddress.getText());

        if (Manager.currentPickupPoint.getPickupPointId() == null) {

            pickupPointService.save(Manager.currentPickupPoint);
            MessageBox("Информация", "", "Данные сохранены успешно", Alert.AlertType.INFORMATION);
        } else {
            pickupPointService.update(Manager.currentPickupPoint);
            MessageBox("Информация", "", "Данные обновлены успешно", Alert.AlertType.INFORMATION);
        }
        Stage stage = (Stage) BtnSave.getScene().getWindow();
        stage.close();
    }

    StringBuilder checkFields() {
        StringBuilder error = new StringBuilder();
        if (TextFieldAddress.getText().isEmpty()) {
            error.append("Укажите адресс\n");
        }


        return error;
    }



}
