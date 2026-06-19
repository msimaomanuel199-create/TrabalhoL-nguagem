package util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Utilitários para formatação de datas no padrão angolano (dd/MM/yyyy).
 */
public class DataUtil {

    private static final DateTimeFormatter FMT_DATA     = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FMT_DATETIME = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static String formatar(LocalDate data) {
        return data == null ? "" : data.format(FMT_DATA);
    }

    public static String formatar(LocalDateTime dt) {
        return dt == null ? "" : dt.format(FMT_DATETIME);
    }

    public static LocalDate parseData(String texto) {
        try { return LocalDate.parse(texto.trim(), FMT_DATA); }
        catch (Exception e) { return null; }
    }

    public static LocalDateTime parseDateTime(String texto) {
        try { return LocalDateTime.parse(texto.trim(), FMT_DATETIME); }
        catch (Exception e) { return null; }
    }

    public static int calcularIdade(LocalDate nascimento) {
        if (nascimento == null) return 0;
        return Period.between(nascimento, LocalDate.now()).getYears();
    }

    /** Formata valor monetário em Kwanzas: 5.000,00 Kz */
    public static String formatarKwanza(double valor) {
        return String.format("%,.2f Kz", valor).replace(",", "X").replace(".", ",").replace("X", ".");
    }
}
