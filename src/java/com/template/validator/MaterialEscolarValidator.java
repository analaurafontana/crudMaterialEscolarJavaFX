package com.template.validator;

import com.template.util.DialogUtil;
import java.util.ArrayList;
import java.util.List;

public class MaterialEscolarValidator implements IMaterialEscolarValidator {

    @Override
    public boolean validarCampos(String nome, String quantidade, String preco, String fornecedor) {
        List<Validador> validadores = new ArrayList<>();

        validadores.add(new CampoObrigatorioValidator("Nome", nome));
        validadores.add(new CampoObrigatorioValidator("Quantidade", quantidade));
        validadores.add(new CampoObrigatorioValidator("Preço", preco));
        validadores.add(new CampoObrigatorioValidator("Fornecedor", fornecedor));

        validadores.add(new PrecoValidator(preco));
        validadores.add(new QuantidadeValidator(quantidade));

        for (Validador validador : validadores) {
            if (!validador.validar(validador.getValor())) {
                DialogUtil.mostrarAviso(validador.getMensagemErro());
                return false;
            }
        }

        return true;
    }
}