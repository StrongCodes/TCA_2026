package com.spartacus.services;

import java.util.List;
import java.util.Map;

import com.spartacus.dao.CarroDAO;

public class services_BuscaCarros {

    public static List<Map<String, Object>> PesquisarCarros(String Pesquisa) {

        if (Pesquisa == null || Pesquisa.isBlank()) {
            return List.of();
        }

        return CarroDAO.PesquisarCarros(Pesquisa.trim());
    }
}