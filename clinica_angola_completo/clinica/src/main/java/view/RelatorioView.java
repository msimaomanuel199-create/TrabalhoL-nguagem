package view;

import controller.ConsultaController;
import model.Consulta;
import util.DataUtil;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RelatorioView extends JPanel {

    private final ConsultaController ctrl = new ConsultaController();
    private JPanel painelRelatorio;

    // Paleta de cores padronizada
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro
    private static final Color COR_SECUNDARIA = new Color(214, 228, 240);    // Azul claro suave
    private static final Color COR_FUNDO = new Color(245, 247, 250);         // Fundo geral
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_CINZA_CLARO = new Color(230, 230, 230);
    private static final Color COR_CINZA_TEXTO = new Color(85, 85, 85);
    private static final Color COR_SUCESSO = new Color(39, 174, 96);
    private static final Color COR_EDITAR = new Color(41, 128, 185);
    private static final Color COR_ALERTA = new Color(192, 57, 43);
    private static final Color COR_ROXO = new Color(142, 68, 173);
    private static final Color COR_LARANJA = new Color(230, 126, 34);
    private static final Color COR_TEXTO_CABECALHO = Color.BLACK; // Cor preta para títulos da tabela

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TEXTO_NEGRITO = new Font("Segoe UI", Font.BOLD, 14);

    public RelatorioView() {
        setLayout(new BorderLayout());
        setBackground(COR_FUNDO);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construir();
    }

    private void construir() {
        // ---- CABEÇALHO ----
        JPanel topo = new JPanel(new BorderLayout(15, 0));
        topo.setBackground(COR_BRANCO);
        topo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, COR_SECUNDARIA),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)));

        JLabel titulo = new JLabel("Relatórios Gerenciais");
        titulo.setFont(FONT_TITULO);
        titulo.setForeground(COR_PRINCIPAL);
        topo.add(titulo, BorderLayout.WEST);
        add(topo, BorderLayout.NORTH);

        // ---- PAINEL DE BOTÕES ----
        JPanel botoesRelatorio = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 15));
        botoesRelatorio.setBackground(COR_BRANCO);
        botoesRelatorio.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(COR_CINZA_CLARO, 1),
                        "Selecionar Relatório", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                        javax.swing.border.TitledBorder.DEFAULT_POSITION, FONT_TEXTO_NEGRITO, COR_PRINCIPAL),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)));

        JButton btnConsultasMedico  = criarBotao("Consultas por Médico",  COR_EDITAR, COR_BRANCO);
        JButton btnPacientesAtivos  = criarBotao("Pacientes Ativos",     COR_SUCESSO, COR_BRANCO);
        JButton btnResumoDiario     = criarBotao("Resumo Diário",         COR_ROXO, COR_BRANCO);
        JButton btnReceitas         = criarBotao("Receitas (Kz)",         COR_LARANJA, COR_BRANCO);

        botoesRelatorio.add(btnConsultasMedico);
        botoesRelatorio.add(btnPacientesAtivos);
        botoesRelatorio.add(btnResumoDiario);
        botoesRelatorio.add(btnReceitas);
        add(botoesRelatorio, BorderLayout.NORTH);

        // ---- ÁREA DE EXIBIÇÃO ----
        painelRelatorio = new JPanel(new BorderLayout());
        painelRelatorio.setBackground(COR_BRANCO);
        painelRelatorio.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        add(painelRelatorio, BorderLayout.CENTER);

        // Instrução inicial estilizada
        JLabel lblInstrucao = new JLabel("Selecione um relatório acima para visualizar.", SwingConstants.CENTER);
        lblInstrucao.setFont(FONT_TEXTO);
        lblInstrucao.setForeground(COR_CINZA_TEXTO);
        painelRelatorio.add(lblInstrucao, BorderLayout.CENTER);

        // ---- AÇÕES DOS BOTÕES ----
        btnConsultasMedico.addActionListener(e -> relatorioConsultasPorMedico());
        btnPacientesAtivos.addActionListener(e -> relatorioPacientesAtivos());
        btnResumoDiario.addActionListener(e -> relatorioResumoDiario());
        btnReceitas.addActionListener(e -> relatorioReceitas());
    }

    private void relatorioConsultasPorMedico() {
        List<Consulta> todas = ctrl.listarTodas();
        Map<String, Long> porMedico = todas.stream()
                .collect(Collectors.groupingBy(c -> c.getNomeMedico() != null ? c.getNomeMedico() : "Desconhecido",
                        Collectors.counting()));

        String[] cols = {"Médico", "Total de Consultas"};
        DefaultTableModel modelo = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        porMedico.forEach((med, total) -> modelo.addRow(new Object[]{med, total}));
        mostrarTabela("Consultas por Médico", modelo);
    }

    private void relatorioPacientesAtivos() {
        List<Consulta> todas = ctrl.listarTodas();
        long total = todas.stream()
                .map(Consulta::getNomePaciente)
                .distinct().count();
        mostrarMensagem(
                "<div style='text-align:center; padding:20px;'>" +
                        "<h2 style='color:#1A3A5C; margin:0 0 15px 0;'>Pacientes Ativos</h2>" +
                        "<p style='font-size:16px; color:#555;'>Pacientes com consultas registadas:</p>" +
                        "<p style='font-size:22px; font-weight:bold; color:#27AE60;'>" + total + "</p>" +
                        "</div>"
        );
    }

    private void relatorioResumoDiario() {
        List<Consulta> todas = ctrl.listarTodas();
        long agendadas  = todas.stream().filter(c -> "AGENDADA".equals(c.getStatus())).count();
        long confirmadas= todas.stream().filter(c -> "CONFIRMADA".equals(c.getStatus())).count();
        long realizadas = todas.stream().filter(c -> "REALIZADA".equals(c.getStatus())).count();
        long canceladas = todas.stream().filter(c -> "CANCELADA".equals(c.getStatus())).count();

        mostrarMensagem(
                "<div style='text-align:center; padding:20px;'>" +
                        "<h2 style='color:#1A3A5C; margin:0 0 20px 0;'>Resumo Geral de Consultas</h2>" +
                        "<table style='margin:0 auto; font-size:15px; color:#555;'>" +
                        "<tr><td style='padding:5px 15px; text-align:left;'>Agendadas:</td><td style='font-weight:bold;'>" + agendadas + "</td></tr>" +
                        "<tr><td style='padding:5px 15px; text-align:left;'>Confirmadas:</td><td style='font-weight:bold;'>" + confirmadas + "</td></tr>" +
                        "<tr><td style='padding:5px 15px; text-align:left; color:#27AE60;'>Realizadas:</td><td style='font-weight:bold; color:#27AE60;'>" + realizadas + "</td></tr>" +
                        "<tr><td style='padding:5px 15px; text-align:left; color:#C0392B;'>Canceladas:</td><td style='font-weight:bold; color:#C0392B;'>" + canceladas + "</td></tr>" +
                        "<tr style='border-top:1px solid #ccc;'><td style='padding:10px 15px 5px 15px; font-weight:bold;'>Total:</td><td style='font-weight:bold; font-size:16px;'>" + todas.size() + "</td></tr>" +
                        "</table>" +
                        "</div>"
        );
    }

    private void relatorioReceitas() {
        List<Consulta> todas = ctrl.listarTodas();
        double totalKz = todas.stream()
                .filter(c -> "REALIZADA".equals(c.getStatus()))
                .mapToDouble(Consulta::getValorKz).sum();

        mostrarMensagem(
                "<div style='text-align:center; padding:20px;'>" +
                        "<h2 style='color:#1A3A5C; margin:0 0 15px 0;'>Total de Receitas</h2>" +
                        "<p style='font-size:15px; color:#555;'>(apenas consultas realizadas)</p>" +
                        "<p style='font-size:24px; font-weight:bold; color:#E67E22; margin-top:15px;'>" + DataUtil.formatarKwanza(totalKz) + "</p>" +
                        "</div>"
        );
    }

    private void mostrarTabela(String titulo, DefaultTableModel modelo) {
        painelRelatorio.removeAll();

        // Tabela estilizada
        JTable t = new JTable(modelo);
        t.setRowHeight(32);
        t.setFont(FONT_TEXTO);
        t.setForeground(COR_CINZA_TEXTO);
        t.setGridColor(COR_CINZA_CLARO);
        t.setSelectionBackground(COR_SECUNDARIA);
        t.setSelectionForeground(COR_PRINCIPAL);
        t.setShowVerticalLines(false);
        t.setIntercellSpacing(new Dimension(0, 1));

        // Cabeçalho com cor PRETA nos títulos
        t.getTableHeader().setFont(FONT_TEXTO_NEGRITO);
        t.getTableHeader().setBackground(COR_PRINCIPAL);
        t.getTableHeader().setForeground(COR_TEXTO_CABECALHO); // Cor preta definida aqui
        t.getTableHeader().setPreferredSize(new Dimension(0, 36));
        t.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Largura automática e melhor ajuste
        t.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        // Título do relatório
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(FONT_SUBTITULO);
        lblTitulo.setForeground(COR_PRINCIPAL);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        painelRelatorio.add(lblTitulo, BorderLayout.NORTH);
        painelRelatorio.add(new JScrollPane(t), BorderLayout.CENTER);
        painelRelatorio.revalidate();
        painelRelatorio.repaint();
    }

    private void mostrarMensagem(String html) {
        painelRelatorio.removeAll();
        JLabel lbl = new JLabel("<html>" + html + "</html>", SwingConstants.CENTER);
        lbl.setFont(FONT_TEXTO);
        lbl.setForeground(COR_CINZA_TEXTO);
        painelRelatorio.add(lbl, BorderLayout.CENTER);
        painelRelatorio.revalidate();
        painelRelatorio.repaint();
    }

    // ---- Método auxiliar para criar botões estilizados ----
    private JButton criarBotao(String texto, Color bg, Color fg) {
        JButton b = new JButton(texto);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(FONT_TEXTO_NEGRITO);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setPreferredSize(new Dimension(140, 38));

        // Efeito de hover
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(bg.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(bg);
            }
        });
        return b;
    }
}