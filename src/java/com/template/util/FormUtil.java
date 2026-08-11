package com.template.util;

import com.template.model.dto.MaterialEscolarDTO;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class FormUtil {
    public static void limparCampos(TableView<?> tabela, TextField... campos) {
        for (TextField campo : campos) {
            if (campo != null) {
                campo.clear();
            }
        }
        if (tabela != null) {
            tabela.getSelectionModel().clearSelection();
        }
    }

    public static void preencherCampos(MaterialEscolarDTO dto, TextField txtID, TextField txtNome,
                                       TextField txtQuantidade, TextField txtPreco, TextField txtFornecedor) {
        if (dto != null) {
            txtID.setText(String.valueOf(dto.getId()));
            txtNome.setText(dto.getNome());
            txtQuantidade.setText(String.valueOf(dto.getQuantidade()));
            txtPreco.setText(String.valueOf(dto.getPreco()));
            txtFornecedor.setText(dto.getFornecedor());
        }
    }

    public static MaterialEscolarDTO extrairDTO(TextField txtID, TextField txtNome,
                                                TextField txtQuantidade, TextField txtPreco, TextField txtFornecedor) {
        MaterialEscolarDTO dto = new MaterialEscolarDTO();

        if (txtID.getText() != null && !txtID.getText().trim().isEmpty()) {
            dto.setId(Integer.parseInt(txtID.getText().trim()));
        }

        dto.setNome(txtNome.getText().trim());
        dto.setQuantidade(Integer.parseInt(txtQuantidade.getText().trim()));
        dto.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(",", ".")));
        dto.setFornecedor(txtFornecedor.getText().trim());

        return dto;
    }
}
