package com.spartacus.services;

import com.spartacus.model.cliente;
import com.spartacus.dao.clienteDAO;
import com.spartacus.validators.verificacoes_Cadastro;
import com.spartacus.validators.verificacoes_Login;

public class services_Cliente {
    public static String CadastrarCliente(
        String nome,
        String senha,
        String email,
        String cpf
    ) throws Exception {

        String erro = verificacoes_Cadastro.ValidaCadastro_Cliente(
            nome, senha, email, cpf
        );

        if (erro != null) {
            return erro;
        }

        cliente novoCliente = new cliente(
            0, nome, senha, email, cpf
        );

        int existente = clienteDAO.VerificaClienteExistente(novoCliente);

        if (existente == 1) {
            return "CLIENTE_EXISTENTE";
        }

        if (existente == -1) {
            return "ERRO_BANCO";
        }

        clienteDAO.cadastrar(novoCliente);

        return "CADASTRO_REALIZADO";
    }

    public static int LoginCliente(
        String email,
        String senha,
        String cpf
    ) {

        String erro = verificacoes_Login.ValidaLogin_Cliente(
            email, senha, cpf
        );

        if (erro != null) {
            return -2;
        }

        cliente clienteLogin = new cliente(
            0, "", senha, email, cpf
        );

        return clienteDAO.AutenticarCliente(clienteLogin);
    }
}
