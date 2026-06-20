import javax.swing.JOptionPane;

public class Exercicio05 {
  public void executar() {
    biblioteca();
  }

  private void biblioteca() {
    String livro = "Manifesto do Vibe Code";
    String autor = "Thiago Finch";
    int paginas = 3;
    double avaliação = 2.50;
    boolean lido = true;
    char classificacao = 'S';
    JOptionPane.showMessageDialog(null, livro + "\n" + autor + "\n" + paginas + "\n" + avaliação + "\n" + lido + "\n+" +  classificacao + "\n");
  }
}
