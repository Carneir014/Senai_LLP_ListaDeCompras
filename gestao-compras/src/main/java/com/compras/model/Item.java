package com.compras.model;

public class Item {

    // --- O que foi planejado ---

    private String descricao;
    private String unidade;       // KG, UN, LT, CX
    private double quantidadePlanejada;

    // --- O que aconteceu na hora da compra ---

    private double precoUnitario;       // 0 = item estava em falta
    private double quantidadeComprada;
    private boolean comprado;           // true quando o preço foi informado

    // -------------------------------------------------------------------------
    // Construtores
    // -------------------------------------------------------------------------

    public Item(String descricao, String unidade, double quantidadePlanejada) {
        this.descricao            = descricao;
        this.unidade              = unidade;
        this.quantidadePlanejada  = quantidadePlanejada;
        this.quantidadeComprada   = quantidadePlanejada; // começa igual ao planejado
        this.precoUnitario        = 0;
        this.comprado             = false;
    }

    // -------------------------------------------------------------------------
    // Métodos de negócio
    // -------------------------------------------------------------------------

    /**
     * Calcula o total do item (preço × quantidade comprada).
     * Retorna 0 se o item estava em falta.
     */
    public double calcularTotal() {
        return precoUnitario * quantidadeComprada;
    }

    /** Marca o item como comprado com o preço e quantidade informados. */
    public void registrarCompra(double preco, double quantidade) {
        this.precoUnitario      = preco;
        this.quantidadeComprada = quantidade;
        this.comprado           = true;
    }

    /** Marca o item como em falta (preço = 0, pula na hora da compra). */
    public void marcarEmFalta() {
        this.precoUnitario      = 0;
        this.quantidadeComprada = 0;
        this.comprado           = true;
    }

    // -------------------------------------------------------------------------
    // Getters e Setters
    // -------------------------------------------------------------------------

    public String getDescricao()                     { return descricao; }
    public String getUnidade()                       { return unidade; }
    public double getQuantidadePlanejada()           { return quantidadePlanejada; }
    public double getPrecoUnitario()                 { return precoUnitario; }
    public double getQuantidadeComprada()            { return quantidadeComprada; }
    public boolean isComprado()                      { return comprado; }
    public boolean isEmFalta()                       { return comprado && precoUnitario == 0; }
}
