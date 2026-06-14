package com.compras;

import com.compras.ui.MenuPrincipal;

/**
 * Ponto de entrada da aplicação.
 *
 * Simples assim: cria o menu principal e manda iniciar.
 * Todo o resto é responsabilidade das outras classes.
 */
public class Main {

    public static void main(String[] args) {
        new MenuPrincipal().iniciar();
    }
}
