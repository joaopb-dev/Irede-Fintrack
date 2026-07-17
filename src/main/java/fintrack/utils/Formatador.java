package fintrack.utils;

import fintrack.exceptions.EntradaInvalidaException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;

public class Formatador {


    public static LocalDate formatarData(String data) throws EntradaInvalidaException{
        // Formata a data em dia, mês e ano com quatro digitos.
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try{
            return LocalDate.parse(data, formatador);}
        catch (DateTimeParseException ex){
            throw new EntradaInvalidaException();
        }
    }

    // Também aproveitamos pra formatar a entrada booleana pra S/N.
    public static boolean formatarBool(String valor) throws EntradaInvalidaException {
        switch (valor){
            case "S", "s": return true;
            case "N", "n": return false;
            default:
                throw new EntradaInvalidaException();
        }
    }


}
