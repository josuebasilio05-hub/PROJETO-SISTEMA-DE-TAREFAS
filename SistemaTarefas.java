import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// Classe abstrata
abstract class Tarefa {
    private String titulo;
    private boolean concluida;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        this.concluida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void concluir() {
        concluida = true;
    }

    public abstract String exibirDetalhes();
}

// Herança
class TarefaProva extends Tarefa {
    private String disciplina;

    public TarefaProva(String titulo, String disciplina) {
        super(titulo);
        this.disciplina = disciplina;
    }

    @Override
    public String exibirDetalhes() {
        return "[PROVA] " + getTitulo() +
                " - " + disciplina +
                (isConcluida() ? " (Concluída)" : " (Pendente)");
    }
}

// Herança
class TarefaTrabalho extends Tarefa {
    private String materia;

    public TarefaTrabalho(String titulo, String materia) {
        super(titulo);
        this.materia = materia;
    }

    @Override
    public String exibirDetalhes() {
        return "[TRABALHO] " + getTitulo() +
                " - " + materia +
                (isConcluida() ? " (Concluída)" : " (Pendente)");
    }
}

public class SistemaTarefas extends JFrame {

    private JTextField txtTitulo;
    private JTextField txtMateria;
    private JComboBox<String> cbTipo;
    private JTextArea area;

    private ArrayList<Tarefa> tarefas = new ArrayList<>();

    public SistemaTarefas() {

        setTitle("Gerenciador de Tarefas");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(4, 2, 5, 5));

        painel.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        painel.add(txtTitulo);

        painel.add(new JLabel("Matéria/Disciplina:"));
        txtMateria = new JTextField();
        painel.add(txtMateria);

        painel.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>();
        cbTipo.addItem("Prova");
        cbTipo.addItem("Trabalho");
        painel.add(cbTipo);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnListar = new JButton("Listar");

        painel.add(btnCadastrar);
        painel.add(btnListar);

        add(painel, BorderLayout.NORTH);

        area = new JTextArea();
        area.setEditable(false);

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();

        JButton btnConcluir = new JButton("Concluir");
        JButton btnExcluir = new JButton("Excluir");

        painelBotoes.add(btnConcluir);
        painelBotoes.add(btnExcluir);

        add(painelBotoes, BorderLayout.SOUTH);

        // CADASTRAR
        btnCadastrar.addActionListener(e -> {

            try {

                String titulo = txtTitulo.getText().trim();
                String materia = txtMateria.getText().trim();

                if (titulo.isEmpty() || materia.isEmpty()) {
                    throw new Exception("Preencha todos os campos.");
                }

                Tarefa tarefa;

                if (cbTipo.getSelectedItem().equals("Prova")) {
                    tarefa = new TarefaProva(titulo, materia);
                } else {
                    tarefa = new TarefaTrabalho(titulo, materia);
                }

                tarefas.add(tarefa);

                JOptionPane.showMessageDialog(
                        this,
                        "Tarefa cadastrada com sucesso!"
                );

                txtTitulo.setText("");
                txtMateria.setText("");

                atualizarLista();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // LISTAR
        btnListar.addActionListener(e -> atualizarLista());

        // CONCLUIR
        btnConcluir.addActionListener(e -> {

            if (tarefas.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não há tarefas cadastradas."
                );
                return;
            }

            try {

                String indice = JOptionPane.showInputDialog(
                        "Digite o número da tarefa:"
                );

                if (indice == null) {
                    return;
                }

                int pos = Integer.parseInt(indice);

                if (pos < 0 || pos >= tarefas.size()) {
                    throw new Exception();
                }

                tarefas.get(pos).concluir();

                JOptionPane.showMessageDialog(
                        this,
                        "Tarefa concluída!"
                );

                atualizarLista();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Número inválido."
                );
            }
        });

        // EXCLUIR
        btnExcluir.addActionListener(e -> {

            if (tarefas.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Não há tarefas cadastradas."
                );
                return;
            }

            try {

                String indice = JOptionPane.showInputDialog(
                        "Digite o número da tarefa para excluir:"
                );

                if (indice == null) {
                    return;
                }

                int pos = Integer.parseInt(indice);

                if (pos < 0 || pos >= tarefas.size()) {
                    throw new Exception();
                }

                tarefas.remove(pos);

                JOptionPane.showMessageDialog(
                        this,
                        "Tarefa removida com sucesso!"
                );

                atualizarLista();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Número inválido."
                );
            }
        });

        setVisible(true);
    }

    private void atualizarLista() {

        area.setText("");

        if (tarefas.isEmpty()) {
            area.setText("Nenhuma tarefa cadastrada.");
            return;
        }

        for (int i = 0; i < tarefas.size(); i++) {

            area.append(
                    i + " - " +
                    tarefas.get(i).exibirDetalhes() +
                    "\n"
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new SistemaTarefas());
    }
}