package com.spartacus;

import io.javalin.Javalin;

public class App {

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {

            config.staticFiles.add("/public");

            Rotas.configurar(config);

        }).start(8080);

        System.out.println(
            "SPARTACUS iniciado em http://localhost:8080"
        );
    }
}