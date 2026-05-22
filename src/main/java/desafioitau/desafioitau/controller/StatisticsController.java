package desafioitau.desafioitau.controller;

import java.util.DoubleSummaryStatistics;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import desafioitau.desafioitau.dto.StatisticsResponse;
import desafioitau.desafioitau.service.TransactionService;

@RestController
@RequestMapping("/estatisticas")
public class StatisticsController {
    private final TransactionService transactionService;

    public StatisticsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistics() {
       DoubleSummaryStatistics statistics = transactionService.getStatistics();
       return ResponseEntity.ok(new StatisticsResponse(statistics));
    }
}
