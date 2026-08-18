package com.template.validator;

import java.util.regex.Pattern;

public class QuantidadeValidator implements Validador<String> {
    private static final String QUANTIDADE_REGEX = "^[0-9]+$";
    private final Pattern pattern = Pattern.compile(QUANTIDADE_REGEX);
    private final String quantidade;

    public QuantidadeValidator(String quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public boolean validar(String valorAtual) {
        return this.quantidade != null && pattern.matcher(this.quantidade).matches();
    }

    @Override
    public String getMensagemErro() {
        return "A quantidade deve conter apenas números inteiros!";
    }

    @Override
    public String getValor() {
        return quantidade;
    }
}