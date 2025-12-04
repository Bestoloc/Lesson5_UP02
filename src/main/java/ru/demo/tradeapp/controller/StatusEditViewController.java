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

public class StatusEditViewController implements Initializable {

    @FXML
    private Button BtnCancel;

    @FXML
    private Button BtnSave;
    private StatusService statusService = new StatusService();
    @FXML
    private TextField TextFieldStatus;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        if (Manager.currentsStatus != null) {

            TextFieldStatus.setText(Manager.currentsStatus.getTitle());



        } else {
            Manager.currentsStatus = new Status();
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
        Manager.currentsStatus.setTitle(TextFieldStatus.getText());

        if (Manager.currentsStatus.getStatusId() == null) {

            statusService.save(Manager.currentsStatus);
            MessageBox("Информация", "", "Данные сохранены успешно", Alert.AlertType.INFORMATION);
        } else {
            statusService.update(Manager.currentsStatus);
            MessageBox("Информация", "", "Данные обновлены успешно", Alert.AlertType.INFORMATION);
        }
        Stage stage = (Stage) BtnSave.getScene().getWindow();
        stage.close();
    }

    StringBuilder checkFields() {
        StringBuilder error = new StringBuilder();
        if (TextFieldStatus.getText().isEmpty()) {
            error.append("Укажите название статуса\n");
        }


        return error;
    }



}
