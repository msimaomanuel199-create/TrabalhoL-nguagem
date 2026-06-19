package view;

import controller.PacienteController;
import model.Paciente;
import util.DataUtil;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PacienteView extends JPanel {

    private final PacienteController ctrl = new PacienteController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtPesquisa;

    // Paleta de cores moderna e harmoniosa
    private static final Color COR_PRINCIPAL = new Color(26, 58, 92);       // Azul escuro
    private static final Color COR_PRINCIPAL_CLARA = new Color(41, 78, 121);
    private static final Color COR_SECUNDARIA = new Color(214, 228, 240);    // Azul claro suave
    private static final Color COR_FUNDO = new Color(245, 247, 250);         // Fundo geral
    private static final Color COR_BRANCO = Color.WHITE;
    private static final Color COR_CINZA_CLARO = new Color(230, 230, 230);
    private static final Color COR_CINZA_TEXTO = new Color(85, 85, 85);
    private static final Color COR_SUCESSO = new Color(39, 174, 96);
    private static final Color COR_ALERTA = new Color(192, 57, 43);
    private static final Color COR_EDITAR = new Color(41, 128, 185);
    private static final Color COR_TEXTO_CABECALHO = new Color(20, 20, 20); // Cor escura para os títulos da tabela

    // Fontes padronizadas
    private static final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TEXTO = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TEXTO_NEGRITO = new Font("Segoe UI", Font.BOLD, 14);

    private static final String[] PROVINCIAS = {
            "Bengo","Benguela","Bie","Cabinda","Cunene","Cuando Cubango",
            "Cuanza Norte","Cuanza Sul","Huambo","Huila","Kwanza Norte",
            "Kwanza Sul","Luanda","Lunda Norte","Lunda Sul","Malanje",
            "Moxico","Namibe","Uige","Zaire"
    };

    private static final String[] TIPOS_SANGUINEOS = {"A+","A-","B+","B-","AB+","AB-","O+","O-"};

    public PacienteView() {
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

        JLabel titulo = new JLabel("Gestão de Pacientes");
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
        txtPesquisa.putClientProperty("JTextField.placeholderText", "Nome ou Bilhete de Identidade...");
        txtPesquisa.setFont(FONT_TEXTO);
        txtPesquisa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        barraDir.add(txtPesquisa);

        JButton btnPesquisar = criarBotao("Pesquisar", COR_PRINCIPAL, COR_BRANCO);
        barraDir.add(btnPesquisar);
        barraDir.add(Box.createHorizontalStrut(12));

        JButton btnNovo = criarBotao("+ Novo Paciente", COR_SUCESSO, COR_BRANCO);
        barraDir.add(btnNovo);

        topo.add(barraDir, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        // ---- TABELA ----
        String[] colunas = {"ID","Nome","BI","Sexo","Telefone","Província","Tipo Sang."};
        modeloTabela = new DefaultTableModel(colunas, 0) {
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

        // Cabeçalho da tabela com cor de texto alterada para aparecer bem
        tabela.getTableHeader().setFont(FONT_TEXTO_NEGRITO);
        tabela.getTableHeader().setBackground(COR_PRINCIPAL);
        tabela.getTableHeader().setForeground(COR_TEXTO_CABECALHO); // Agora cor escura, visível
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
        btnPesquisar.addActionListener(e -> carregarTabela(txtPesquisa.getText()));
        txtPesquisa.addActionListener(e -> carregarTabela(txtPesquisa.getText()));
        btnEditar.addActionListener(e -> editarSelecionado());
        btnInativar.addActionListener(e -> inativarSelecionado());
    }

    private void carregarTabela(String termo) {
        modeloTabela.setRowCount(0);
        List<Paciente> lista = ctrl.pesquisar(termo);
        for (Paciente p : lista) {
            modeloTabela.addRow(new Object[]{
                    p.getId(), p.getNome(), p.getBi(), p.getSexo(),
                    p.getTelefone(), p.getProvincia(), p.getTipoSanguineo()
            });
        }
    }

    private void editarSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um paciente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) modeloTabela.getValueAt(linha, 0);
        abrirFormulario(ctrl.buscarPorId(id));
    }

    private void inativarSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um paciente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) modeloTabela.getValueAt(linha, 0);
        if (ctrl.inativar(id)) carregarTabela(txtPesquisa.getText());
    }

    private void abrirFormulario(Paciente p) {
        boolean novo = (p == null);
        if (novo) p = new Paciente();
        final Paciente pac = p;

        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                novo ? "Novo Paciente" : "Editar Paciente", true);
        dlg.setSize(540, 600);
        dlg.setLocationRelativeTo(this);
        dlg.setBackground(COR_FUNDO);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COR_FUNDO);
        form.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        // Componentes do formulário estilizados
        JTextField fNome      = campo(pac.getNome());
        JTextField fBI        = campo(pac.getBi());
        JTextField fDataNasc  = campo(DataUtil.formatar(pac.getDataNascimento()));
        JComboBox<String> fSexo = new JComboBox<>(new String[]{"M","F"});
        estilizarComboBox(fSexo);
        if (pac.getSexo() != null) fSexo.setSelectedItem(pac.getSexo());

        JTextField fTelefone  = campo(pac.getTelefone());
        JTextField fEmail     = campo(pac.getEmail());

        JComboBox<String> fProv = new JComboBox<>(PROVINCIAS);
        estilizarComboBox(fProv);
        if (pac.getProvincia() != null) fProv.setSelectedItem(pac.getProvincia());

        JTextField fMunicipio = campo(pac.getMunicipio());
        JTextField fBairro    = campo(pac.getBairro());

        JComboBox<String> fSang = new JComboBox<>(TIPOS_SANGUINEOS);
        estilizarComboBox(fSang);
        if (pac.getTipoSanguineo() != null) fSang.setSelectedItem(pac.getTipoSanguineo());

        JTextArea fAlergias   = new JTextArea(3, 22);
        fAlergias.setFont(FONT_TEXTO);
        fAlergias.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        fAlergias.setLineWrap(true);
        fAlergias.setWrapStyleWord(true);
        if (pac.getAlergias() != null) fAlergias.setText(pac.getAlergias());
        JScrollPane scrollAlergias = new JScrollPane(fAlergias);
        scrollAlergias.setBorder(BorderFactory.createEmptyBorder());

        int linha = 0;
        adicionarCampo(form, g, linha++, "Nome completo *", fNome);
        adicionarCampo(form, g, linha++, "Bilhete de Identidade", fBI);
        adicionarCampo(form, g, linha++, "Data nasc. (dd/MM/yyyy)", fDataNasc);
        adicionarCampo(form, g, linha++, "Sexo *", fSexo);
        adicionarCampo(form, g, linha++, "Telefone (+244...)", fTelefone);
        adicionarCampo(form, g, linha++, "E-mail", fEmail);
        adicionarCampo(form, g, linha++, "Província *", fProv);
        adicionarCampo(form, g, linha++, "Município", fMunicipio);
        adicionarCampo(form, g, linha++, "Bairro", fBairro);
        adicionarCampo(form, g, linha++, "Tipo sanguíneo", fSang);
        adicionarCampo(form, g, linha++, "Alergias conhecidas", scrollAlergias);

        JButton btnSalvar = criarBotao("Salvar Dados", COR_SUCESSO, COR_BRANCO);
        btnSalvar.setFont(FONT_SUBTITULO);
        g.gridx = 0; g.gridy = linha; g.gridwidth = 2;
        g.insets = new Insets(20, 8, 8, 8);
        g.anchor = GridBagConstraints.CENTER;
        form.add(btnSalvar, g);

        dlg.add(new JScrollPane(form));
        btnSalvar.addActionListener(e -> {
            pac.setNome(fNome.getText().trim());
            pac.setBi(fBI.getText().trim());
            pac.setDataNascimento(DataUtil.parseData(fDataNasc.getText()));
            pac.setSexo((String) fSexo.getSelectedItem());
            pac.setTelefone(fTelefone.getText().trim());
            pac.setEmail(fEmail.getText().trim());
            pac.setProvincia((String) fProv.getSelectedItem());
            pac.setMunicipio(fMunicipio.getText().trim());
            pac.setBairro(fBairro.getText().trim());
            pac.setTipoSanguineo((String) fSang.getSelectedItem());
            pac.setAlergias(fAlergias.getText().trim());

            boolean ok = novo ? ctrl.salvar(pac) : ctrl.atualizar(pac);
            if (ok) {
                dlg.dispose();
                carregarTabela(txtPesquisa.getText());
                JOptionPane.showMessageDialog(this, "Operação realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        dlg.setVisible(true);
    }

    // ---- Auxiliares Estilizados ----
    private JTextField campo(String valor) {
        JTextField f = new JTextField(22);
        f.setFont(FONT_TEXTO);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA_CLARO, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        f.setBackground(COR_BRANCO);
        if (valor != null) f.setText(valor);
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