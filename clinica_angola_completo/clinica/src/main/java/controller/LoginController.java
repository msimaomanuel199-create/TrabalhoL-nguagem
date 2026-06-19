package controller;

import dao.UsuarioDAO;
import model.Usuario;
import util.Mensagens;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.SQLException;

public class LoginController {

    private static Usuario usuarioLogado = null;
    private final UsuarioDAO dao = new UsuarioDAO();

    public Usuario autenticar(String username, String senha) {
        try {
            String hash = sha256(senha);

            // LINHA DE DIAGNÓSTICO — apaga depois
            System.out.println("=== DIAGNÓSTICO ===");
            System.out.println("Username: " + username);
            System.out.println("Hash gerado: " + hash);

            usuarioLogado = dao.autenticar(username, hash);

            System.out.println("Utilizador encontrado: " + usuarioLogado);
            System.out.println("===================");

            return usuarioLogado;
        } catch (SQLException e) {
            Mensagens.erro("Erro ao autenticar: " + e.getMessage());
            return null;
        }
    }

    /** Devolve o utilizador actualmente logado na sessão. */
    public static Usuario getUsuarioLogado() { return usuarioLogado; }

    public static void logout() { usuarioLogado = null; }

    public static boolean isAdmin()    { return usuarioLogado != null && "ADMIN".equals(usuarioLogado.getPerfil()); }
    public static boolean isMedico()   { return usuarioLogado != null && "MEDICO".equals(usuarioLogado.getPerfil()); }
    public static boolean isRecepcao() { return usuarioLogado != null && "RECEPCAO".equals(usuarioLogado.getPerfil()); }

    /** Gera o hash SHA-256 da senha em texto puro. */
    public static String sha256(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar hash: " + e.getMessage());
        }
    }
}
