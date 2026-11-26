
package com.spartacus.validators;

public class verificacoes_Cadastro {

    public static String ValidaCadastro_Cliente(
        String nome_cliente,
        String senha_cliente,
        String email_cliente,
        String cpf_cliente
    ) {

        String EMAIL_regex =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$";

        String CPF_regex = "^[0-9]{11}$";

        if (nome_cliente == null ||
            nome_cliente.isBlank() ||
            nome_cliente.length() > 150) {

            return "NOME_INVALIDO";
        }

        if (senha_cliente == null || senha_cliente.isBlank()) {
            return "SENHA_INVALIDA";
        }

        if (email_cliente == null || email_cliente.isBlank()) {
            return "EMAIL_VAZIO";
        }

        if (!email_cliente.matches(EMAIL_regex)) {
            return "EMAIL_INVALIDO";
        }

        if (cpf_cliente == null || cpf_cliente.isBlank()) {
            return "CPF_VAZIO";
        }

        if (!cpf_cliente.matches(CPF_regex)) {
            return "CPF_INVALIDO";
        }

        return null;
    }
}
