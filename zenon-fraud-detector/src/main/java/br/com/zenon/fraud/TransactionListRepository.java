package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;

public class TransactionListRepository {
    private final List<Transaction> lista;

    public TransactionListRepository(List<Transaction> lista){
        this.lista = lista;
    }

    public Optional<Transaction> getTransactionByName(String nome){
        return lista.stream().filter(transaction -> transaction.oldTC().name().equals(nome)).findFirst();
    }
}
