package com.template.validator;

public class PrecoValidator implements Validador<String> {

    private final String valor;

    public PrecoValidator(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return false;
        }
        try {
            double preco = Double.parseDouble(valor.replace(",", "."));
            return preco > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public String getValor() {
        return this.valor;
    }

    @Override
    public String getMensagemErro() {
        return "O preço deve ser um número válido e maior que zero.";
    }
}