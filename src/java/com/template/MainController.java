package com.template;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Comparator; // Importado para fazer a ordenação
import java.util.List;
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

    // ================= LISTAR E ORDENAR =================
    @FXML
    private void carregarMaterialEscolar() {
        MaterialEscolarDAO dao = new MaterialEscolarDAO();
        List<MaterialEscolarDTO> lista = dao.listar();

        // Cria a lista observável com os dados do banco
        ObservableList<MaterialEscolarDTO> listaOrdenada = FXCollections.observableArrayList(lista);

        // Ordena a lista pelo ID de forma crescente antes de exibir
        listaOrdenada.sort(Comparator.comparingInt(MaterialEscolarDTO::getId));

        // Define os itens ordenados na tabela
        tblMaterialEscolar.setItems(listaOrdenada);
    }

    // ================= PREENCHER CAMPOS =================
    @FXML
    private void carregarCampos() {
        MaterialEscolarDTO m = tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (m != null) {
            txtID.setText(String.valueOf(m.getId()));
            txtNome.setText(m.getNome());
            txtQuantidade.setText(String.valueOf(m.getQuantidade()));
            txtPreco.setText(String.valueOf(m.getPreco()));
            txtFornecedor.setText(m.getFornecedor());
        }
    }

    // ================= SALVAR =================
    @FXML
    private void btnSalvarAction(ActionEvent event) {
        try {
            MaterialEscolarDTO m = new MaterialEscolarDTO();

            m.setNome(txtNome.getText());
            m.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
            m.setPreco(Double.parseDouble(txtPreco.getText()));
            m.setFornecedor(txtFornecedor.getText());

            new MaterialEscolarDAO().cadastrar(m);

            carregarMaterialEscolar();
            btnLimparAction(null);

            logger.log(Level.INFO, "Salvo com sucesso!");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao salvar", e);
        }
    }

    // ================= EDITAR =================
    @FXML
    private void btnEditarAction(ActionEvent event) {

        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            try {
                MaterialEscolarDTO m = new MaterialEscolarDTO();

                m.setId(selecionado.getId());
                m.setNome(txtNome.getText());
                m.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
                m.setPreco(Double.parseDouble(txtPreco.getText()));
                m.setFornecedor(txtFornecedor.getText());

                new MaterialEscolarDAO().atualizar(m);

                carregarMaterialEscolar();
                btnLimparAction(null);

                logger.log(Level.INFO, "Atualizado com sucesso!");

            } catch (Exception e) {
                logger.log(Level.SEVERE, "Erro ao editar", e);
            }
        }
    }

    // ================= DELETAR =================
    @FXML
    private void btnDeletarAction(ActionEvent event) {

        MaterialEscolarDTO selecionado =
                tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (selecionado != null) {

            new MaterialEscolarDAO().excluir(selecionado.getId());

            carregarMaterialEscolar();
            btnLimparAction(null);

            logger.log(Level.INFO, "Excluído com sucesso!");
        }
    }

    // ================= LIMPAR =================
    @FXML
    private void btnLimparAction(ActionEvent event) {

        txtID.clear();
        txtNome.clear();
        txtQuantidade.clear();
        txtPreco.clear();
        txtFornecedor.clear();

        tblMaterialEscolar.getSelectionModel().clearSelection();
    }

    // ================= INIT =================
    @FXML
    private void initialize() {

        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colFornecedor.setCellValueFactory(new PropertyValueFactory<>("fornecedor"));

        carregarMaterialEscolar();

        tblMaterialEscolar.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldSel, newSel) -> carregarCampos());
    }
}