package pl.pjatk.jaz_34784_nbp.exception;

import lombok.Getter;
import org.springframework.http.HttpStatusCode;

@Getter
public class NbpApiException extends RuntimeException {

    private final HttpStatusCode statusCode;
    private final String responseBody;

    public NbpApiException(HttpStatusCode statusCode, String responseBody) {
        super("NBP API error: " + statusCode + " - " + responseBody);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

}