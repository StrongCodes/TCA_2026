package com.spartacus.services;

import com.spartacus.model.Cliente;
import com.spartacus.dao.ClienteDAO;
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

        Cliente novoCliente = new Cliente(
            0, nome, senha, email, cpf
        );

        int existente = ClienteDAO.VerificaClienteExistente(novoCliente);

        if (existente == 1) {
            return "CLIENTE_EXISTENTE";
        }

        if (existente == -1) {
            return "ERRO_BANCO";
        }

        ClienteDAO.cadastrar(novoCliente);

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

        Cliente clienteLogin = new Cliente(
            0, "", senha, email, cpf
        );

        return ClienteDAO.AutenticarCliente(clienteLogin);
    }
}
