package pl.pjatk.jaz_34784_nbp.model;

import lombok.Data;

import java.util.List;

@Data
public class NbpRateResponse {
    private String table;
    private String currency;
    private String code;
    private List<Rate> rates;
}