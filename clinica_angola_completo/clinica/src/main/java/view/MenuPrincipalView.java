package view;

import controller.LoginController;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * Janela principal do sistema — aparece apos o login.
 * Exibe um menu lateral com os modulos disponiveis
 * conforme o perfil do utilizador logado.
 */
public class MenuPrincipalView extends JFrame {

    private JPanel painelConteudo;

    // Paleta de cores padronizada
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro
    private static final Color COR_MENU_LATERAL = new Color(44, 79, 124);   // Azul médio
    private static final Color COR_DESTAQUE = new Color(245, 197, 24);      // Amarelo/dourado
    private static final Color COR_FUNDO_CONTEUDO = new Color(244, 246, 248); // Fundo claro
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_TEXTO_CLARO = new Color(230, 230, 230);

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_USUARIO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_BOTAO_MENU = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font FONT_MENSAGEM = new Font("Segoe UI", Font.PLAIN, 16);

    public MenuPrincipalView() {
        Usuario u = LoginController.getUsuarioLogado();
        setTitle("Clínica Médica — " + u.getNome() + " [" + u.getPerfil() + "]");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        construirInterface();
    }

    private void construirInterface() {
        setLayout(new BorderLayout());

        // ---- CABEÇALHO ----
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(COR_PRINCIPAL);
        cabecalho.setPreferredSize(new Dimension(0, 60));
        cabecalho.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, COR_DESTAQUE),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)));

        JLabel lblTitulo = new JLabel("CLÍNICA MÉDICA");
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(COR_DESTAQUE);
        cabecalho.add(lblTitulo, BorderLayout.WEST);

        // Nome do utilizador logado visível e bem estilizado
        Usuario u = LoginController.getUsuarioLogado();
        JLabel lblUser = new JLabel("Bem-vindo(a), " + u.getNome() + "  |  Perfil: " + u.getPerfil());
        lblUser.setFont(FONT_USUARIO);
        lblUser.setForeground(COR_BRANCO);
        cabecalho.add(lblUser, BorderLayout.EAST);
        add(cabecalho, BorderLayout.NORTH);

        // ---- MENU LATERAL ----
        JPanel menuLateral = new JPanel();
        menuLateral.setLayout(new BoxLayout(menuLateral, BoxLayout.Y_AXIS));
        menuLateral.setBackground(COR_MENU_LATERAL);
        menuLateral.setPreferredSize(new Dimension(210, 0));
        menuLateral.setBorder(BorderFactory.createEmptyBorder(25, 12, 25, 12));

        adicionarBotaoMenu(menuLateral, "Início",          () -> mostrarInicio());
        adicionarBotaoMenu(menuLateral, "Pacientes",       () -> mostrarPainel(new PacienteView()));
        adicionarBotaoMenu(menuLateral, "Médicos",         () -> mostrarPainel(new MedicoView()));
        adicionarBotaoMenu(menuLateral, "Agendamentos",    () -> mostrarPainel(new ConsultaView()));

        // Prontuario apenas para Medicos e Admins
        if (!LoginController.isRecepcao()) {
            adicionarBotaoMenu(menuLateral, "Prontuários", () -> mostrarPainel(new ProntuarioView()));
        }

        adicionarBotaoMenu(menuLateral, "Relatórios",      () -> mostrarPainel(new RelatorioView()));

        menuLateral.add(Box.createVerticalGlue());
        adicionarBotaoMenu(menuLateral, "Terminar Sessão", () -> terminarSessao());
        add(menuLateral, BorderLayout.WEST);

        // ---- CONTEUDO CENTRAL ----
        painelConteudo = new JPanel(new BorderLayout());
        painelConteudo.setBackground(COR_FUNDO_CONTEUDO);
        painelConteudo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(painelConteudo, BorderLayout.CENTER);

        mostrarInicio();
    }

    private void adicionarBotaoMenu(JPanel painel, String texto, Runnable acao) {
        JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setFont(FONT_BOTAO_MENU);
        btn.setForeground(COR_BRANCO);
        btn.setBackground(COR_MENU_LATERAL);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Efeito de hover mais elegante
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(COR_PRINCIPAL);
                btn.setForeground(COR_DESTAQUE);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(COR_MENU_LATERAL);
                btn.setForeground(COR_BRANCO);
            }
        });

        btn.addActionListener(e -> acao.run());
        painel.add(btn);
        painel.add(Box.createRigidArea(new Dimension(0, 5)));
    }

    private void mostrarPainel(JPanel painel) {
        painelConteudo.removeAll();
        painelConteudo.add(painel, BorderLayout.CENTER);
        painelConteudo.revalidate();
        painelConteudo.repaint();
    }

    private void mostrarInicio() {
        JPanel inicio = new JPanel(new GridBagLayout());
        inicio.setBackground(COR_FUNDO_CONTEUDO);

        JLabel msg = new JLabel(
                "<html><center>" +
                        "<h2 style='color:#1A3A5C; margin:0;'>Sistema de Gestão de Clínica Médica</h2>" +
                        "<p style='color:#2C4F7C; font-size:14px; margin:8px 0;'>Universidade Kimpa Vita</p>" +
                        "<p style='color:#555555;'>Selecione um módulo no menu lateral para começar.</p>" +
                        "</center></html>",
                SwingConstants.CENTER);

        msg.setFont(FONT_MENSAGEM);
        inicio.add(msg);
        mostrarPainel(inicio);
    }

    private void terminarSessao() {
        if (JOptionPane.showConfirmDialog(this, "Pretende terminar a sessão?",
                "Confirmação", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            LoginController.logout();
            dispose();
            new LoginView().setVisible(true);
        }
    }
}