package com.compras.ui;

import com.compras.service.GestaoComprasService;

public class MenuPrincipal {

    private final Console console;
    private final GestaoComprasService servico;

    private final NovaListaTela novaListaTela;
    private final FazerComprasTela fazerComprasTela;
    private final RelatorioTela relatorioTela;

    public MenuPrincipal() {
        this.console = new Console();
        this.servico = new GestaoComprasService();

        // As telas recebem as dependências pelo construtor (injeção simples)
        this.novaListaTela = new NovaListaTela(console, servico);
        this.fazerComprasTela = new FazerComprasTela(console, servico);
        this.relatorioTela = new RelatorioTela(console, servico);
    }

    // -------------------------------------------------------------------------
    // Loop principal
    // -------------------------------------------------------------------------

    public void iniciar() {
        console.cabecalho();

        while (true) {
            exibirOpcoes();
            int opcao = console.lerInteiro("Opção");

            switch (opcao) {
                case 1:
                    novaListaTela.executar();
                    break;
                case 2:
                    fazerComprasTela.executar();
                    break;
                case 3:
                    relatorioTela.executar();
                    break;
                case 0:
                    console.quebrarLinha();
                    console.info("Até logo!");
                    return;
                default:
                    console.erro("Opção inválida. Escolha entre 0 e 3.");
            }
        }
    }

    private void exibirOpcoes() {
        console.quebrarLinha();
        console.info("Selecione a opção:");
        console.info("  1. Nova lista");
        console.info("  2. Fazer compras");
        console.info("  3. Relatório");
        console.info("  0. Sair");
    }
}
