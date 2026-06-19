package view;

import controller.ProntuarioController;
import controller.ConsultaController;
import model.Consulta;
import model.Prontuario;
import util.DataUtil;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProntuarioView extends JPanel {

    private final ProntuarioController ctrl     = new ProntuarioController();
    private final ConsultaController   ctrlCon  = new ConsultaController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    // Paleta de cores padronizada
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro
    private static final Color COR_SECUNDARIA = new Color(214, 228, 240);    // Azul claro suave
    private static final Color COR_FUNDO = new Color(245, 247, 250);         // Fundo geral
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_CINZA_CLARO = new Color(230, 230, 230);
    private static final Color COR_CINZA_TEXTO = new Color(85, 85, 85);
    private static final Color COR_SUCESSO = new Color(39, 174, 96);
    private static final Color COR_EDITAR = new Color(41, 128, 185);
    private static final Color COR_TEXTO_CABECALHO = new Color(20, 20, 20); // Cor escura para títulos da tabela

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TEXTO_NEGRITO = new Font("Segoe UI", Font.BOLD, 14);

    public ProntuarioView() {
        setLayout(new BorderLayout());
        setBackground(COR_FUNDO);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construir();
        carregarTabela();
    }

    private void construir() {
        // ---- CABEÇALHO ----
        JPanel topo = new JPanel(new BorderLayout(15, 0));
        topo.setBackground(COR_BRANCO);
        topo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, COR_SECUNDARIA),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)));

        JLabel titulo = new JLabel("Prontuários Eletrônicos");
        titulo.setFont(FONT_TITULO);
        titulo.setForeground(COR_PRINCIPAL);
        topo.add(titulo, BorderLayout.WEST);

        JButton btnNovo = criarBotao("+ Novo Prontuário", COR_SUCESSO, COR_BRANCO);
        topo.add(btnNovo, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // ---- TABELA ----
        String[] cols = {"ID", "Paciente", "Médico", "Data Consulta", "Diagnóstico"};
        modeloTabela = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(32);
        tabela.setFont(FONT_TEXTO);
        tabela.setForeground(COR_CINZA_TEXTO);
        tabela.setGridColor(COR_CINZA_CLARO);
        tabela.setSelectionBackground(COR_SECUNDARIA);
        tabela.setSelectionForeground(COR_PRINCIPAL);
        tabela.setShowVerticalLines(false);
        tabela.setIntercellSpacing(new Dimension(0, 1));

        // Cabeçalho com cor de texto alterada para aparecer bem
        tabela.getTableHeader().setFont(FONT_TEXTO_NEGRITO);
        tabela.getTableHeader().setBackground(COR_PRINCIPAL);
        tabela.getTableHeader().setForeground(COR_TEXTO_CABECALHO); // Cor alterada aqui
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 36));
        tabela.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Largura fixa para coluna ID
        tabela.getColumnModel().getColumn(0).setMaxWidth(55);
        tabela.getColumnModel().getColumn(0).setMinWidth(55);

        JScrollPane scrollTabela = new JScrollPane(tabela);
        scrollTabela.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        scrollTabela.getViewport().setBackground(COR_BRANCO);
        add(scrollTabela, BorderLayout.CENTER);

        // ---- RODAPÉ ----
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        rodape.setBackground(COR_BRANCO);
        rodape.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(2, 0, 0, 0, COR_SECUNDARIA),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)));

        JButton btnVer = criarBotao("Ver Detalhe", COR_EDITAR, COR_BRANCO);
        rodape.add(btnVer);
        add(rodape, BorderLayout.SOUTH);

        // ---- AÇÕES ----
        btnNovo.addActionListener(e -> abrirFormulario());
        btnVer.addActionListener(e -> verDetalhe());
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        // Carrega prontuários de todas as consultas realizadas
        for (Consulta c : ctrlCon.listarTodas()) {
            if ("REALIZADA".equals(c.getStatus())) {
                Prontuario p = ctrl.buscarPorConsulta(c.getId());
                if (p != null) {
                    String diag = p.getDiagnostico();
                    if (diag != null && diag.length() > 40) diag = diag.substring(0, 40) + "...";
                    modeloTabela.addRow(new Object[]{
                            p.getId(), c.getNomePaciente(), c.getNomeMedico(),
                            DataUtil.formatar(c.getDataHora()), diag
                    });
                }
            }
        }
    }

    private void abrirFormulario() {
        // Busca consultas realizadas sem prontuário
        List<Consulta> realizadas = ctrlCon.listarTodas().stream()
                .filter(c -> "REALIZADA".equals(c.getStatus()))
                .filter(c -> ctrl.buscarPorConsulta(c.getId()) == null)
                .toList();

        if (realizadas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há consultas realizadas sem prontuário.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Novo Prontuário", true);
        dlg.setSize(540, 460);
        dlg.setLocationRelativeTo(this);
        dlg.setBackground(COR_FUNDO);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COR_FUNDO);
        form.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        // Componentes estilizados
        JComboBox<Consulta> cbCon = new JComboBox<>(realizadas.toArray(new Consulta[0]));
        estilizarComboBox(cbCon);

        JTextArea fDiag = new JTextArea(4, 20);
        estilizarTextArea(fDiag);
        JTextArea fPresc = new JTextArea(4, 20);
        estilizarTextArea(fPresc);
        JTextArea fObs  = new JTextArea(3, 20);
        estilizarTextArea(fObs);

        int linha = 0;
        adicionarCampo(form, g, linha++, "Consulta (Realizada) *", cbCon);
        adicionarCampo(form, g, linha++, "Diagnóstico *", new JScrollPane(fDiag));
        adicionarCampo(form, g, linha++, "Prescrição / Medicamentos", new JScrollPane(fPresc));
        adicionarCampo(form, g, linha++, "Observações Clínicas", new JScrollPane(fObs));

        JButton btnSalvar = criarBotao("Salvar Prontuário", COR_SUCESSO, COR_BRANCO);
        btnSalvar.setFont(FONT_SUBTITULO);
        g.gridx = 0; g.gridy = linha; g.gridwidth = 2;
        g.insets = new Insets(20, 8, 8, 8);
        g.anchor = GridBagConstraints.CENTER;
        form.add(btnSalvar, g);

        dlg.add(new JScrollPane(form));
        btnSalvar.addActionListener(e -> {
            Consulta sel = (Consulta) cbCon.getSelectedItem();
            if (sel == null) return;
            Prontuario p = new Prontuario(sel.getId(), fDiag.getText().trim(),
                    fPresc.getText().trim(), fObs.getText().trim());
            if (ctrl.salvar(p)) {
                dlg.dispose();
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Prontuário salvo com sucesso!",
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        dlg.setVisible(true);
    }

    private void verDetalhe() {
        int l = tabela.getSelectedRow();
        if (l < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um prontuário.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String paciente = (String) modeloTabela.getValueAt(l, 1);
        String medico   = (String) modeloTabela.getValueAt(l, 2);
        String data     = (String) modeloTabela.getValueAt(l, 3);
        String diag     = (String) modeloTabela.getValueAt(l, 4);

        // Mensagem formatada melhor
        String mensagem = String.format(
                "<html><div style='width:350px; padding:10px;'>" +
                        "<h3 style='color:#1A3A5C; margin-top:0;'>Detalhe do Prontuário</h3>" +
                        "<p><b>Paciente:</b> %s</p>" +
                        "<p><b>Médico:</b> %s</p>" +
                        "<p><b>Data:</b> %s</p>" +
                        "<p><b>Diagnóstico:</b> %s</p>" +
                        "</div></html>",
                paciente, medico, data, diag
        );

        JOptionPane.showMessageDialog(this, mensagem, "Detalhe do Prontuário", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---- Métodos Auxiliares Estilizados ----
    private void adicionarCampo(JPanel p, GridBagConstraints g, int linha, String label, Component comp) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_TEXTO_NEGRITO);
        lbl.setForeground(COR_CINZA_TEXTO);

        g.gridx = 0; g.gridy = linha; g.gridwidth = 1; g.weightx = 0;
        p.add(lbl, g);
        g.gridx = 1; g.weightx = 1;
        p.add(comp, g);
    }

    private JButton criarBotao(String texto, Color bg, Color fg) {
        JButton b = new JButton(texto);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(FONT_TEXTO_NEGRITO);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setPreferredSize(new Dimension(120, 36));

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

    private void estilizarComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_TEXTO);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        combo.setBackground(COR_BRANCO);
        combo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarTextArea(JTextArea area) {
        area.setFont(FONT_TEXTO);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(COR_BRANCO);
    }
}