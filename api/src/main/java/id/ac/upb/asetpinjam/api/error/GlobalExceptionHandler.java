package id.ac.upb.asetpinjam.api.error;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
/**
 * Minggu 12-13: satu tempat memetakan exception ke respons HTTP berbentuk KesalahanApi.
 *
 * <p>Pemetaan yang diuji:
 * AsetTidakDitemukanException -> 404; AsetSudahAdaException -> 409;
 * MethodArgumentNotValidException (validasi @Valid) -> 400 dengan "kesalahan" berisi pesan per field;
 * IllegalArgumentException (mis. dari AsetFactory) -> 400.
 *
 * <p>TODO: tambahkan metode @ExceptionHandler untuk masing-masing.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(AsetTidakDitemukanException.class)
@ResponseStatus(HttpStatus.NOT_FOUND)
public KesalahanApi handleAsetTidakDitemukan(AsetTidakDitemukanException e) {
    return new KesalahanApi(
            HttpStatus.NOT_FOUND.value(),
            e.getMessage(),
            Map.of()
    );
        
    }
}
