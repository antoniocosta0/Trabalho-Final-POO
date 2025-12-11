package view;

import model.*;
import service.GerenciadorExames;
import util.CalculaMediaExame;
import util.CalculaMediaPorTipo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame implements ActionListener {

    private GerenciadorExames ger;

    // botões (8a, 8b, 8c, 8d, 8e)
    private JButton btListar, btCadastrar, btBuscar, btEstatisticas, btSalvar;

    // Campos de entrada para paciente e exame
    private JTextField tfNome, tfCpf, tfTelefone, tfNascimento;
    private JComboBox<String> cbSexo; // escolha entre masculino e feminino

    private JComboBox<String> cbTipoExame;
    private JTextField tfDataExame, tfValor;

    private JTextArea areaTexto;

    public TelaPrincipal(GerenciadorExames ger) {
        super("Sistema de Exames Laboratoriais");
        this.ger = ger;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);

        Container cp = getContentPane();

        cp.setLayout(new BorderLayout());

        JPanel topo = new JPanel();
        topo.setLayout(new FlowLayout());

        btListar = new JButton("Listar exames");
        btCadastrar = new JButton("Limpar cadastro");
        btBuscar = new JButton("Buscar por CPF");
        btEstatisticas = new JButton("Estatísticas");
        btSalvar = new JButton("Salvar Exame");

        topo.add(btListar);
        topo.add(btCadastrar);
        topo.add(btBuscar);
        topo.add(btEstatisticas);
        topo.add(btSalvar);


        btListar.addActionListener(this);
        btCadastrar.addActionListener(this);
        btBuscar.addActionListener(this);
        btEstatisticas.addActionListener(this);
        btSalvar.addActionListener(this);

        cp.add(topo, BorderLayout.NORTH);

        // Painel de cadsatro 

        JPanel painel = new JPanel(new GridLayout(11, 2, 5, 5));
        painel.setBorder(BorderFactory.createTitledBorder("Cadastro"));

        tfNome = new JTextField();
        tfCpf = new JTextField();
        tfTelefone = new JTextField();
        tfNascimento = new JTextField();
        cbSexo = new JComboBox<>(new String[]{"Masculino", "Feminino"});

        cbTipoExame = new JComboBox<>(new String[]{"Sangue", "Urina"});
        tfDataExame = new JTextField();
        tfValor = new JTextField();

        painel.add(new JLabel("Nome do Paciente:"));
        painel.add(tfNome);

        painel.add(new JLabel("CPF:"));
        painel.add(tfCpf);

        painel.add(new JLabel("Telefone:"));
        painel.add(tfTelefone);

        painel.add(new JLabel("Sexo:"));
        painel.add(cbSexo);

        painel.add(new JLabel("Nascimento (DD/MM/AAAA):"));
        painel.add(tfNascimento);

        painel.add(new JLabel("Tipo Exame:"));
        painel.add(cbTipoExame);

        painel.add(new JLabel("Data Exame (DD/MM/AAAA):"));
        painel.add(tfDataExame);

        painel.add(new JLabel("Valor Principal:"));
        painel.add(tfValor);

        cp.add(painel, BorderLayout.WEST);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        cp.add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btListar) {
            listar();
        } else if (e.getSource() == btCadastrar) {
            limparCampos();
        } else if (e.getSource() == btBuscar) {
            buscar();
        } else if (e.getSource() == btEstatisticas) {
            estatisticas();
        } else if (e.getSource() == btSalvar) {
            salvarExame();
        }
    }

    private void limparCampos() {
        tfNome.setText("");
        tfCpf.setText("");
        tfTelefone.setText("");
        tfNascimento.setText("");
        tfDataExame.setText("");
        tfValor.setText("");
        areaTexto.setText("Campos limpos.");
    }

    private Paciente obterPaciente() {

        String cpf = tfCpf.getText();

        Paciente existente = ger.buscarPorCpf(cpf);
        if (existente != null) return existente;

        String nome = tfNome.getText();
        String telefone = tfTelefone.getText();
        boolean sexo = cbSexo.getSelectedItem().equals("Masculino");

        String[] nasc = tfNascimento.getText().split("/");
        Data dataNasc = new Data(
                Integer.parseInt(nasc[0]),
                Integer.parseInt(nasc[1]),
                Integer.parseInt(nasc[2])
        );

        Paciente novo = new Paciente(nome, cpf, telefone, sexo, dataNasc);
        ger.adicionarPaciente(novo);
        return novo;
    }

    private void salvarExame() {
        try {
            Paciente pac = obterPaciente();

            String[] d = tfDataExame.getText().split("/");
            Data dataExame = new Data(
                    Integer.parseInt(d[0]),
                    Integer.parseInt(d[1]),
                    Integer.parseInt(d[2])
            );

            double valor = Double.parseDouble(tfValor.getText());
            String tipo = (String) cbTipoExame.getSelectedItem();

            if (tipo.equals("Sangue")) {
                ger.adicionar(new ExameSangue(pac, dataExame, valor));
            } else {
                ger.adicionar(new ExameUrina(pac, dataExame, valor));
            }

            JOptionPane.showMessageDialog(this, "Exame cadastrado!");
            limparCampos();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar. Dados inválidos.");
        }
    }

    private void listar() {
        areaTexto.setText("");

        for (Exame e : ger.getExames()) {
            areaTexto.append(e.toString() + "\n");
        }
    }

    private void buscar() {
        String cpf = JOptionPane.showInputDialog("CPF do paciente:");
        if (cpf == null) return;

        areaTexto.setText("");

        for (Exame e : ger.getExames()) {
            if (e.getPaciente().getCpf().equals(cpf)) {
                areaTexto.append(e.toString() + "\n");
            }
        }

        if (areaTexto.getText().isEmpty()) {
            areaTexto.setText("Nenhum exame encontrado para CPF: " + cpf);
        }
    }

    private void estatisticas() {

    String cpf = JOptionPane.showInputDialog("CPF do paciente para estatísticas:");

    if (cpf == null) return;

    Paciente pac = ger.buscarPorCpf(cpf);

    if (pac == null) {
        areaTexto.setText("Paciente não encontrado!");
        return;
    }

    areaTexto.setText("");

    long qtdSangue = ger.getExames().stream()
            .filter(e -> e.getPaciente().getCpf().equals(cpf) && e.getTipo() == TipoExame.SANGUE)
            .count();

    long qtdUrina = ger.getExames().stream()
            .filter(e -> e.getPaciente().getCpf().equals(cpf) && e.getTipo() == TipoExame.URINA)
            .count();

    CalculaMediaExame calcSangue = new CalculaMediaPorTipo(TipoExame.SANGUE, pac);
    double mediaSangue = ger.media(calcSangue);

    CalculaMediaExame calcUrina = new CalculaMediaPorTipo(TipoExame.URINA, pac);
    double mediaUrina = ger.media(calcUrina);

    areaTexto.append("=== Estatísticas do Paciente ===\n");
    areaTexto.append("Paciente: " + pac.getNome() + "\n");
    areaTexto.append("CPF: " + pac.getCpf() + "\n\n");

    areaTexto.append("Exames de Sangue: " + qtdSangue + "\n");
    areaTexto.append("Exames de Urina: " + qtdUrina + "\n\n");

    areaTexto.append(String.format("Média Glicose (Sangue): %.2f\n", mediaSangue));
    areaTexto.append(String.format("Média Proteínas (Urina): %.2f\n", mediaUrina));
}


}
