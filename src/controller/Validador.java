package controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.regex.Pattern;

public class Validador {

    private static final Pattern ISBN_PATTERN = Pattern.compile("^\\d{1,13}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern TELEFONE_PATTERN = Pattern.compile("^\\d{10,11}$");
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    static {
        DATE_FORMAT.setLenient(false);
    }

    public static boolean validarCPF(String cpf) {
        return cpf != null && cpf.length() == 11 && cpf.matches("\\d{11}");
    }

    public static boolean validarISBN(String isbn) {
        return isbn != null && ISBN_PATTERN.matcher(isbn).matches();
    }

    public static boolean validarEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean validarTelefone(String telefone) {
        return telefone != null && TELEFONE_PATTERN.matcher(telefone).matches();
    }

    public static boolean validarData(String data) {
        if (data == null || data.length() != 10) {
            return false;
        }

        try {
            DATE_FORMAT.parse(data);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean validarAno(String ano) {
        try {
            int anoInt = Integer.parseInt(ano);
            return anoInt >= 1000 && anoInt <= 2024;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean validarTextoObrigatorio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}