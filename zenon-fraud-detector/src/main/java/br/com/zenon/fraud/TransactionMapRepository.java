package br.com.zenon.fraud;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionMapRepository {

    private final Map<String, Transaction> transactionByOriginName;

    public TransactionMapRepository(List<Transaction> transactions) {
        this.transactionByOriginName = transactions.stream().collect(Collectors.toMap(transaction -> transaction.oldTC().name(),transaction -> transaction));
    }

    public Optional<Transaction> findByOriginName(String nome){
        return Optional.ofNullable(transactionByOriginName.get(nome));
    }
}
