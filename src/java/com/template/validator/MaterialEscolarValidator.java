package com.template.validator;

import com.template.util.DialogUtil;

public class MaterialEscolarValidator {
    public static boolean validarCampos(String nome, String quantidade, String preco, String fornecedor) {
        if (nome == null || nome.trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Nome é obrigatório.");
            return false;
        }

        if (quantidade == null || quantidade.trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Quantidade é obrigatório.");
            return false;
        }

        try {
            int qtd = Integer.parseInt(quantidade.trim());
            if (qtd <= 0) {
                DialogUtil.mostrarAviso("A quantidade deve ser maior que zero.");
                return false;
            }
        } catch (NumberFormatException e) {
            DialogUtil.mostrarAviso("A quantidade deve ser um número inteiro válido.");
            return false;
        }

        if (preco == null || preco.trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Preço é obrigatório.");
            return false;
        }

        try {
            double prc = Double.parseDouble(preco.trim().replace(",", "."));
            if (prc <= 0) {
                DialogUtil.mostrarAviso("O preço deve ser maior que zero.");
                return false;
            }
        } catch (NumberFormatException e) {
            DialogUtil.mostrarAviso("O preço deve ser um valor numérico válido.");
            return false;
        }

        if (fornecedor == null || fornecedor.trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Fornecedor é obrigatório.");
            return false;
        }

        return true;
    }
}
