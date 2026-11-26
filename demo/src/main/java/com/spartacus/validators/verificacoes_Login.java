
package com.spartacus.validators;

public class verificacoes_Login {

    public static String ValidaLogin_Cliente(
        String email_cliente,
        String senha_cliente,
        String cpf_cliente
    ) {

        if (senha_cliente == null || senha_cliente.isBlank()) {
            return "SENHA_INVALIDA";
        }

        if ((email_cliente == null || email_cliente.isBlank()) &&
            (cpf_cliente == null || cpf_cliente.isBlank())) {
            return "IDENTIFICADOR_VAZIO";
        }

        if (email_cliente != null && !email_cliente.isBlank()) {

            String EMAIL_regex =
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$";

            if (!email_cliente.matches(EMAIL_regex)) {
                return "EMAIL_INVALIDO";
            }
        }

        if (cpf_cliente != null && !cpf_cliente.isBlank()) {

            if (!cpf_cliente.matches("^[0-9]{11}$")) {
                return "CPF_INVALIDO";
            }
        }

        return null;
    }
}
