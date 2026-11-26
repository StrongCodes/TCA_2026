package com.spartacus.services;

import java.util.List;
import java.util.Map;

import com.spartacus.dao.carroDAO;

public class services_BuscaCarros {

    public static List<Map<String, Object>> PesquisarCarros(String Pesquisa) {

        if (Pesquisa == null || Pesquisa.isBlank()) {
            return List.of();
        }

        return carroDAO.PesquisarCarros(Pesquisa.trim());
    }
}