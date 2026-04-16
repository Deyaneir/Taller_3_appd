package entidades;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class controller {

    @FXML
    private TextField TXTN1;

    @FXML
    private TextField TXTN2;

    @FXML
    private Label lbmResult;

    private Cliente cliente = new Cliente();

    @FXML
    public void sumar() {
        operar("+");
    }

    @FXML
    public void restar() {
        operar("-");
    }

    @FXML
    public void multiplicar() {
        operar("*");
    }

    @FXML
    public void dividir() {
        operar("/");
    }

    @FXML
    public void limpiar() {
        TXTN1.clear();
        TXTN2.clear();
        lbmResult.setText("");
    }

    private void operar(String op) {
        try {
            double n1 = Double.parseDouble(TXTN1.getText());
            double n2 = Double.parseDouble(TXTN2.getText());

            String res = cliente.enviar("192.168.100.43", 5000, n1, n2, op);

            lbmResult.setText(res);

        } catch (Exception e) {
            lbmResult.setText("Error");
        }
    }
}