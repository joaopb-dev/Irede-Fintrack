package fintrack.controller;

import fintrack.exceptions.EntradaInvalidaException;
import fintrack.model.Transacao;
import fintrack.model.TransacaoMensal;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class FinTracker {
    private ArrayList<Transacao> transacoes;

    public FinTracker(){
        transacoes = new ArrayList<>(); // Como o FinTracker vai lidar com transações o arraylist já é criado com ele.
    }

    public void adicionarTransacao(String descricao, double valor, boolean ehReceita, LocalDate data, boolean recorrente){
        // O objeto já é adicionado diretamente no array dessa forma, não precisa passar por uma variável.
        if(recorrente){
            try{
                transacoes.add(new TransacaoMensal(descricao, valor, ehReceita, data));
            }catch (EntradaInvalidaException ex){
                return;
            }

        } else {
            transacoes.add(new Transacao(descricao, valor, ehReceita, data));
        }
    }

    public ArrayList<String> listarTransacoes(){
        ArrayList<String> desc = new ArrayList<>();
        int cont = 1; // Contador para organizar as transações por posição.
        String tipo;
        for(Transacao tr : transacoes){
            tipo = tr.isEhReceita() ? "Receita" : "Despesa";
            if(tr instanceof TransacaoMensal) {
                desc.add("#" + cont + ": " + tr.getDescricao() + " | Valor: R$ " + tr.getValor() + " | Tipo: " + tipo
                        + " | Data: " + tr.getData() + " | Próxima Transação: "
                        + ((TransacaoMensal) tr).proxTransacao() + " |");
            }
            else{
                desc.add("#" + cont + ": " + tr.getDescricao() + " | Valor: R$ " + tr.getValor() + " | Tipo: " + tipo
                        + " | Data: " + tr.getData() + " |");
            }
            cont++;
        }
        return desc;
    }

    public void removerTransacao(int pos){
        // O computador conta a partir do 0, porém a lista começa a partir do 1, por isso subtraímos 1 aqui.
        transacoes.remove(pos - 1);
    }

    public double calcularSaldoTotal(){
        double soma = 0;
        double diferenca = 0;
        for(Transacao tr : transacoes){
            if(tr instanceof TransacaoMensal){
                // ChronoUnit serve pra obter os meses que se passaram entre a data da criacao da transacao e a atual.
                // O Math.max evita que transações no futuro tragam numeros negativos pra conta e o +1 é pra contar
                // uma fatura do momento de criação, igual ocorre com os outros.
                // O IF verifica se estamos num intervalo menor que um mês completo pra não haver cobrança ou pagamento
                // indevido.
                long meses = 0;
                if(!tr.getData().isAfter(LocalDate.now())){
                    meses = Math.max(0, ChronoUnit.MONTHS.between(tr.getData(), LocalDate.now()) + 1);}
                if(tr.isEhReceita()){
                    soma += meses * tr.getValor();
                } else{
                    diferenca += meses * tr.getValor();
                }
            }
            else{
                if(tr.isEhReceita()){
                    soma += tr.getValor();
                } else {
                    diferenca += tr.getValor();
                }
            }

        }
            return soma - diferenca;
    }
}