package com.financeiro.controlefinanceiro.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label labelSaldo;

    @FXML
    public void initialize() {
        labelSaldo.setText("R$ 0,00");
    }
}
