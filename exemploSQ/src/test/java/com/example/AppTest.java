package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void deveExecutarBuscarUsuarioComErroTratado() {
        App app = new App();

        assertDoesNotThrow(() -> app.buscarUsuario("1"));
    }

    @Test
    void deveExecutarProcessarDados() {
        App app = new App();

        assertDoesNotThrow(app::processarDados);
    }

}