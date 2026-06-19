package util;

/**
 * Valida o Bilhete de Identidade angolano.
 * Formato: 9 dígitos + 2 letras (código da província) + 3 dígitos
 * Exemplo: 003456789LA041
 */
public class ValidadorBI {

    private static final String[] CODIGOS_PROVINCIA = {
        "BE", "BG", "BI", "CN", "CS", "CC", "CD", "CU",
        "HU", "HB", "KO", "KN", "LA", "LN", "ML", "MO",
        "NA", "UI", "ZA"
    };

    public static boolean validar(String bi) {
        if (bi == null || bi.isBlank()) return false;
        bi = bi.trim().toUpperCase();
        if (bi.length() != 14) return false;

        // Primeiros 9 caracteres devem ser dígitos
        for (int i = 0; i < 9; i++) {
            if (!Character.isDigit(bi.charAt(i))) return false;
        }

        // Código de 2 letras da província
        String codProv = bi.substring(9, 11);
        boolean provValida = false;
        for (String c : CODIGOS_PROVINCIA) {
            if (c.equals(codProv)) { provValida = true; break; }
        }
        if (!provValida) return false;

        // Últimos 3 caracteres devem ser dígitos
        for (int i = 11; i < 14; i++) {
            if (!Character.isDigit(bi.charAt(i))) return false;
        }
        return true;
    }

    public static String formatar(String bi) {
        if (bi == null) return "";
        return bi.trim().toUpperCase();
    }
}
