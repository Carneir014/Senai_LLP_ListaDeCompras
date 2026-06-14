package com.compras.ui;

import com.compras.model.Item;
import com.compras.model.ListaCompras;
import com.compras.service.GestaoComprasService;

import java.util.List;

/**
 * Tela de "Fazer Compras".
 *
 * Aqui o usuário pega uma lista já criada e vai passando item por item,
 * informando o preço que encontrou e a quantidade que quer comprar.
 * Se o preço for 0, o item está em falta e é pulado.
 *
 * No final, mostra o total da compra.
 */
public class FazerComprasTela {

    private final Console console;
    private final GestaoComprasService servico;

    public FazerComprasTela(Console console, GestaoComprasService servico) {
        this.console = console;
        this.servico = servico;
    }

    // -------------------------------------------------------------------------
    // Ponto de entrada
    // -------------------------------------------------------------------------

    public void executar() {
        console.quebrarLinha();
        console.titulo("Fazer compras");

        // Verifica se há alguma lista disponível
        if (!servico.existemListas()) {
            console.erro("Nenhuma lista encontrada. Crie uma lista primeiro.");
            return;
        }

        // Usuário escolhe qual lista vai usar
        ListaCompras lista = selecionarLista();
        if (lista == null) return;

        // Avisa se a compra já foi realizada antes
        if (lista.isCompraRealizada()) {
            console.erro("Esta lista já teve a compra realizada.");
            console.info("Dica: use o Relatório para ver os valores.");
            return;
        }

        // Se a lista não tem itens, não tem o que fazer
        if (lista.isEmpty()) {
            console.erro("Esta lista não tem nenhum item cadastrado.");
            return;
        }

        // Inicia o processo de compra
        realizarCompra(lista);
    }

    // -------------------------------------------------------------------------
    // Processo de compra item a item
    // -------------------------------------------------------------------------

    private void realizarCompra(ListaCompras lista) {
        List<Item> itens = lista.getItens();
        int total = itens.size();

        console.quebrarLinha();
        console.titulo("Fazer compras [" + lista.getNome() + "]");

        for (int i = 0; i < total; i++) {
            Item item = itens.get(i);
            int posicao = i + 1;

            console.quebrarLinha();

            // Indicador de progresso: (1/5) Produto Arroz Cristal 5 KG
            console.info(String.format("(%d/%d) Produto: %s | %s %s",
                posicao,
                total,
                item.getDescricao(),
                console.formatarQuantidade(item.getQuantidadePlanejada()),
                item.getUnidade()
            ));

            // Quantidade com o valor planejado como padrão
            double quantidade = console.lerDecimalComPadrao(
                "Quantidade [" + console.formatarQuantidade(item.getQuantidadePlanejada()) + " " + item.getUnidade() + "]",
                item.getQuantidadePlanejada()
            );

            // Preço: se informar 0, o item está em falta
            double preco = console.lerDecimal("Preço (0 = em falta)");

            if (preco == 0) {
                item.marcarEmFalta();
                console.info("Item marcado como em falta. Pulando...");
            } else {
                item.registrarCompra(preco, quantidade);
                double totalItem = item.calcularTotal();
                console.info("Total do item: " + console.formatarMoeda(totalItem));
            }
        }

        // Finaliza e exibe o total geral
        lista.finalizarCompra();
        console.quebrarLinha();
        console.titulo("Total");
        console.info("Total da compra: " + console.formatarMoeda(lista.calcularTotalGeral()));
    }

    // -------------------------------------------------------------------------
    // Seleção de lista
    // -------------------------------------------------------------------------

    private ListaCompras selecionarLista() {
        List<ListaCompras> listas = servico.listarTodas();

        console.info("Listas disponíveis:");
        for (int i = 0; i < listas.size(); i++) {
            ListaCompras l = listas.get(i);
            String status = l.isCompraRealizada() ? " [compra feita]" : "";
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
