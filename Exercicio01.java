import javax.swing.JOptionPane;

public class Exercicio01 {
    public static void main(String[] args) {
        String continuarCadastro = "s";

        while(continuarCadastro.equals("s")){
            String nome = JOptionPane.showInputDialog("Digite o nome da pessoa");
            int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade da pessoa"));
            Double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura da pessoa"));
            Boolean estuda = Boolean.parseBoolean(JOptionPane.showInputDialog("A pessoa estuda? (true/false)"));

            JOptionPane.showMessageDialog(null,
             "Nome: " + nome +
            "\nIdade: " + idade +
            "\naltura: " + altura +
            "\nEstuda: " + estuda);

            continuarCadastro = JOptionPane.showInputDialog("Deseja cadastrar outra pessoa? (s/n)");

            if (continuarCadastro.equals("n")) {
                JOptionPane.showMessageDialog(null, "Encerrando o cadastro de pessoas.");
            }
        }
    }
}