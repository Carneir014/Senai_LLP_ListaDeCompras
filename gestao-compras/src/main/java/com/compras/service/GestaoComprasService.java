package com.compras.service;

import com.compras.model.ListaCompras;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Cuida de toda a lógica de negócio da aplicação.
 *
 * Aqui ficam as listas criadas (em memória, durante a execução do programa)
 * e os métodos para criar, buscar e listar. A interface com o usuário
 * não precisa saber nada sobre como os dados são guardados — só chama
 * os métodos daqui.
 */
public class GestaoComprasService {

    // Todas as listas criadas durante a sessão ficam aqui
    private final List<ListaCompras> listas = new ArrayList<>();

    // -------------------------------------------------------------------------
    // Criação e busca de listas
    // -------------------------------------------------------------------------

    /**
     * Cria e já registra uma nova lista de compras com o nome informado.
     * Retorna a lista criada para que a tela possa começar a adicionar itens.
     */
    public ListaCompras criarLista(String nome) {
        ListaCompras nova = new ListaCompras(nome);
        listas.add(nova);
        return nova;
    }

    /**
     * Retorna todas as listas existentes (para o usuário escolher uma).
     */
    public List<ListaCompras> listarTodas() {
        return listas;
    }

    /**
     * Busca uma lista pelo nome exato.
     * Retorna Optional vazio se não encontrar.
     */
    public Optional<ListaCompras> buscarPorNome(String nome) {
        return listas.stream()
                     .filter(l -> l.getNome().equalsIgnoreCase(nome))
                     .findFirst();
    }

    /**
     * Busca uma lista pelo número que o usuário digitou na seleção.
     * O número é baseado na posição exibida na tela (começa em 1).
     */
    public Optional<ListaCompras> buscarPorIndice(int indice) {
        if (indice < 1 || indice > listas.size()) {
            return Optional.empty();
        }
        return Optional.of(listas.get(indice - 1));
    }

    /** Diz se existe ao menos uma lista cadastrada. */
    public boolean existemListas() {
        return !listas.isEmpty();
    }
}
