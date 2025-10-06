package org.example.module5tipcalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent = NumberFormat.getPercentInstance();

    private BigDecimal tipPercentage = new BigDecimal("0.15"); // default 15%

    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    @FXML
    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);
        percent.setMinimumFractionDigits(0);


        StringBinding percentBinding = Bindings.createStringBinding(() ->
                        percent.format(tipPercentageSlider.getValue() / 100.0),
                tipPercentageSlider.valueProperty());
        tipPercentageLabel.textProperty().bind(percentBinding);


        amountTextField.textProperty().addListener((obs, oldVal, newVal) -> calculate());
        tipPercentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> calculate());
    }


    private void calculate() {
        try {
            BigDecimal amount = new BigDecimal(amountTextField.getText());
            tipPercentage = BigDecimal.valueOf(tipPercentageSlider.getValue() / 100.0);

            BigDecimal tip = amount.multiply(tipPercentage);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            tipTextField.clear();
            totalTextField.clear();
        }
    }
}
