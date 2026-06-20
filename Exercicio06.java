import javax.swing.JOptionPane;

public class Exercicio06 {
    public void executar() {
        evento();
    }

private void evento() {
    String eventoString = "Role Ultra Foda Master";
    int ingressosDisponiveis = 100;
    int ingressosVendidos = 67;
    int ingressosRestantes = ingressosDisponiveis - ingressosVendidos;
    JOptionPane.showMessageDialog(null,eventoString + "\nIngressos Disponiveis: " + ingressosDisponiveis + "\nIngressos Vendidos: " + ingressosVendidos + "\nIngressos Restantes" + ingressosRestantes );
}
}

/*
 * 3. Criar uma classe chamada Exercicio03.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar uma variável String para o nome de um evento.
 * - Criar uma variável int para a quantidade de ingressos disponíveis.
 * - Criar uma variável int para a quantidade de ingressos vendidos.
 * - Calcular quantos ingressos ainda restam.
 * - Apresentar no console:
 * a) nome do evento
 * b) quantidade disponível inicialmente
 * c) quantidade vendida
 * d) quantidade restante
 * 
 */