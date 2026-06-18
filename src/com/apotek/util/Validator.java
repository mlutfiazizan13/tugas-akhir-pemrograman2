package com.apotek.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Kumpulan validasi input yang dipakai bersama oleh form login dan form CRUD.
 * Semua method bersifat statis (utility class).
 */
public final class Validator {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private Validator() {
    }

    /** @return true bila teks tidak null dan tidak kosong (setelah di-trim). */
    public static boolean notEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /** @return true bila teks merupakan bilangan bulat. */
    public static boolean isInteger(String text) {
        if (!notEmpty(text)) {
            return false;
        }
        try {
            Integer.parseInt(text.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /** @return true bila teks merupakan bilangan desimal/uang yang valid. */
    public static boolean isDecimal(String text) {
        if (!notEmpty(text)) {
            return false;
        }
        try {
            Double.parseDouble(text.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /** @return true bila bilangan bulat dan bernilai >= 0. */
    public static boolean isNonNegativeInteger(String text) {
        return isInteger(text) && Integer.parseInt(text.trim()) >= 0;
    }

    /** @return true bila bilangan desimal dan bernilai >= 0. */
    public static boolean isNonNegativeDecimal(String text) {
        return isDecimal(text) && Double.parseDouble(text.trim()) >= 0;
    }

    /** @return true bila teks bertformat tanggal yyyy-MM-dd yang valid. */
    public static boolean isValidDate(String text) {
        if (!notEmpty(text)) {
            return false;
        }
        try {
            LocalDate.parse(text.trim(), DATE_FORMAT);
            return true;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }
}
