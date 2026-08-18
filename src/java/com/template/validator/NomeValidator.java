package com.template.validator;

public class NomeValidator implements Validador<String> {
    private final String nome;

    public NomeValidator(String nome) {
        this.nome = nome;
    }

    @Override
    public boolean validar(String valorAtual) {
        return this.nome != null && !this.nome.trim().isEmpty();
    }

    @Override
    public String getMensagemErro() {
        return "Digite um nome válido!";
    }

    @Override
    public String getValor() {
        return nome;
    }
}