package view;

import controller.MedicoController;
import model.Medico;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MedicoView extends JPanel {

    private final MedicoController ctrl = new MedicoController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtPesquisa;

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
    private static final Color COR_TEXTO_CABECALHO = Color.BLACK; // Cor preta para títulos da tabela

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TEXTO_NEGRITO = new Font("Segoe UI", Font.BOLD, 14);

    private static final String[] ESPECIALIDADES = {
            "Clinica Geral","Cardiologia","Pediatria","Ginecologia","Ortopedia",
            "Neurologia","Dermatologia","Oftalmologia","Psiquiatria","Cirurgia Geral",
            "Medicina Interna","Urgencia e Emergencia","Oncologia","Urologia","Radiologia"
    };

    private static final String[] PROVINCIAS = {
            "Bengo","Benguela","Bie","Cabinda","Cunene","Cuando Cubango",
            "Cuanza Norte","Cuanza Sul","Huambo","Huila","Luanda","Lunda Norte",
            "Lunda Sul","Malanje","Moxico","Namibe","Uige","Zaire"
    };

    public MedicoView() {
        setLayout(new BorderLayout());
        setBackground(COR_FUNDO);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construir();
        carregarTabela("");
    }

    private void construir() {
        // ---- CABEÇALHO ----
        JPanel topo = new JPanel(new BorderLayout(15, 0));
        topo.setBackground(COR_BRANCO);
        topo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, COR_SECUNDARIA),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)));

        JLabel titulo = new JLabel("Gestão de Médicos");
        titulo.setFont(FONT_TITULO);
        titulo.setForeground(COR_PRINCIPAL);
        topo.add(titulo, BorderLayout.WEST);

        JPanel barraDir = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        barraDir.setBackground(COR_BRANCO);

        JLabel lblPesquisa = new JLabel("Pesquisar:");
        lblPesquisa.setFont(FONT_TEXTO);
        lblPesquisa.setForeground(COR_CINZA_TEXTO);
        barraDir.add(lblPesquisa);

        txtPesquisa = new JTextField(20);
        txtPesquisa.putClientProperty("JTextField.placeholderText", "Nome ou Nº Ordem...");
        txtPesquisa.setFont(FONT_TEXTO);
        txtPesquisa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        barraDir.add(txtPesquisa);

        JButton btnPesq = criarBotao("Pesquisar", COR_PRINCIPAL, COR_BRANCO);
        barraDir.add(btnPesq);
        barraDir.add(Box.createHorizontalStrut(12));

        JButton btnNovo = criarBotao("+ Novo Médico", COR_SUCESSO, COR_BRANCO);
        barraDir.add(btnNovo);

        topo.add(barraDir, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // ---- TABELA ----
        String[] cols = {"ID", "Nome", "N. Ordem Médicos", "Especialidade", "Telefone", "Província"};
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

        // Cabeçalho com cor PRETA nos títulos
        tabela.getTableHeader().setFont(FONT_TEXTO_NEGRITO);
        tabela.getTableHeader().setBackground(COR_PRINCIPAL);
        tabela.getTableHeader().setForeground(COR_TEXTO_CABECALHO); // Cor preta definida aqui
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

        JButton btnEditar   = criarBotao("Editar", COR_EDITAR, COR_BRANCO);
        JButton btnInativar = criarBotao("Inativar", COR_ALERTA, COR_BRANCO);
        rodape.add(btnEditar);
        rodape.add(btnInativar);
        add(rodape, BorderLayout.SOUTH);

        // ---- AÇÕES ----
        btnNovo.addActionListener(e -> abrirFormulario(null));
        btnPesq.addActionListener(e -> carregarTabela(txtPesquisa.getText()));
        txtPesquisa.addActionListener(e -> carregarTabela(txtPesquisa.getText()));
        btnEditar.addActionListener(e -> editarSelecionado());
        btnInativar.addActionListener(e -> inativarSelecionado());
    }

    private void carregarTabela(String termo) {
        modeloTabela.setRowCount(0);
        List<Medico> lista = ctrl.pesquisar(termo);
        for (Medico m : lista) {
            modeloTabela.addRow(new Object[]{
                    m.getId(), m.getNome(), m.getNumeroOm(),
                    m.getEspecialidade(), m.getTelefone(), m.getProvincia()
            });
        }
    }

    private void editarSelecionado() {
        int l = tabela.getSelectedRow();
        if (l < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um médico.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        abrirFormulario(ctrl.buscarPorId((int) modeloTabela.getValueAt(l, 0)));
    }

    private void inativarSelecionado() {
        int l = tabela.getSelectedRow();
        if (l < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um médico.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (ctrl.inativar((int) modeloTabela.getValueAt(l, 0))) carregarTabela(txtPesquisa.getText());
    }

    private void abrirFormulario(Medico m) {
        boolean novo = (m == null);
        if (novo) m = new Medico();
        final Medico med = m;

        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                novo ? "Novo Médico" : "Editar Médico", true);
        dlg.setSize(480, 400);
        dlg.setLocationRelativeTo(this);
        dlg.setBackground(COR_FUNDO);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COR_FUNDO);
        form.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        // Campos estilizados
        JTextField fNome   = campo(med.getNome());
        JTextField fOM     = campo(med.getNumeroOm());

        JComboBox<String> fEsp  = new JComboBox<>(ESPECIALIDADES);
        estilizarComboBox(fEsp);
        if (med.getEspecialidade() != null) fEsp.setSelectedItem(med.getEspecialidade());

        JTextField fTel    = campo(med.getTelefone());
        JTextField fEmail  = campo(med.getEmail());

        JComboBox<String> fProv = new JComboBox<>(PROVINCIAS);
        estilizarComboBox(fProv);
        if (med.getProvincia() != null) fProv.setSelectedItem(med.getProvincia());

        int linha = 0;
        adicionarCampo(form, g, linha++, "Nome completo *", fNome);
        adicionarCampo(form, g, linha++, "N. Ordem dos Médicos *", fOM);
        adicionarCampo(form, g, linha++, "Especialidade *", fEsp);
        adicionarCampo(form, g, linha++, "Telefone (+244...)", fTel);
        adicionarCampo(form, g, linha++, "E-mail", fEmail);
        adicionarCampo(form, g, linha++, "Província", fProv);

        JButton btnSalvar = criarBotao("Salvar", COR_SUCESSO, COR_BRANCO);
        btnSalvar.setFont(FONT_SUBTITULO);
        g.gridx = 0; g.gridy = linha; g.gridwidth = 2;
        g.insets = new Insets(20, 8, 8, 8);
        g.anchor = GridBagConstraints.CENTER;
        form.add(btnSalvar, g);

        dlg.add(new JScrollPane(form));
        btnSalvar.addActionListener(e -> {
            med.setNome(fNome.getText().trim());
            med.setNumeroOm(fOM.getText().trim().toUpperCase());
            med.setEspecialidade((String) fEsp.getSelectedItem());
            med.setTelefone(fTel.getText().trim());
            med.setEmail(fEmail.getText().trim());
            med.setProvincia((String) fProv.getSelectedItem());
            boolean ok = novo ? ctrl.salvar(med) : ctrl.atualizar(med);
            if (ok) {
                dlg.dispose();
                carregarTabela(txtPesquisa.getText());
                JOptionPane.showMessageDialog(this, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        dlg.setVisible(true);
    }

    // ---- Métodos Auxiliares Estilizados ----
    private JTextField campo(String v) {
        JTextField f = new JTextField(22);
        f.setFont(FONT_TEXTO);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        f.setBackground(COR_BRANCO);
        if(v != null) f.setText(v);
        return f;
    }

    private void estilizarComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_TEXTO);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        combo.setBackground(COR_BRANCO);
        combo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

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
        b.setPreferredSize(new Dimension(110, 36));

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