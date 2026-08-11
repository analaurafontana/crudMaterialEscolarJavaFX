package com.template.model.dao;

import com.template.model.Conexao;
import com.template.model.dto.MaterialEscolarDTO;
import com.template.util.DialogUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class MaterialEscolarDAO {

    public void cadastrar(MaterialEscolarDTO materialCadastrar) {
        String sqlInserirMaterial =
                "INSERT INTO material_escolar (nome, quantidade, preco, fornecedor) VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement preparedStatement =
                     conexao.prepareStatement(sqlInserirMaterial)) {

            preparedStatement.setString(1, materialCadastrar.getNome());
            preparedStatement.setInt(2, materialCadastrar.getQuantidade());
            preparedStatement.setDouble(3, materialCadastrar.getPreco());
            preparedStatement.setString(4, materialCadastrar.getFornecedor());

            preparedStatement.executeUpdate();

            DialogUtil.mostrarInformacao(
                    "Material cadastrado com sucesso!"
            );

        } catch (SQLException e) {
            DialogUtil.mostrarErro(
                    "Erro ao cadastrar material: " + e.getMessage()
            );
        }
    }

    public List<MaterialEscolarDTO> listar() {
        List<MaterialEscolarDTO> listaMaterial = new ArrayList<>();

        String sqlListarMaterial =
                "SELECT * FROM material_escolar";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement preparedStatement =
                     conexao.prepareStatement(sqlListarMaterial);
             ResultSet resultado =
                     preparedStatement.executeQuery()) {

            while (resultado.next()) {
                MaterialEscolarDTO material = new MaterialEscolarDTO();

                material.setId(resultado.getInt("id"));
                material.setNome(resultado.getString("nome"));
                material.setQuantidade(resultado.getInt("quantidade"));
                material.setPreco(resultado.getDouble("preco"));
                material.setFornecedor(resultado.getString("fornecedor"));

                listaMaterial.add(material);
            }

        } catch (SQLException e) {
            DialogUtil.mostrarErro(
                    "Erro ao listar materiais: " + e.getMessage()
            );
        }

        return listaMaterial;
    }

    public void atualizar(MaterialEscolarDTO atualizarMaterial) {
        String sqlAtualizarMaterial =
                "UPDATE material_escolar SET nome = ?, quantidade = ?, preco = ?, fornecedor = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement preparedStatement =
                     conexao.prepareStatement(sqlAtualizarMaterial)) {

            preparedStatement.setString(1, atualizarMaterial.getNome());
            preparedStatement.setInt(2, atualizarMaterial.getQuantidade());
            preparedStatement.setDouble(3, atualizarMaterial.getPreco());
            preparedStatement.setString(4, atualizarMaterial.getFornecedor());
            preparedStatement.setInt(5, atualizarMaterial.getId());

            preparedStatement.executeUpdate();

            DialogUtil.mostrarInformacao(
                    "Material atualizado com sucesso!"
            );

        } catch (SQLException e) {
            DialogUtil.mostrarErro(
                    "Erro ao atualizar material: " + e.getMessage()
            );
        }
    }

    public void excluir(int idMaterial) {
        String sqlExcluirMaterial =
                "DELETE FROM material_escolar WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement preparedStatement =
                     conexao.prepareStatement(sqlExcluirMaterial)) {

            preparedStatement.setInt(1, idMaterial);

            preparedStatement.executeUpdate();

            DialogUtil.mostrarInformacao(
                    "Material excluído com sucesso!"
            );

        } catch (SQLException e) {
            DialogUtil.mostrarErro(
                    "Erro ao excluir material: " + e.getMessage()
            );
        }
    }
}
