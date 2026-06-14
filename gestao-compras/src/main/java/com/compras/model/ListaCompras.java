package com.compras.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma lista de compras completa.
 *
 * Uma lista tem um nome (ex: "lista_20260510"), guarda todos os seus itens
 * e sabe se a compra já foi realizada ou não.
 */
public class ListaCompras {

    private String nome;
    private List<Item> itens;
    private boolean compraRealizada;

    // -------------------------------------------------------------------------
    // Construtor
    // -------------------------------------------------------------------------

    public ListaCompras(String nome) {
        this.nome            = nome;
        this.itens           = new ArrayList<>();
        this.compraRealizada = false;
    }

    // -------------------------------------------------------------------------
    // Métodos de negócio
    // -------------------------------------------------------------------------

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    /**
     * Calcula o total geral da compra somando o total de cada item.
     * Itens em falta (preço 0) não entram na soma.
     */
    public double calcularTotalGeral() {
        return itens.stream()
                    .mapToDouble(Item::calcularTotal)
                    .sum();
    }

    /**
     * Calcula a quantidade total de itens comprados
     * (soma das quantidades de todos os itens não em falta).
     */
    public double calcularQuantidadeTotal() {
        return itens.stream()
                    .filter(i -> !i.isEmFalta())
                    .mapToDouble(Item::getQuantidadeComprada)
                    .sum();
    }

    /** Marca que a compra foi finalizada para esta lista. */
    public void finalizarCompra() {
        this.compraRealizada = true;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public String getNome()              { return nome; }
    public List<Item> getItens()         { return itens; }
    public boolean isCompraRealizada()   { return compraRealizada; }
    public boolean isEmpty()             { return itens.isEmpty(); }
}
