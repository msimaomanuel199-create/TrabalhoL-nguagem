package view;

import controller.MedicoController;
import model.Medico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MedicoView extends JPanel {

    private final MedicoController ctrl = new MedicoController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtPesquisa;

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
        setBackground(new Color(0xF4F6F8));
        construir();
        carregarTabela("");
    }

    private void construir() {
        JPanel topo = new JPanel(new BorderLayout(10,0));
        topo.setBackground(Color.WHITE);
        topo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10,16,10,16)));

        JLabel titulo = new JLabel("Gestao de Medicos");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(new Color(0x1A3A5C));
        topo.add(titulo, BorderLayout.WEST);

        JPanel dir = new JPanel(new FlowLayout(FlowLayout.RIGHT,8,0));
        dir.setBackground(Color.WHITE);
        txtPesquisa = new JTextField(18);
        JButton btnPesq = new JButton("Pesquisar");
        JButton btnNovo = criarBotao("+ Novo Medico", new Color(0x1A3A5C), Color.WHITE);
        dir.add(new JLabel("Pesquisar:")); dir.add(txtPesquisa);
        dir.add(btnPesq); dir.add(Box.createHorizontalStrut(10)); dir.add(btnNovo);
        topo.add(dir, BorderLayout.EAST);
        add(topo, BorderLayout.NORTH);

        String[] cols = {"ID","Nome","N. Ordem Medicos","Especialidade","Telefone","Provincia"};
        modeloTabela = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(28);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(new Color(0x1A3A5C));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.setSelectionBackground(new Color(0xD6E4F0));
        tabela.getColumnModel().getColumn(0).setMaxWidth(50);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT,8,8));
        rodape.setBackground(Color.WHITE);
        rodape.setBorder(BorderFactory.createMatteBorder(1,0,0,0,Color.LIGHT_GRAY));
        JButton btnEditar   = criarBotao("Editar",    new Color(0x2980B9), Color.blue);
        JButton btnInativar = criarBotao("Inactivar", new Color(0xC0392B), Color.blue);
        rodape.add(btnEditar); rodape.add(btnInativar);
        add(rodape, BorderLayout.SOUTH);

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
        if (l < 0) { JOptionPane.showMessageDialog(this,"Seleccione um medico."); return; }
        abrirFormulario(ctrl.buscarPorId((int) modeloTabela.getValueAt(l,0)));
    }

    private void inativarSelecionado() {
        int l = tabela.getSelectedRow();
        if (l < 0) { JOptionPane.showMessageDialog(this,"Seleccione um medico."); return; }
        if (ctrl.inativar((int) modeloTabela.getValueAt(l,0))) carregarTabela(txtPesquisa.getText());
    }

    private void abrirFormulario(Medico m) {
        boolean novo = (m == null);
        if (novo) m = new Medico();
        final Medico med = m;

        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                novo ? "Novo Medico" : "Editar Medico", true);
        dlg.setSize(460, 360);
        dlg.setLocationRelativeTo(this);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(16,24,16,24));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,5,6,5); g.fill = GridBagConstraints.HORIZONTAL;

        JTextField fNome   = campo(med.getNome());
        JTextField fOM     = campo(med.getNumeroOm());
        JComboBox<String> fEsp  = new JComboBox<>(ESPECIALIDADES);
        if (med.getEspecialidade() != null) fEsp.setSelectedItem(med.getEspecialidade());
        JTextField fTel    = campo(med.getTelefone());
        JTextField fEmail  = campo(med.getEmail());
        JComboBox<String> fProv = new JComboBox<>(PROVINCIAS);
        if (med.getProvincia() != null) fProv.setSelectedItem(med.getProvincia());

        int linha = 0;
        adicionarCampo(form, g, linha++, "Nome completo *", fNome);
        adicionarCampo(form, g, linha++, "N. Ordem dos Medicos *", fOM);
        adicionarCampo(form, g, linha++, "Especialidade *", fEsp);
        adicionarCampo(form, g, linha++, "Telefone (+244...)", fTel);
        adicionarCampo(form, g, linha++, "E-mail", fEmail);
        adicionarCampo(form, g, linha++, "Provincia", fProv);

        JButton btnSalvar = criarBotao("Salvar", new Color(0x1A3A5C), Color.WHITE);
        g.gridx=0; g.gridy=linha; g.gridwidth=2; g.insets=new Insets(14,5,5,5);
        form.add(btnSalvar, g);

        dlg.add(form);
        btnSalvar.addActionListener(e -> {
            med.setNome(fNome.getText().trim());
            med.setNumeroOm(fOM.getText().trim().toUpperCase());
            med.setEspecialidade((String) fEsp.getSelectedItem());
            med.setTelefone(fTel.getText().trim());
            med.setEmail(fEmail.getText().trim());
            med.setProvincia((String) fProv.getSelectedItem());
            boolean ok = novo ? ctrl.salvar(med) : ctrl.atualizar(med);
            if (ok) { dlg.dispose(); carregarTabela(txtPesquisa.getText()); }
        });
        dlg.setVisible(true);
    }

    private JTextField campo(String v) { JTextField f = new JTextField(20); if(v!=null) f.setText(v); return f; }
    private void adicionarCampo(JPanel p, GridBagConstraints g, int linha, String label, Component comp) {
        g.gridx=0; g.gridy=linha; g.gridwidth=1; g.weightx=0; p.add(new JLabel(label+":"),g);
        g.gridx=1; g.weightx=1; p.add(comp,g);
    }
    private JButton criarBotao(String t, Color bg, Color fg) {
        JButton b = new JButton(t); b.setBackground(bg); b.setForeground(fg);
        b.setFont(new Font("Arial",Font.BOLD,13)); b.setCursor(new Cursor(Cursor.HAND_CURSOR)); b.setFocusPainted(false); return b;
    }
}
