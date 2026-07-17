package fintrack.app;

/*
Projeto 2: Finanças Pessoais (Versão Console)
Nome do Projeto: FinTrack
Feito por: João Pedro Batista Barbosa
Data: 17-07-2026
Curso: Java - Irede IFCE
*/

import fintrack.controller.FinTracker;
import fintrack.exceptions.EntradaInvalidaException;
import fintrack.utils.Formatador;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FinTracker ft = new FinTracker();
        int resposta = 0;

        do{
            System.out.println("===== FINTRACK - SEU CONTROLE FINANCEIRO =====");
            System.out.println("1 - Adicionar nova transação");
            System.out.println("2 - Listar transações");
            System.out.println("3 - Mostrar saldo atual");
            System.out.println("4 - Remover transação");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: "); // Sem o Line Break o número digitado fica ao lado desse texto.
            try { // Caso o usuário digite um caractere que não seja um inteiro a exceção será tratada aqui.
                resposta = sc.nextInt();
            }
            catch (InputMismatchException ex){
                try{
                    throw new EntradaInvalidaException();
                } catch (EntradaInvalidaException ex2){
                    resposta = 0;
                    sc.next(); // Limpa o buffer do Scanner.
                }

            }

            switch (resposta){
                case 1:
                    boolean recorrente;
                    String transacao;
                    double valor;
                    boolean ehReceita;
                    LocalDate data;

                    System.out.println("========= ADICIONAR NOVA TRANSAÇÃO ==========");
                    System.out.print("A transação é recorrente? [S/N]: ");
                    try {
                        recorrente = Formatador.formatarBool(sc.next());
                    }
                    catch (EntradaInvalidaException ex){
                        System.lineSeparator();
                        sc.next();
                        break;
                    }

                    sc.nextLine(); // Limpeza do buffer pra leitura da String.

                    System.out.print("Digite um nome ou descrição para esta transação: ");
                    try {
                        transacao = sc.nextLine();
                    }
                    catch (InputMismatchException ex){
                        try{
                            throw new EntradaInvalidaException();
                        } catch (EntradaInvalidaException ex2){
                            System.lineSeparator(); // Dá uma quebra de linha pra não bugar o menu principal.
                            sc.next();
                            break;
                        }
                    }

                    System.out.print("Digite o valor: ");
                    try {
                        valor = sc.nextDouble();
                    }
                    catch (InputMismatchException ex){
                        try{
                            throw new EntradaInvalidaException();
                        } catch (EntradaInvalidaException ex2){
                            System.lineSeparator();
                            sc.next();
                            break;
                        }
                    }

                    System.out.print("É uma receita? [S/N]: ");
                    try {
                        ehReceita = Formatador.formatarBool(sc.next());
                    }
                    catch (EntradaInvalidaException ex){
                        System.lineSeparator();
                        sc.next();
                        break;
                    }

                    if(recorrente){
                        System.out.println("Digite a data, ex: 16-07-2026:");
                        System.out.print("OBS: Pra transação recorrente a data máxima permitida é dia 28. ");
                    } else{
                        System.out.print("Digite a data, ex: 16-07-2026: ");
                    }

                    try {
                        data = Formatador.formatarData(sc.next());
                    }
                    catch (EntradaInvalidaException ex){
                        System.lineSeparator();
                        sc.next();
                        break;
                    }

                    ft.adicionarTransacao(transacao, valor, ehReceita, data, recorrente);
                        break;
                case 2:
                    System.out.println("============ LISTA DE TRANSAÇÕES ============");
                    for(String lista : ft.listarTransacoes()){
                        System.out.println(lista);
                }
                    break;
                case 3:
                    // Entendi que "saldo" seria o somatório de todos os valores e assim o fiz.
                    // O sistema diferencia Receita de Despesa, Saldo = (Σreceita - Σdespesa).
                    System.out.println("============ MOSTRAR SALDO ATUAL ============");
                    System.out.println("Saldo atual: " + ft.calcularSaldoTotal());
                    break;
                case 4:
                    System.out.println("============= REMOVER TRANSAÇÃO =============");
                    System.out.print("Digite o número da transação a ser removida: ");
                    int pos;
                    try{
                        pos = sc.nextInt();
                        ft.removerTransacao(pos);
                    }catch (InputMismatchException ex){
                        try {
                            throw new EntradaInvalidaException();
                        } catch (EntradaInvalidaException ex2){
                            sc.next();
                            break;
                        }
                    }catch (IndexOutOfBoundsException ex){
                        try {
                            throw new EntradaInvalidaException();
                        } catch (EntradaInvalidaException ex2){
                            break;
                        }
                    }
                    System.out.println("Transação #" + pos + " removida com sucesso!");
                    break;
                case 5:
                    System.out.println("Obrigado por usar o FinTrack!");
                    System.out.println("V1.0 por João Pedro Batista Barbosa para o curso de Java Irede IFCE!");
                    System.out.print("17-07-2026");
                    break;
            }
        }while(resposta != 5);

        sc.close();
    }
}