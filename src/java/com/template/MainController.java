package com.template;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainController {

    private static final Logger logger =
            Logger.getLogger(MaterialEscolarDAO.class.getName());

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
    private void carregarMaterialEscolar() {

        MaterialEscolarDAO dao = new MaterialEscolarDAO();

        List<MaterialEscolarDTO> lista = dao.listar();

        ObservableList<MaterialEscolarDTO> listaOrdenada =
                FXCollections.observableArrayList(lista);

        listaOrdenada.sort(
                Comparator.comparingInt(MaterialEscolarDTO::getId));

        tblMaterialEscolar.setItems(listaOrdenada);
    }

    @FXML
    private void carregarCampos() {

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

    // =====================================================
    // NOVO MÉTODO - VALIDAÇÃO DOS CAMPOS OBRIGATÓRIOS
    // =====================================================
    private boolean validarCampos() {

        if (txtNome.getText().trim().isEmpty()) {
            mostrarMensagem("O campo Nome é obrigatório.");
            txtNome.requestFocus();
            return false;
        }

        if (txtQuantidade.getText().trim().isEmpty()) {
            mostrarMensagem("O campo Quantidade é obrigatório.");
            txtQuantidade.requestFocus();
            return false;
        }

        if (txtPreco.getText().trim().isEmpty()) {
            mostrarMensagem("O campo Preço é obrigatório.");
            txtPreco.requestFocus();
            return false;
        }

        if (txtFornecedor.getText().trim().isEmpty()) {
            mostrarMensagem("O campo Fornecedor é obrigatório.");
            txtFornecedor.requestFocus();
            return false;
        }

        return true;
    }

    // =====================================================
    // NOVO MÉTODO - ALERTA
    // =====================================================
    private void mostrarMensagem(String mensagem) {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Atenção");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    private void btnSalvarAction(ActionEvent event) {

        try {

            if (!validarCampos()) {
                return;
            }

            MaterialEscolarDTO material = new MaterialEscolarDTO();

            material.setNome(txtNome.getText());
            material.setQuantidade(
                    Integer.parseInt(txtQuantidade.getText()));
            material.setPreco(
                    Double.parseDouble(txtPreco.getText()));
            material.setFornecedor(
                    txtFornecedor.getText());

            new MaterialEscolarDAO().cadastrar(material);

            carregarMaterialEscolar();
            btnLimparAction(null);

            logger.log(Level.INFO, "Salvo com sucesso!");

        } catch (Exception e) {

            logger.log(Level.SEVERE,
                    "Erro ao salvar", e);
        }
    }

    @FXML
    private void btnEditarAction(ActionEvent event) {

        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado != null) {

            try {

                if (!validarCampos()) {
                    return;
                }

                MaterialEscolarDTO material =
                        new MaterialEscolarDTO();

                material.setId(selecionado.getId());
                material.setNome(txtNome.getText());
                material.setQuantidade(
                        Integer.parseInt(txtQuantidade.getText()));
                material.setPreco(
                        Double.parseDouble(txtPreco.getText()));
                material.setFornecedor(
                        txtFornecedor.getText());

                new MaterialEscolarDAO().atualizar(material);

                carregarMaterialEscolar();
                btnLimparAction(null);

                logger.log(Level.INFO,
                        "Atualizado com sucesso!");

            } catch (Exception e) {

                logger.log(Level.SEVERE,
                        "Erro ao editar", e);
            }
        }
    }

    @FXML
    private void btnDeletarAction(ActionEvent event) {

        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado != null) {

            // =====================================================
            // NOVA CONFIRMAÇÃO DE EXCLUSÃO
            // =====================================================

            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);

            confirmacao.setTitle("Confirmação");
            confirmacao.setHeaderText(null);
            confirmacao.setContentText(
                    "Deseja realmente excluir este material?");

            Optional<ButtonType> resultado =
                    confirmacao.showAndWait();

            if (resultado.isPresent()
                    && resultado.get() == ButtonType.OK) {

                new MaterialEscolarDAO()
                        .excluir(selecionado.getId());

                carregarMaterialEscolar();
                btnLimparAction(null);

                logger.log(Level.INFO,
                        "Excluído com sucesso!");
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

        tblMaterialEscolar.getSelectionModel()
                .clearSelection();

        // =====================================================
        // NOVO - CURSOR VOLTA PARA O PRIMEIRO CAMPO
        // =====================================================
        txtNome.requestFocus();
    }

    @FXML
    private void initialize() {

        colID.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome"));

        colQuantidade.setCellValueFactory(
                new PropertyValueFactory<>("quantidade"));

        colPreco.setCellValueFactory(
                new PropertyValueFactory<>("preco"));

        colFornecedor.setCellValueFactory(
                new PropertyValueFactory<>("fornecedor"));

        txtID.setEditable(false);       // impede digitação
        txtID.setFocusTraversable(false); // remove do TAB

        carregarMaterialEscolar();

        tblMaterialEscolar.getSelectionModel()
                .selectedItemProperty()
                .addListener(
                        (obs, oldSel, newSel) -> carregarCampos());

        // =====================================================
        // NOVO - CURSOR INICIAL
        // =====================================================
        txtNome.requestFocus();
    }
}