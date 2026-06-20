package pl.pjatk.jaz_34784_nbp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExchangeRateResponse {
    private String currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal averageRate;
    private LocalDateTime queryDateTime;
}