package desafioitau.desafioitau.service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.springframework.stereotype.Service;
import desafioitau.desafioitau.model.Transaction;

@Service
public class TransactionService {
    ConcurrentLinkedQueue<Transaction> transactions = new ConcurrentLinkedQueue<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void clearTransactions() {
        transactions.clear();
    }

    public DoubleSummaryStatistics getStatistics() {
       OffsetDateTime now = java.time.OffsetDateTime.now();
       DoubleSummaryStatistics statistics = new DoubleSummaryStatistics();
        return transactions.stream()
            //.filter(t -> t.getDataHora().isAfter(now.minusSeconds(60)))
            .mapToDouble(Transaction::getValor)
            .summaryStatistics();
    }
}
