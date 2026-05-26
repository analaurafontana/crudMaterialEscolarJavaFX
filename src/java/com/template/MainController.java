package com.template;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.event.ActionEvent;

public class MainController {
    @FXML private Button btnSalvar;
    @FXML private Button btnDeletar;
    @FXML private Button btnEditar;

    @FXML private TextField txtID;
    @FXML private TextField txtNome;
    @FXML private TextField txtQuantidade;
    @FXML private TextField txtPreco;
    @FXML private TextField txtFornecedor;

    @FXML private TableView<MaterialEscolarDTO> tblMaterialEscolar;

    @FXML private TableColumn<MaterialEscolarDTO, Integer> colID;
    @FXML private TableColumn<MaterialEscolarDTO, String> colNome;
    @FXML private TableColumn<MaterialEscolarDTO, Integer> colQuantidade;
    @FXML private TableColumn<MaterialEscolarDTO, Double> colPreco; // PADRONIZADO PARA DOUBLE
    @FXML private TableColumn<MaterialEscolarDTO, String> colFornecedor;

    @FXML
    private void btnSalvar(ActionEvent event) {
        String nome = txtNome.getText();
        int quantidade = Integer.parseInt(txtQuantidade.getText());
        double preco = Double.parseDouble(txtPreco.getText());
        String fornecedor = txtFornecedor.getText();

        MaterialEscolarDTO objmaterialescolardto = new MaterialEscolarDTO();
        objmaterialescolardto.setNome(nome);
        objmaterialescolardto.setQuantidade(quantidade);
        objmaterialescolardto.setPreco(preco);
        objmaterialescolardto.setFornecedor(fornecedor);

        MaterialEscolarDAO objmaterialescolardao = new MaterialEscolarDAO();

        objmaterialescolardao.cadastrar(objmaterialescolardto);

        carregarMaterialEscolar();
    }

    private void carregarMaterialEscolar() {
        System.out.println("Atualizando dados da tabela...");
    }

    @FXML
    private void btnDeletar(ActionEvent event) {
        MaterialEscolarDTO materialSelecionado = tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (materialSelecionado != null) {

            MaterialEscolarDAO objmaterialescolardao = new MaterialEscolarDAO();
            objmaterialescolardao.excluir(materialSelecionado.getId());

            carregarMaterialEscolar();

            System.out.println("Material deletado com sucesso!");

        } else {
            System.out.println("Por favor, selecione um material na tabela para deletar.");
        }
    }

    @FXML
    private void btnEditar(ActionEvent event) {
        MaterialEscolarDTO materialSelecionado = tblMaterialEscolar.getSelectionModel().getSelectedItem();

        if (materialSelecionado != null) {

            String nomeNovo = txtNome.getText();
            int quantidadeNova = Integer.parseInt(txtQuantidade.getText());
            double precoNovo = Double.parseDouble(txtPreco.getText());
            String fornecedorNovo = txtFornecedor.getText();


            MaterialEscolarDTO objmaterialescolardto = new MaterialEscolarDTO();
            objmaterialescolardto.setId(materialSelecionado.getId());
            objmaterialescolardto.setNome(nomeNovo);
            objmaterialescolardto.setQuantidade(quantidadeNova);
            objmaterialescolardto.setPreco(precoNovo);
            objmaterialescolardto.setFornecedor(fornecedorNovo);

            MaterialEscolarDAO objmaterialescolardao = new MaterialEscolarDAO();
            objmaterialescolardao.atualizar(objmaterialescolardto);

            carregarMaterialEscolar();

            System.out.println("Material atualizado com sucesso!");

        } else {
            System.out.println("Por favor, selecione um material na tabela para editar.");
        }
    }
}
