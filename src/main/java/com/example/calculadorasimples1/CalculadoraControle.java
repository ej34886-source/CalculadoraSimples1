package com.example.calculadorasimples1;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
public class CalculadoraControle {
    @FXML
    private TextField display;
    private String entrada = "";
    private double resultado = 0;
    private String operador = "";
    private boolean novoNumero = true;

    @FXML
    public void inicializar() {
        display.setText("0");
    }

    @FXML
    void escolherNumero(ActionEvent event) {
        String botaoSelecionado = ((Button) event.getSource()).getText();

        if (novoNumero) {
            display.setText(botaoSelecionado);
            novoNumero = false;
        } else {
            display.setText(display.getText() + botaoSelecionado);
        }
        entrada = display.getText();
    }

    @FXML
    void esolherOperacao(ActionEvent event) {
        String novaOpera = ((Button) event.getSource()).getText();
        if (!entrada.isEmpty()) {
            double valor = Double.parseDouble(entrada);
            if (operador.isEmpty() || novoNumero) {
                resultado = valor;
            } else {
                switch (operador) {
                    case "+":
                        resultado += valor;
                        break;
                    case "-":
                        resultado -= valor;
                        break;
                    case "*":
                        resultado *= valor;
                        break;
                    case "/":
                        if (valor != 0) {
                            resultado /= valor;
                        } else {
                            display.setText("Erro, divisao por 0.");
                            entrada = "";
                            operador = "";
                            novoNumero = true;
                            return;
                        }
                        break;


                }
            }
            operador = novaOpera;
            display.setText(String.valueOf(resultado));
            entrada = "";
            novoNumero = true;


        }
    }
    @FXML
    void handleEqualsButton(ActionEvent event) {
        if (!operador.isEmpty() && !entrada.isEmpty()){
            double valor = Double.parseDouble(entrada);
            switch (operador){
                case "+":
                    resultado += valor;
                    break;
                case "-":
                    resultado -= valor;
                    break;
                case "*":
                    resultado *= valor;
                    break;
                case "/":
                    if (valor != 0){
                        resultado /= valor;
                    }else {
                        display.setText("Erro, divisao por 0.");
                        entrada = "";
                        operador = "";
                        return;
                    }
                    break;

            }
            display.setText(String.valueOf(resultado));
            operador ="";
            entrada = String.valueOf(resultado);
            novoNumero = true;
        }
    }
    @FXML
    void hadlerCLearButton(){
        entrada = "";
        resultado = 0;
        operador = "";
        novoNumero = true;
        display.setText("0");
    }


}
