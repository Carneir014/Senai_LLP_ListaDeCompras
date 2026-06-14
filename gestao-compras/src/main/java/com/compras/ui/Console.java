package com.compras.ui;

import java.util.Scanner;

/**
 * Centraliza tudo que tem a ver com a aparência no terminal.
 *
 * Separar isso aqui evita que as telas fiquem cheias de System.out.println
 * espalhados. Se quiser mudar o visual depois, você muda só aqui.
 */
public class Console {

    private final Scanner scanner;

    public Console() {
        // Um único Scanner compartilhado por toda a aplicação
        this.scanner = new Scanner(System.in);
    }

    // -------------------------------------------------------------------------
    // Leitura de entrada do usuário
    // -------------------------------------------------------------------------

    /**
     * Lê uma linha do usuário. Retorna string vazia se ele só apertar Enter.
     */
    public String lerLinha(String rotulo) {
        System.out.print(">> " + rotulo + ": ");
        return scanner.nextLine().trim();
    }

    /**
     * Lê uma linha com um valor padrão sugerido entre colchetes.
     * Se o usuário apertar Enter sem digitar nada, retorna o valor padrão.
     *
     * Ex: >> Nome da lista [lista_20260510]:
     */
    public String lerComPadrao(String rotulo, String valorPadrao) {
        System.out.print(">> " + rotulo + " [" + valorPadrao + "]: ");
        String entrada = scanner.nextLine().trim();
        return entrada.isEmpty() ? valorPadrao : entrada;
    }

    /**
     * Lê um número decimal. Se o usuário digitar algo inválido, avisa e pede de novo.
     */
    public double lerDecimal(String rotulo) {
        while (true) {
            String entrada = lerLinha(rotulo);
            try {
                return Double.parseDouble(entrada.replace(",", "."));
            } catch (NumberFormatException e) {
                erro("Valor inválido. Digite um número (ex: 29.55 ou 29,55).");
            }
        }
    }

    /**
     * Lê um número decimal com valor padrão sugerido.
     */
    public double lerDecimalComPadrao(String rotulo, double valorPadrao) {
        String padrao = formatarQuantidade(valorPadrao);
        while (true) {
            String entrada = lerComPadrao(rotulo, padrao);
            if (entrada.equals(padrao)) return valorPadrao;
            try {
                return Double.parseDouble(entrada.replace(",", "."));
            } catch (NumberFormatException e) {
                erro("Valor inválido. Digite um número.");
            }
        }
    }

    /**
     * Lê um número inteiro. Se inválido, avisa e pede de novo.
     */
    public int lerInteiro(String rotulo) {
        while (true) {
            String entrada = lerLinha(rotulo);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                erro("Digite apenas números inteiros.");
            }
        }
    }

    // -------------------------------------------------------------------------
    // Impressão de seções e separadores
    // -------------------------------------------------------------------------

    /** Cabeçalho da aplicação (aparece só uma vez, na abertura). */
    public void cabecalho() {
        System.out.println();
        System.out.println(".-------------------.");
        System.out.println("| Gestão de compras |");
        System.out.println("'-------------------'");
    }

    /** Linha separadora simples. */
    public void separador() {
        System.out.println(">> -----------------------------------");
    }

    /** Título de uma seção dentro do programa. */
    public void titulo(String texto) {
        System.out.println(">> ---" + texto + "---");
    }

    /** Mensagem de sucesso (positiva). */
    public void sucesso(String mensagem) {
        System.out.println(">> " + mensagem);
    }

    /** Mensagem de erro ou aviso. */
    public void erro(String mensagem) {
        System.out.println("!! " + mensagem);
    }

    /** Imprime uma linha informativa comum. */
    public void info(String mensagem) {
        System.out.println(">> " + mensagem);
    }

    /** Linha em branco para respirar o visual. */
    public void quebrarLinha() {
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Formatação de valores
    // -------------------------------------------------------------------------

    /**
     * Formata um valor em reais para exibição.
     * Ex: 240.79 → "R$ 240,79"
     */
    public String formatarMoeda(double valor) {
        return String.format("R$ %.2f", valor).replace(".", ",");
    }

    /**
     * Formata uma quantidade removendo o ".0" quando for número inteiro.
     * Ex: 5.0 → "5" / 1.5 → "1.5"
     */
    public String formatarQuantidade(double qtd) {
        return (qtd == Math.floor(qtd)) ? String.valueOf((int) qtd) : String.valueOf(qtd);
    }
}
