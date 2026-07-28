package com.template.controller;

import com.template.model.dao.MaterialEscolarDAO;
import com.template.model.dto.MaterialEscolarDTO;
import com.template.util.DialogUtil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainController {
    private static final Logger logger =
            Logger.getLogger(MainController.class.getName());

    @FXML private Button btnSalvar;
    @FXML private Button btnEditar;
    @FXML private Button btnDeletar;
    @FXML private Button btnLimpar;

    @FXML private TextField txtID;
    @FXML private TextField txtNome;
    @FXML private TextField txtQuantidade;
    @FXML private TextField txtPreco;
    @FXML private TextField txtFornecedor;

    @FXML private TableView<MaterialEscolarDTO> tblMaterialEscolar;

    @FXML private TableColumn<MaterialEscolarDTO, Integer> colID;
    @FXML private TableColumn<MaterialEscolarDTO, String> colNome;
    @FXML private TableColumn<MaterialEscolarDTO, Integer> colQuantidade;
    @FXML private TableColumn<MaterialEscolarDTO, Double> colPreco;
    @FXML private TableColumn<MaterialEscolarDTO, String> colFornecedor;

    @FXML
    public void carregarMaterialEscolar() {
        try {
            MaterialEscolarDAO dao = new MaterialEscolarDAO();
            List<MaterialEscolarDTO> lista = dao.listar();

            ObservableList<MaterialEscolarDTO> listaOrdenada =
                    FXCollections.observableArrayList(lista);

            listaOrdenada.sort(Comparator.comparingInt(MaterialEscolarDTO::getId));
            tblMaterialEscolar.setItems(listaOrdenada);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao carregar dados da tabela", e);
        }
    }

    @FXML
    public void carregarCampos() {
        MaterialEscolarDTO material =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (material != null) {
            txtID.setText(String.valueOf(material.getId()));
            txtNome.setText(material.getNome());
            txtQuantidade.setText(String.valueOf(material.getQuantidade()));
            txtPreco.setText(String.valueOf(material.getPreco()));
            txtFornecedor.setText(material.getFornecedor());
        }
    }

    private boolean validarCampos() {
        if (txtNome.getText() == null || txtNome.getText().trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Nome é obrigatório.");
            txtNome.requestFocus();
            return false;
        }

        if (txtQuantidade.getText() == null || txtQuantidade.getText().trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Quantidade é obrigatório.");
            txtQuantidade.requestFocus();
            return false;
        }

        try {
            Integer.parseInt(txtQuantidade.getText().trim());
        } catch (NumberFormatException e) {
            DialogUtil.mostrarAviso("A Quantidade deve ser um número inteiro válido.");
            txtQuantidade.requestFocus();
            return false;
        }

        if (txtPreco.getText() == null || txtPreco.getText().trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Preço é obrigatório.");
            txtPreco.requestFocus();
            return false;
        }

        try {
            Double.parseDouble(txtPreco.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            DialogUtil.mostrarAviso("O Preço deve ser um valor numérico válido.");
            txtPreco.requestFocus();
            return false;
        }

        if (txtFornecedor.getText() == null || txtFornecedor.getText().trim().isEmpty()) {
            DialogUtil.mostrarAviso("O campo Fornecedor é obrigatório.");
            txtFornecedor.requestFocus();
            return false;
        }

        return true;
    }

    @FXML
    private void btnSalvarAction(ActionEvent event) {
        try {
            if (!validarCampos()) {
                return;
            }

            MaterialEscolarDTO material = new MaterialEscolarDTO();
            material.setNome(txtNome.getText().trim());
            material.setQuantidade(Integer.parseInt(txtQuantidade.getText().trim()));
            material.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(",", ".")));
            material.setFornecedor(txtFornecedor.getText().trim());

            new MaterialEscolarDAO().cadastrar(material);

            carregarMaterialEscolar();
            btnLimparAction(null);

            logger.log(Level.INFO, "Salvo com sucesso!");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao salvar", e);
            DialogUtil.mostrarErro("Erro ao salvar no banco de dados.");
        }
    }

    @FXML
    private void btnEditarAction(ActionEvent event) {
        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            DialogUtil.mostrarAviso("Selecione um item na tabela para editar.");
            return;
        }

        try {
            if (!validarCampos()) {
                return;
            }

            MaterialEscolarDTO material = new MaterialEscolarDTO();
            material.setId(selecionado.getId());
            material.setNome(txtNome.getText().trim());
            material.setQuantidade(Integer.parseInt(txtQuantidade.getText().trim()));
            material.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(",", ".")));
            material.setFornecedor(txtFornecedor.getText().trim());

            new MaterialEscolarDAO().atualizar(material);

            carregarMaterialEscolar();
            btnLimparAction(null);

            logger.log(Level.INFO, "Atualizado com sucesso!");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao editar", e);
            DialogUtil.mostrarErro("Erro ao atualizar o item.");
        }
    }

    @FXML
    private void btnDeletarAction(ActionEvent event) {
        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            DialogUtil.mostrarAviso("Selecione um item na tabela para excluir.");
            return;
        }

        boolean confirmado = DialogUtil.confirmarExclusao("Deseja realmente excluir este material?");

        if (confirmado) {
            try {
                new MaterialEscolarDAO().excluir(selecionado.getId());
                carregarMaterialEscolar();
                btnLimparAction(null);
                logger.log(Level.INFO, "Excluído com sucesso!");
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Erro ao excluir", e);
                DialogUtil.mostrarErro("Erro ao excluir o item.");
            }
        }
    }

    @FXML
    private void btnLimparAction(ActionEvent event) {
        txtID.clear();
        txtNome.clear();
        txtQuantidade.clear();
        txtPreco.clear();
        txtFornecedor.clear();

        tblMaterialEscolar.getSelectionModel().clearSelection();
        txtNome.requestFocus();
    }

    @FXML
    private void initialize() {
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colFornecedor.setCellValueFactory(new PropertyValueFactory<>("fornecedor"));

        txtID.setEditable(false);
        txtID.setFocusTraversable(false);

        carregarMaterialEscolar();

        tblMaterialEscolar.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> carregarCampos());

        txtNome.requestFocus();
    }
}