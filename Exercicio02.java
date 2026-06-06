import javax.swing.JOptionPane;

public class Exercicio02 {
    public static void main(String[] args) {
        String continuar = "s";
        while(continuar.equals("s")){
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro"));
            double numeroDouble = Double.parseDouble(JOptionPane.showInputDialog("Digite um número decimal"));

            int dobro = numero * 2;
            double metade = numeroDouble / 2.0;

            if (numero > 0) {
                JOptionPane.showMessageDialog(null, "O número é positivo.");
            } else if (numero < 0) {
                JOptionPane.showMessageDialog(null, "O número é negativo.");
            } else {
                JOptionPane.showMessageDialog(null, "O número é zero.");
            }

            if (numeroDouble > 100) {
                JOptionPane.showMessageDialog(null, "O número decimal é maior que 100.");
            } else if (numeroDouble < 100) {
                JOptionPane.showMessageDialog(null, "O número decimal é menor que 100.");
            } else {
                JOptionPane.showMessageDialog(null, "O número decimal é igual a 100.");
            }

            JOptionPane.showMessageDialog(null,
             "Número: " + numero +
            "\nDobro: " + dobro +
            "\nMetade: " + metade);

            continuar = JOptionPane.showInputDialog("Deseja calcular para outro número? (s/n)");

            if (continuar == "n") {
                JOptionPane.showMessageDialog(null, "Encerrando o programa.");
            } 
        }
    }
}