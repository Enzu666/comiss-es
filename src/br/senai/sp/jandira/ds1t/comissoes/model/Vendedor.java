package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeVendedor;
    double totalVendas;
    double perecentualComissao;
    double valorComissao;

    public void receberDados(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("**CALCULADORA DE COMISSÕES**");
        System.out.println("----------------------------------");
        System.out.print("Nome do vendendor: ");
        nomeVendedor = leitor.nextLine();
        System.out.print("Total de vendas do(a) " + nomeVendedor + ": ");
        totalVendas = leitor.nextDouble();
        calcularComissoes();
    }
    public void calcularComissoes(){

        if(totalVendas < 20000){
            perecentualComissao = 5;

        } else {
            perecentualComissao = 10;
        }
        valorComissao = totalVendas * perecentualComissao / 100;
        System.out.println(valorComissao);
        exibirResultados();
    }

    public void exibirResultados(){
        System.out.println("-----------------------");
        System.out.println("Nome do vendedor: " + nomeVendedor);
        System.out.println("Total de vendas: " + totalVendas);
        System.out.println("Percentual de comissão: " + perecentualComissao + "%");
        System.out.println("Valor da comissão: " + valorComissao);
        System.out.println("------------------------");

    }
}
