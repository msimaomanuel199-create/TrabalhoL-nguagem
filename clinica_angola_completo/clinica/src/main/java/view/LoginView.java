package view;

import controller.LoginController;
import model.Usuario;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtSenha;
    private JButton btnEntrar;
    private JLabel lblStatus;

    // Paleta de cores alinhada com o sistema
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro fundo
    private static final Color COR_DESTAQUE = new Color(245, 197, 24);      // Amarelo/dourado
    private static final Color COR_CINZA_CLARO = new Color(230, 230, 230);
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_ERRO = new Color(255, 107, 107);
    private static final Color COR_TEXTO_CLARO = new Color(220, 220, 220);

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_ROTULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_CAMPO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_BOTAO = new Font("Segoe UI", Font.BOLD, 15);

    public LoginView() {
        setTitle("Clínica Médica - Acesso ao Sistema");
        setSize(440, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        construirInterface();
    }

    private void construirInterface() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(COR_PRINCIPAL);
        painel.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        // Título principal
        JLabel titulo = new JLabel("CLÍNICA MÉDICA", SwingConstants.CENTER);
        titulo.setFont(FONT_TITULO);
        titulo.setForeground(COR_DESTAQUE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(titulo, gbc);

        // Subtítulo
        JLabel sub = new JLabel("Sistema de Gestão Hospitalar", SwingConstants.CENTER);
        sub.setFont(FONT_SUBTITULO);
        sub.setForeground(COR_TEXTO_CLARO);
        gbc.gridy = 1;
        gbc.insets = new Insets(4, 8, 15, 8);
        painel.add(sub, gbc);
        gbc.insets = new Insets(8, 8, 8, 8);

        // Linha separadora estilizada
        JSeparator sep = new JSeparator();
        sep.setForeground(COR_DESTAQUE);
        sep.setBackground(COR_DESTAQUE);
        sep.setPreferredSize(new Dimension(300, 2));
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 20, 0);
        painel.add(sep, gbc);
        gbc.insets = new Insets(8, 8, 8, 8);

        // Rótulo e campo Utilizador
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        JLabel lu = new JLabel("Utilizador:");
        lu.setFont(FONT_ROTULO);
        lu.setForeground(COR_BRANCO);
        painel.add(lu, gbc);

        txtUsername = new JTextField(18);
        txtUsername.setFont(FONT_CAMPO);
        txtUsername.setBorder(criarBordaCampo());
        txtUsername.setBackground(COR_BRANCO);
        txtUsername.setForeground(COR_PRINCIPAL);
        gbc.gridx = 1;
        painel.add(txtUsername, gbc);

        // Rótulo e campo Senha
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel ls = new JLabel("Senha:");
        ls.setFont(FONT_ROTULO);
        ls.setForeground(COR_BRANCO);
        painel.add(ls, gbc);

        txtSenha = new JPasswordField(18);
        txtSenha.setFont(FONT_CAMPO);
        txtSenha.setBorder(criarBordaCampo());
        txtSenha.setBackground(COR_BRANCO);
        txtSenha.setForeground(COR_PRINCIPAL);
        gbc.gridx = 1;
        painel.add(txtSenha, gbc);

        // Botão Entrar estilizado com efeito hover
        btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(COR_DESTAQUE);
        btnEntrar.setForeground(COR_PRINCIPAL);
        btnEntrar.setFont(FONT_BOTAO);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setOpaque(true);
        btnEntrar.setPreferredSize(new Dimension(100, 40));

        // Efeito visual ao passar o mouse
        btnEntrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEntrar.setBackground(COR_DESTAQUE.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEntrar.setBackground(COR_DESTAQUE);
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 8, 8);
        painel.add(btnEntrar, gbc);

        // Rótulo de status/erro
        lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(FONT_SUBTITULO);
        lblStatus.setForeground(COR_ERRO);
        gbc.gridy = 6;
        gbc.insets = new Insets(6, 8, 8, 8);
        painel.add(lblStatus, gbc);

        add(painel);

        // Ações mantidas exatamente como estavam
        btnEntrar.addActionListener(e -> autenticar());
        txtSenha.addActionListener(e -> autenticar());
        SwingUtilities.invokeLater(() -> txtUsername.requestFocus());
    }


    private Border criarBordaCampo() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );
    }

    // Lógica de autenticação mantida integralmente
    private void autenticar() {
        String user = txtUsername.getText().trim();
        String senha = new String(txtSenha.getPassword());
        if (user.isEmpty() || senha.isEmpty()) {
            lblStatus.setText("Preencha o utilizador e a senha.");
            return;
        }
        btnEntrar.setEnabled(false);
        lblStatus.setText("A verificar...");
        LoginController ctrl = new LoginController();
        Usuario u = ctrl.autenticar(user, senha);
        if (u != null) {
            dispose();
            new MenuPrincipalView().setVisible(true);
        } else {
            lblStatus.setText("Credenciais inválidas. Tente novamente.");
            txtSenha.setText("");
            txtSenha.requestFocus();
            btnEntrar.setEnabled(true);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}