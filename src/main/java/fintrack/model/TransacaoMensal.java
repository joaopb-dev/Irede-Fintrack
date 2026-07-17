package fintrack.model;

import fintrack.exceptions.EntradaInvalidaException;

import java.time.LocalDate;

public class TransacaoMensal extends Transacao{

    public TransacaoMensal(String descricao, double valor, boolean ehReceita, LocalDate data) {
        super(descricao, valor, ehReceita, data);
        // A transação mensal não permite dias além do 28 por conta que nem todos os meses são 30 ou 31.
        if(data.getDayOfMonth() > 28) throw new EntradaInvalidaException();
    }

    public LocalDate proxTransacao(){
        int hoje = LocalDate.now().getDayOfMonth();

        if(this.getData().getDayOfMonth() <= hoje){
            return LocalDate.now().plusMonths(1).withDayOfMonth(getData().getDayOfMonth());
        } else{
            return LocalDate.now().withDayOfMonth(getData().getDayOfMonth());
        }
    }
}
