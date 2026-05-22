package desafioitau.desafioitau.dto;

import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
    
    @NotNull
    
    @JsonProperty("valor")
    private Double valor;
    
    @NotNull
    @JsonProperty("dataHora")
    private OffsetDateTime dataHora;

    public TransactionRequest() {
    }

    public TransactionRequest(Double valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
