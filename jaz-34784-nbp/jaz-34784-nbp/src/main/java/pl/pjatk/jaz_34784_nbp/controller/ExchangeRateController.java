package pl.pjatk.jaz_34784_nbp.controller;

import pl.pjatk.jaz_34784_nbp.model.ExchangeRateResponse;
import pl.pjatk.jaz_34784_nbp.service.ExchangeRateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExchangeRateController {

    private final ExchangeRateService exchangeRateService;

    @Operation(summary = "Pobierz średni kurs waluty z zadanego przedziału dat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Średni kurs obliczony"),
            @ApiResponse(responseCode = "400", description = "Błędne parametry wejściowe"),
            @ApiResponse(responseCode = "404", description = "Brak danych dla podanych kryteriów"),
            @ApiResponse(responseCode = "500", description = "Błąd wewnętrzny lub problem z API NBP")
    })
    @GetMapping("/exchange-rate")
    public ResponseEntity<ExchangeRateResponse> getExchangeRate(
            @Parameter(description = "Kod waluty (np. EUR, USD)", example = "EUR")
            @RequestParam String currency,

            @Parameter(description = "Data początkowa (yyyy-MM-dd)", example = "2023-01-01")
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate from,

            @Parameter(description = "Data końcowa (yyyy-MM-dd)", example = "2023-01-10")
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate to) {

        ExchangeRateResponse response = exchangeRateService.getAverageExchangeRate(currency, from, to);
        return ResponseEntity.ok(response);
    }

}