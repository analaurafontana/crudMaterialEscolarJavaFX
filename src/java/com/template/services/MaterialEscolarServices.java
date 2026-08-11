package com.template.services;

import com.template.model.dao.MaterialEscolarDAO;
import com.template.model.dto.MaterialEscolarDTO;

import java.util.Comparator;
import java.util.List;

public class MaterialEscolarServices {
    private final MaterialEscolarDAO dao;

    public MaterialEscolarServices() {
        this.dao = new MaterialEscolarDAO();
    }

    public List<MaterialEscolarDTO> listarOrdenado() throws Exception {
        List<MaterialEscolarDTO> lista = dao.listar();
        lista.sort(Comparator.comparingInt(MaterialEscolarDTO::getId));
        return lista;
    }

    public void salvar(MaterialEscolarDTO dto) throws Exception {
        dao.cadastrar(dto);
    }

    public void atualizar(MaterialEscolarDTO dto) throws Exception {
        dao.atualizar(dto);
    }

    public void excluir(int id) throws Exception {
        dao.excluir(id);
    }
}
