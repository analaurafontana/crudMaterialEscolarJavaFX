package com.template.validator;

// garante q apenas dados validos chegarao ao banco
public interface IMaterialEscolarValidator {
    boolean validarCampos(String nome, String quantidade, String preco, String fornecedor); //garante q a interface sabe exatamente qual metodo chamar


    // Tela JavaFX (FXML) ➔ Controller (coleta o texto digitado) ➔ Validator (valida as regras) ➔ Services (processa) ➔ DAO (grava no banco).
}