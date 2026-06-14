package com.compras.ui;

import com.compras.model.Item;
import com.compras.model.ListaCompras;
import com.compras.service.GestaoComprasService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * Tela responsável por criar uma nova lista de compras.
 *
 * Ela conversa com o usuário para:
 *   1) Pedir o nome da lista (ou aceitar o nome padrão com Enter)
 *   2) Adicionar itens um a um (até o usuário deixar a descrição em branco)
 *   3) Salvar a lista no serviço
 */
public class NovaListaTela {

    private final Console console;
    private final GestaoComprasService servico;

    // Unidades válidas para escolha
    private static final List<String> UNIDADES_VALIDAS = Arrays.asList("UN", "KG", "LT", "CX");

    public NovaListaTela(Console console, GestaoComprasService servico) {
        this.console = console;
        this.servico = servico;
    }

    // -------------------------------------------------------------------------
    // Ponto de entrada
    // -------------------------------------------------------------------------

    public void executar() {
        console.quebrarLinha();
        console.titulo("Nova lista");

        // Passo 1: nome da lista
        String nomePadrao = gerarNomePadrao();
        String nome = console.lerComPadrao("Nova lista, informe o nome", nomePadrao);

        ListaCompras lista = servico.criarLista(nome);

        // Passo 2: adicionar itens em loop
        adicionarItens(lista);

        // Passo 3: confirmar salvamento
        if (lista.isEmpty()) {
            console.erro("Nenhum item informado. A lista foi criada, mas está vazia.");
        } else {
            console.titulo("Lista salva! (" + lista.getItens().size() + " item(s))");
        }
    }

    // -------------------------------------------------------------------------
    // Loop de adição de itens
    // -------------------------------------------------------------------------

    private void adicionarItens(ListaCompras lista) {
        while (true) {
            console.quebrarLinha();
            console.titulo("Informe o item");

            // Se a descrição ficar em branco, o usuário terminou
            String descricao = console.lerLinha("Descrição");
            if (descricao.isEmpty()) {
                break;
            }

            String unidade    = lerUnidade();
            double quantidade = console.lerDecimal("Quantidade");

            lista.adicionarItem(new Item(descricao, unidade, quantidade));
        }
    }

    // -------------------------------------------------------------------------
    // Leitura de unidade (com validação)
    // -------------------------------------------------------------------------

    private String lerUnidade() {
        while (true) {
            String entrada = console.lerLinha("Unidade (UN, KG, LT, CX)").toUpperCase();
            if (UNIDADES_VALIDAS.contains(entrada)) {
                return entrada;
            }
            console.erro("Unidade inválida. Use: UN, KG, LT ou CX.");
        }
    }

    // -------------------------------------------------------------------------
    // Geração do nome padrão com a data atual
    // -------------------------------------------------------------------------

    private String gerarNomePadrao() {
        String dataHoje = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return "lista_" + dataHoje;
    }
}
