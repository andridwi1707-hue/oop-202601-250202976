package id.ac.upb.asetpinjam.api.error;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import java.util.HashMap;
import org.springframework.web.bind.MethodArgumentNotValidException;
import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;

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
 
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public KesalahanApi validasi(MethodArgumentNotValidException ex) {

        Map<String, String> error = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(e ->
                error.put(e.getField(), e.getDefaultMessage()));

        return new KesalahanApi(
                400,
                "Validasi gagal",
                error
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public KesalahanApi illegal(IllegalArgumentException ex) {

        return new KesalahanApi(
                400,
                ex.getMessage(),
                Map.of()
        );
    }

    @ExceptionHandler(AsetTidakDitemukanException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public KesalahanApi tidakAda(AsetTidakDitemukanException ex) {

        return new KesalahanApi(
                404,
                ex.getMessage(),
                Map.of()
        );
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public KesalahanApi sudahAda(AsetSudahAdaException ex) {

        return new KesalahanApi(
                409,
                ex.getMessage(),
                Map.of()
        );
    }
}
