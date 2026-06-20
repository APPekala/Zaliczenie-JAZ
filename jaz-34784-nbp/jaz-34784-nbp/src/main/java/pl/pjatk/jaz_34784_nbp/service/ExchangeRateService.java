package pl.pjatk.jaz_34784_nbp.service;

import pl.pjatk.jaz_34784_nbp.model.ExchangeRateQuery;
import pl.pjatk.jaz_34784_nbp.model.ExchangeRateResponse;
import pl.pjatk.jaz_34784_nbp.model.NbpRateResponse;
import pl.pjatk.jaz_34784_nbp.model.Rate;
import pl.pjatk.jaz_34784_nbp.repository.ExchangeRateQueryRepository;
import pl.pjatk.jaz_34784_nbp.exception.NbpApiException;
import pl.pjatk.jaz_34784_nbp.exception.NoDataException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExchangeRateService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ExchangeRateQueryRepository repository;

    public ExchangeRateResponse getAverageExchangeRate(String currency, LocalDate from, LocalDate to) {
        if (from.isAfter(to)) {
            throw new IllegalArgumentException("'from' date must be before or equal 'to' date");
        }
        if (currency == null || currency.length() != 3) {
            throw new IllegalArgumentException("Currency code must be a 3-letter ISO code");
        }

        String url = String.format(
                "http://api.nbp.pl/api/exchangerates/rates/A/%s/%s/%s/?format=json",
                currency.toUpperCase(), from, to
        );

        NbpRateResponse nbpResponse;
        try {
            ResponseEntity<NbpRateResponse> response =
                    restTemplate.exchange(url, HttpMethod.GET, null, NbpRateResponse.class);
            nbpResponse = response.getBody();
        } catch (HttpStatusCodeException e) {
            throw new NbpApiException(e.getStatusCode(), e.getResponseBodyAsString());
        }

        if (nbpResponse == null || nbpResponse.getRates() == null || nbpResponse.getRates().isEmpty()) {
            throw new NoDataException("No exchange rate data for given currency and date range");
        }

        List<Rate> rates = nbpResponse.getRates();
        BigDecimal sum = rates.stream()
                .map(Rate::getMid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal average = sum.divide(BigDecimal.valueOf(rates.size()), 4, RoundingMode.HALF_UP);

        ExchangeRateQuery query = new ExchangeRateQuery();
        query.setCurrency(currency.toUpperCase());
        query.setStartDate(from);
        query.setEndDate(to);
        query.setAverageRate(average);
        query.setQueryDateTime(LocalDateTime.now());
        repository.save(query);

        return new ExchangeRateResponse(
                currency.toUpperCase(),
                from,
                to,
                average,
                query.getQueryDateTime()
        );
    }

}