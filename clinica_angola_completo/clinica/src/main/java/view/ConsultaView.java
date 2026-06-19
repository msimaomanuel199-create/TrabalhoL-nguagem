package view;

import controller.ConsultaController;
import controller.MedicoController;
import controller.PacienteController;
import model.Consulta;
import model.Medico;
import model.Paciente;
import util.DataUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class ConsultaView extends JPanel {

    private final ConsultaController ctrl    = new ConsultaController();
    private final PacienteController ctrlPac = new PacienteController();
    private final MedicoController   ctrlMed = new MedicoController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    // Paleta de cores padronizada
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro
    private static final Color COR_SECUNDARIA = new Color(44, 95, 138);     // Azul médio
    private static final Color COR_FUNDO = new Color(240, 244, 248);        // Fundo geral
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_CINZA_CLARO = new Color(230, 230, 230);
    private static final Color COR_CINZA_TEXTO = new Color(85, 85, 85);
    private static final Color COR_DESTAQUE = new Color(245, 197, 24);      // Amarelo/dourado
    private static final Color COR_SUCESSO = new Color(40, 167, 69);
    private static final Color COR_ALERTA = new Color(220, 53, 69);
    private static final Color COR_INFO = new Color(33, 150, 243);
    private static final Color COR_TEXTO_CABECALHO = Color.BLACK; // Cor preta para títulos da tabela

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TEXTO_NEGRITO = new Font("Segoe UI", Font.BOLD, 14);

    public ConsultaView() {
        setLayout(new BorderLayout());
        setBackground(COR_FUNDO);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construir();
        carregarTabela();
    }

    private void construir() {
        // Topo com gradiente estilizado
        JPanel topo = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, COR_PRINCIPAL, getWidth(), 0, COR_SECUNDARIA);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        topo.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        topo.setPreferredSize(new Dimension(getWidth(), 75));

        JLabel titulo = new JLabel("📋 Agendamentos de Consultas");
        titulo.setFont(FONT_TITULO);
        titulo.setForeground(COR_BRANCO);
        topo.add(titulo, BorderLayout.WEST);

        JButton btnNovo = criarBotao("+ Nova Consulta", COR_DESTAQUE, COR_PRINCIPAL);
        topo.add(btnNovo, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // Modelo da Tabela
        String[] cols = {"ID", "Paciente", "Médico", "Data/Hora", "Motivo", "Status", "Valor (Kz)"};
        modeloTabela = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        // Tabela estilizada
        tabela = new JTable(modeloTabela) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    comp.setBackground(row % 2 == 0 ? COR_BRANCO : new Color(248, 250, 252));
                }
                if (column == 5) { // Coluna Status com cores específicas
                    String status = (String) getValueAt(row, column);
                    if ("Agendada".equalsIgnoreCase(status)) {
                        comp.setForeground(COR_INFO);
                        comp.setFont(FONT_TEXTO_NEGRITO);
                    } else if ("Realizada".equalsIgnoreCase(status)) {
                        comp.setForeground(COR_SUCESSO);
                        comp.setFont(FONT_TEXTO_NEGRITO);
                    } else if ("Cancelada".equalsIgnoreCase(status)) {
                        comp.setForeground(COR_ALERTA);
                        comp.setFont(FONT_TEXTO_NEGRITO);
                    } else {
                        comp.setForeground(COR_CINZA_TEXTO);
                    }
                } else {
                    comp.setForeground(COR_CINZA_TEXTO);
                }
                return comp;
            }
        };

        tabela.setRowHeight(36);
        tabela.setFont(FONT_TEXTO);
        tabela.setSelectionBackground(new Color(227, 242, 253));
        tabela.setSelectionForeground(COR_PRINCIPAL);
        tabela.setShowGrid(false);
        tabela.setIntercellSpacing(new Dimension(0, 0));
        tabela.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // ✅ Cabeçalho com cor PRETA nos títulos
        JTableHeader header = tabela.getTableHeader();
        header.setFont(FONT_TEXTO_NEGRITO);
        header.setBackground(COR_PRINCIPAL);
        header.setForeground(COR_TEXTO_CABECALHO); // Cor preta definida aqui
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Centralizar conteúdo das colunas
        DefaultTableCellRenderer centralizar = new DefaultTableCellRenderer();
        centralizar.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(centralizar);
        }
        // Ajustar alinhamento da coluna Motivo para esquerda
        DefaultTableCellRenderer esquerda = new DefaultTableCellRenderer();
        esquerda.setHorizontalAlignment(SwingConstants.LEFT);
        tabela.getColumnModel().getColumn(4).setCellRenderer(esquerda);

        // Ajustar largura das colunas
        tabela.getColumnModel().getColumn(0).setMaxWidth(55);
        tabela.getColumnModel().getColumn(0).setMinWidth(55);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(220);
        tabela.getColumnModel().getColumn(5).setPreferredWidth(110);
        tabela.getColumnModel().getColumn(6).setPreferredWidth(110);

        // ScrollPane estilizado
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        scrollPane.getViewport().setBackground(COR_BRANCO);
        add(scrollPane, BorderLayout.CENTER);

        // Rodapé estilizado
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        rodape.setBackground(COR_BRANCO);
        rodape.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(2, 0, 0, 0, COR_CINZA_CLARO),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));

        // ✅ Emojis removidos aqui
        JButton btnCancelar = criarBotao("Cancelar Consulta", COR_ALERTA, COR_BRANCO);
        JButton btnRealizada = criarBotao("Marcar Realizada", COR_SUCESSO, COR_BRANCO);

        rodape.add(btnCancelar);
        rodape.add(btnRealizada);
        add(rodape, BorderLayout.SOUTH);

        btnNovo.addActionListener(e -> abrirFormulario(null));
        btnCancelar.addActionListener(e -> cancelarSelecionada());
        btnRealizada.addActionListener(e -> marcarRealizadaSelecionada());
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        for (Consulta c : ctrl.listarTodas()) {
            String status = c.getStatus();
            String statusDisplay = status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();
            modeloTabela.addRow(new Object[]{
                    c.getId(),
                    c.getNomePaciente(),
                    c.getNomeMedico(),
                    DataUtil.formatar(c.getDataHora()),
                    c.getMotivo(),
                    statusDisplay,
                    DataUtil.formatarKwanza(c.getValorKz())
            });
        }
    }

    private void cancelarSelecionada() {
        int l = tabela.getSelectedRow();
        if (l < 0) {
            JOptionPane.showMessageDialog(this,
                    "⚠️ Selecione uma consulta para cancelar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Deseja realmente cancelar esta consulta?",
                "Confirmar Cancelamento",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (ctrl.cancelar((int) modeloTabela.getValueAt(l,0))) {
                JOptionPane.showMessageDialog(this,
                        "✅ Consulta cancelada com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                carregarTabela();
            }
        }
    }

    private void marcarRealizadaSelecionada() {
        int l = tabela.getSelectedRow();
        if (l < 0) {
            JOptionPane.showMessageDialog(this,
                    "⚠️ Selecione uma consulta para marcar como realizada.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Deseja marcar esta consulta como realizada?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (ctrl.marcarRealizada((int) modeloTabela.getValueAt(l,0))) {
                JOptionPane.showMessageDialog(this,
                        "✅ Consulta marcada como realizada!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                carregarTabela();
            }
        }
    }

    private void abrirFormulario(Consulta c) {
        boolean novo = (c == null);
        if (novo) c = new Consulta();
        final Consulta con = c;

        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                "📝 Agendar Consulta", true);
        dlg.setSize(540, 450);
        dlg.setLocationRelativeTo(this);
        dlg.setBackground(COR_FUNDO);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(248, 250, 252));
        form.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 8, 10, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        // ComboBox de pacientes
        List<Paciente> pacientes = ctrlPac.listarTodos();
        JComboBox<Paciente> cbPac = criarComboBox(pacientes);

        // ComboBox de medicos
        List<Medico> medicos = ctrlMed.listarTodos();
        JComboBox<Medico> cbMed = criarComboBox(medicos);

        JTextField fData = campo("dd/MM/yyyy HH:mm");
        JTextField fMotivo = campo(con.getMotivo());
        JTextField fValor = campo(con.getValorKz() > 0 ? String.valueOf(con.getValorKz()) : "5000");

        // Estilizar campos
        estilizarCampo(fData);
        estilizarCampo(fMotivo);
        estilizarCampo(fValor);

        int linha = 0;
        adicionarCampo(form, g, linha++, "👤 Paciente *", cbPac);
        adicionarCampo(form, g, linha++, "👨‍⚕️ Médico *", cbMed);
        adicionarCampo(form, g, linha++, "📅 Data/Hora *", fData);
        adicionarCampo(form, g, linha++, "📝 Motivo da consulta", fMotivo);
        adicionarCampo(form, g, linha++, "💰 Valor (Kz)", fValor);

        JLabel lblInfo = new JLabel("<html><small>🕐 Horário de funcionamento: 07:00 - 20:00</small></html>");
        lblInfo.setForeground(COR_CINZA_TEXTO);
        lblInfo.setFont(FONT_TEXTO);
        g.gridx = 0; g.gridy = linha++; g.gridwidth = 2;
        g.insets = new Insets(5, 8, 15, 8);
        form.add(lblInfo, g);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setOpaque(false);

        JButton btnSalvar = criarBotao("💾 Agendar Consulta", COR_PRINCIPAL, COR_BRANCO);
        JButton btnCancelar = criarBotao("✕ Cancelar", COR_ALERTA, COR_BRANCO);

        btnPanel.add(btnSalvar);
        btnPanel.add(btnCancelar);

        g.gridy = linha;
        g.insets = new Insets(20, 8, 5, 8);
        form.add(btnPanel, g);

        dlg.add(new JScrollPane(form));

        btnSalvar.addActionListener(e -> {
            Paciente pac = (Paciente) cbPac.getSelectedItem();
            Medico   med = (Medico)   cbMed.getSelectedItem();
            if (pac == null || med == null) {
                JOptionPane.showMessageDialog(dlg,
                        "⚠️ Selecione paciente e médico.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            LocalDateTime dt = DataUtil.parseDateTime(fData.getText());
            if (dt == null) {
                JOptionPane.showMessageDialog(dlg,
                        "⚠️ Data/hora inválida. Use o formato dd/MM/yyyy HH:mm",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            con.setPacienteId(pac.getId());
            con.setMedicoId(med.getId());
            con.setDataHora(dt);
            con.setMotivo(fMotivo.getText().trim());
            try {
                con.setValorKz(Double.parseDouble(fValor.getText().trim()));
            } catch(NumberFormatException ex){
                con.setValorKz(5000);
            }
            boolean ok = novo ? ctrl.agendar(con) : ctrl.atualizar(con);
            if (ok) {
                JOptionPane.showMessageDialog(dlg,
                        "✅ Consulta agendada com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                dlg.dispose();
                carregarTabela();
            }
        });

        btnCancelar.addActionListener(e -> dlg.dispose());
        dlg.setVisible(true);
    }

    private JTextField campo(String v) {
        JTextField f = new JTextField(20);
        if(v != null) f.setText(v);
        return f;
    }

    private void adicionarCampo(JPanel p, GridBagConstraints g, int linha, String label, Component comp) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_TEXTO_NEGRITO);
        lbl.setForeground(COR_PRINCIPAL);
        g.gridx = 0;
        g.gridy = linha;
        g.gridwidth = 1;
        g.weightx = 0;
        p.add(lbl, g);
        g.gridx = 1;
        g.weightx = 1;
        p.add(comp, g);
    }

    private JButton criarBotao(String t, Color bg, Color fg) {
        JButton b = new JButton(t);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(FONT_TEXTO_NEGRITO);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setPreferredSize(new Dimension(140, 38));

        // Efeito hover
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

    private <T> JComboBox<T> criarComboBox(List<T> items) {
        JComboBox<T> cb = new JComboBox<>(items.toArray((T[]) new Object[0]));
        cb.setFont(FONT_TEXTO);
        cb.setBackground(COR_BRANCO);
        cb.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        cb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return cb;
    }

    private void estilizarCampo(JTextField campo) {
        campo.setFont(FONT_TEXTO);
        campo.setBackground(COR_BRANCO);
        campo.setForeground(COR_CINZA_TEXTO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        campo.setCaretColor(COR_PRINCIPAL);
    }
}