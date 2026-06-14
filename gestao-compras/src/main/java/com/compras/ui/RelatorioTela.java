package com.compras.ui;

import com.compras.model.Item;
import com.compras.model.ListaCompras;
import com.compras.service.GestaoComprasService;

import java.util.List;

/**
 * Tela de Relatório.
 *
 * Mostra o detalhamento completo de uma compra já realizada:
 * cada item com quantidade, unidade, preço unitário e o total geral.
 */
public class RelatorioTela {

    private final Console console;
    private final GestaoComprasService servico;

    public RelatorioTela(Console console, GestaoComprasService servico) {
        this.console = console;
        this.servico = servico;
    }

    // -------------------------------------------------------------------------
    // Ponto de entrada
    // -------------------------------------------------------------------------

    public void executar() {
        console.quebrarLinha();
        console.titulo("Relatório");

        if (!servico.existemListas()) {
            console.erro("Nenhuma lista encontrada. Crie uma lista primeiro.");
            return;
        }

        ListaCompras lista = selecionarLista();
        if (lista == null) return;

        // Só faz sentido mostrar relatório se a compra foi realizada
        if (!lista.isCompraRealizada()) {
            console.erro("A compra desta lista ainda não foi realizada.");
            console.info("Dica: use a opção 'Fazer compras' primeiro.");
            return;
        }

        imprimirRelatorio(lista);
    }

    // -------------------------------------------------------------------------
    // Impressão do relatório
    // -------------------------------------------------------------------------

    private void imprimirRelatorio(ListaCompras lista) {
        List<Item> itens = lista.getItens();

        console.quebrarLinha();
        console.titulo("Relatório [" + lista.getNome() + "]");
        console.info("Item, Descrição, Qtd, UN, Preço");
        console.separador();

        int numero = 1;
        for (Item item : itens) {
            if (item.isEmFalta()) {
                // Itens em falta aparecem com indicação clara
                console.info(String.format("%d, %s, -, %s, (em falta)",
                    numero,
                    item.getDescricao(),
                    item.getUnidade()
                ));
            } else {
                console.info(String.format("%d, %s, %s, %s, %s",
                    numero,
                    item.getDescricao(),
                    console.formatarQuantidade(item.getQuantidadeComprada()),
                    item.getUnidade(),
                    console.formatarMoeda(item.getPrecoUnitario())
                ));
            }
            numero++;
        }

        // Linha de totais (posição 0 conforme o exemplo do enunciado)
        console.separador();
        console.info(String.format("0, TOTAL, %s, UN, %s",
            console.formatarQuantidade(lista.calcularQuantidadeTotal()),
            console.formatarMoeda(lista.calcularTotalGeral())
        ));
    }

    // -------------------------------------------------------------------------
    // Seleção de lista
    // -------------------------------------------------------------------------

    private ListaCompras selecionarLista() {
        List<ListaCompras> listas = servico.listarTodas();

        console.info("Listas disponíveis:");
        for (int i = 0; i < listas.size(); i++) {
            ListaCompras l = listas.get(i);
            String status = l.isCompraRealizada() ? " [compra feita]" : " [pendente]";
            console.info((i + 1) + ". " + l.getNome() + status);
        }

        console.quebrarLinha();
        int escolha = console.lerInteiro("Número da lista");

        return servico.buscarPorIndice(escolha).orElseGet(() -> {
            console.erro("Número inválido.");
            return null;
        });
    }
}
