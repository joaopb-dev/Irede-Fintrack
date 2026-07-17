package fintrack.exceptions;

import java.util.InputMismatchException;

public class EntradaInvalidaException extends InputMismatchException {
    public EntradaInvalidaException(){
        System.err.println("Erro de entrada inválida! Tente novamente"); // O correto em exceções é usar o err pra indicar que é um erro.
    }
}
