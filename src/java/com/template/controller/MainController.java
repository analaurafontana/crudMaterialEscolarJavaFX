package com.template.controller;

import com.template.model.dto.MaterialEscolarDTO;
import com.template.services.MaterialEscolarServices;
import com.template.util.DialogUtil;
import com.template.util.FormUtil;
import com.template.validator.IMaterialEscolarValidator;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainController implements Initializable {

    private static final Logger logger = Logger.getLogger(MainController.class.getName());

    private final MaterialEscolarServices service = new MaterialEscolarServices();
    private final IMaterialEscolarValidator validator;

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

    // Construtor utilizado pela fábrica de controladores para injeção de dependência
    public MainController(IMaterialEscolarValidator validator) {
        this.validator = validator;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarTabela();
        carregarMaterialEscolar();

        tblMaterialEscolar.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> FormUtil.preencherCampos(newSel, txtID, txtNome, txtQuantidade, txtPreco, txtFornecedor)
        );

        txtNome.requestFocus();
    }

    private void configurarTabela() {
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colFornecedor.setCellValueFactory(new PropertyValueFactory<>("fornecedor"));

        txtID.setEditable(false);
        txtID.setFocusTraversable(false);
    }

    @FXML
    public void carregarMaterialEscolar() {
        try {
            tblMaterialEscolar.setItems(FXCollections.observableArrayList(service.listarOrdenado()));
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao carregar dados da tabela", e);
        }
    }

    @FXML
    private void btnSalvarAction(ActionEvent event) {
        if (!validarEntrada()) return;

        try {
            MaterialEscolarDTO dto = FormUtil.extrairDTO(txtID, txtNome, txtQuantidade, txtPreco, txtFornecedor);
            service.salvar(dto);
            posAcaoSucesso("Salvo com sucesso!");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao salvar", e);
            DialogUtil.mostrarErro("Erro ao salvar no banco de dados.");
        }
    }

    @FXML
    private void btnEditarAction(ActionEvent event) {
        if (tblMaterialEscolar.getSelectionModel().getSelectedItem() == null) {
            DialogUtil.mostrarAviso("Selecione um item na tabela para editar.");
            return;
        }

        if (!validarEntrada()) return;

        try {
            MaterialEscolarDTO dto = FormUtil.extrairDTO(txtID, txtNome, txtQuantidade, txtPreco, txtFornecedor);
            service.atualizar(dto);
            posAcaoSucesso("Atualizado com sucesso!");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erro ao editar", e);
            DialogUtil.mostrarErro("Erro ao atualizar o item.");
        }
    }

    @FXML
    private void btnDeletarAction(ActionEvent event) {
        MaterialEscolarDTO selecionado = tblMaterialEscolar.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            DialogUtil.mostrarAviso("Selecione um item na tabela para excluir.");
            return;
        }

        if (DialogUtil.confirmarExclusao("Deseja realmente excluir este material?")) {
            try {
                service.excluir(selecionado.getId());
                posAcaoSucesso("Excluído com sucesso!");
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Erro ao excluir", e);
                DialogUtil.mostrarErro("Erro ao excluir o item.");
            }
        }
    }

    @FXML
    private void btnLimparAction(ActionEvent event) {
        FormUtil.limparCampos(tblMaterialEscolar, txtID, txtNome, txtQuantidade, txtPreco, txtFornecedor);
        txtNome.requestFocus();
    }

    private boolean validarEntrada() {
        return validator.validarCampos(
                txtNome.getText(),
                txtQuantidade.getText(),
                txtPreco.getText(),
                txtFornecedor.getText()
        );
    }

    private void posAcaoSucesso(String mensagem) {
        carregarMaterialEscolar();
        btnLimparAction(null);
        logger.log(Level.INFO, mensagem);
    }
}