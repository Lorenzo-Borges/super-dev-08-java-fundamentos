import javax.swing.JOptionPane;

public class Exercicios {
  public void executar() {
    tratamentoUsuario();
  }

  private static void parqueDiversao(){
    String parqueString = "Parque do Zé";
    String brinquedoString = "Roda Gigante";
    int idadeMinima = 8;

    int inputIdade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade de quem vai entrar no brinquedo?"));
    if (inputIdade < 8)JOptionPane.showMessageDialog(null, "Vai entrar não bro");
    else JOptionPane.showMessageDialog(null, "ta liberado brother");

    int resultados = inputIdade + idadeMinima;
    String.valueOf(resultados);

    int resultadoDivisao = inputIdade / idadeMinima;
    String.valueOf(resultadoDivisao);

    int resultadoModulo = inputIdade % idadeMinima;
    String.valueOf(resultados);

    JOptionPane.showMessageDialog(null,"Nome do parque " + parqueString + "\nBrinquedo " + brinquedoString + "\nsua idade somado, dividido e o modulo da idade minima é isso ai(sla pq fiz esse calculo) " + "\nSoma " + resultados + "\nDivisão " + resultadoDivisao + "\nModulo " + resultadoModulo);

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

  private void evento() {
    String eventoString = "Role Ultra Foda Master";
    int ingressosDisponiveis = 100;
    int ingressosVendidos = 67;
    int ingressosRestantes = ingressosDisponiveis - ingressosVendidos;
    JOptionPane.showMessageDialog(null,eventoString + "\nIngressos Disponiveis: " + ingressosDisponiveis + "\nIngressos Vendidos: " + ingressosVendidos + "\nIngressos Restantes" + ingressosRestantes );
}

private void livrosAlunos() {
  String nomeAluno = JOptionPane.showInputDialog("Digite o nome do aluno");
  String nomeLivro = JOptionPane.showInputDialog("Digite o nome do livro");

}

private void criancada() {
  String nomeCrianca = JOptionPane.showInputDialog("Fala o nome dessa porra ai");
  String idadeCrianca = JOptionPane.showInputDialog("Agora manda a idade dessa desgraça");
  int idadeCriancaInt = Integer.parseInt(idadeCrianca);
  String podeBrincar = "";
  
  if (idadeCriancaInt < 10) {podeBrincar = "Vaza daqui meo!";}
  else {podeBrincar = "Pode entrar cria.";}

  JOptionPane.showMessageDialog(null, "Nome: " + nomeCrianca + "\nIdade: " + idadeCrianca + "\nPode brincar? " + podeBrincar);
}

private void moradia() { 
  String morador = JOptionPane.showInputDialog("Digite o nome do morador");
  double kwh = Double.parseDouble(JOptionPane.showInputDialog("digite o gasto energetico"));
  String classificacao = "";
  if (kwh < 100) {
    classificacao = "Gasto baixo";
   } else if (kwh > 100 && kwh < 300) {
      classificacao = "Gasto controlado";
    } else {classificacao = "Gasto controlado";}
  
  JOptionPane.showMessageDialog(null, "Morador: " + morador + "\nGasto Energetico: " + kwh + "\nCalssificação do gasto: " + classificacao);
  }

  private void museu() {
    String visitante = JOptionPane.showInputDialog("Digite o nome do visitante");
    int setor =  Integer.parseInt(JOptionPane.showInputDialog("""
            1 - Historia
            2 - Tecnologia
            3 - Artes
            4 - Ciencia
            """));

            switch (setor) {
              case 1:
                 JOptionPane.showMessageDialog(null, "Visitante: " + visitante + "\nSetor: Historia");
                break;

                case 2:
                 JOptionPane.showMessageDialog(null, "Visitante: " + visitante + "\nSetor: Tecnologia");
                break;

                case 3:
                 JOptionPane.showMessageDialog(null, "Visitante: " + visitante + "\nSetor: Artes");
                break;

                case 4:
                 JOptionPane.showMessageDialog(null, "Visitante: " + visitante + "\nSetor: Ciencia");
                break;
            
              default:
                 JOptionPane.showMessageDialog(null, "Opção invalida");
            }
  }

  private void tratamentoUsuario() {
  String nome = JOptionPane.showInputDialog("Digite o nome do inutil");
  String nomeTratado = nome.trim();
  if (nomeTratado.length() < 6) { JOptionPane.showMessageDialog(null, "Nome Invalido");}
  else { JOptionPane.showMessageDialog(null, "Nome Valido");
  }
  }


}



/*

* 8. Criar uma classe chamada Exercicio08.
* Criar o método main.
* 
* O que deve ser feito:
* - Solicitar um nome de usuário para cadastro.
* - Remover os espaços do começo e do fim.
* - Verificar se o nome de usuário possui pelo menos 6 caracteres.
 * - Verificar se o nome de usuário possui espaço no meio.
 * - Apresentar:
 * a) usuário original digitado
 * b) usuário tratado
 * c) quantidade de caracteres
 * d) se o usuário é válido ou inválido
 * 
 * 9. Criar uma classe chamada Exercicio09.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar um código de cupom.
 * - Verificar se o cupom começa com "PROMO".
 * - Verificar se o cupom contém a palavra "VIP".
 * - Verificar se o cupom termina com "2026".
 * - Apresentar uma mensagem dizendo se o cupom parece promocional ou não.
 * - A comparação deve ignorar letras maiúsculas e minúsculas.
 * 
 * 10. Criar uma classe chamada Exercicio10.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar uma mensagem de atendimento.
 * - Verificar se a mensagem contém a palavra "urgente".
 * - Verificar se a mensagem contém a palavra "cancelar".
 * - Se possuir "urgente", apresentar "Atendimento prioritário".
 * - Se possuir "cancelar", apresentar "Solicitação de cancelamento".
 * - Caso não possua nenhuma das palavras, apresentar "Atendimento comum".
 * - A comparação deve ignorar maiúsculas e minúsculas.
 * 
 * 11. Criar uma classe chamada Exercicio11.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar o nome completo de uma pessoa.
 * - Remover espaços do começo e do fim.
 * - Descobrir a posição do primeiro espaço.
 * - Separar o primeiro nome.
 * - Separar o restante do nome.
 * - Apresentar:
 * a) nome completo tratado
 * b) primeiro nome
 * c) restante do nome
 * d) quantidade total de caracteres
 * 
 * 12. Criar uma classe chamada Exercicio12.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar alturas de pessoas usando while.
 * - Continuar solicitando enquanto o usuário responder "sim".
 * - Após cada altura, perguntar se deseja continuar.
 * - Somar todas as alturas digitadas.
 * - Contar quantas alturas foram informadas.
 * - Ao final, apresentar:
 * a) quantidade de alturas informadas
 * b) soma das alturas
 * c) média das alturas
 * 
 * 13. Criar uma classe chamada Exercicio13.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um while para registrar 5 corridas de aplicativo.
 * - Para cada corrida, solicitar:
 * a) nome do passageiro
 * b) distância em quilômetros
 * c) tempo em minutos
 * - Classificar a corrida como curta, média ou longa.
 * - Considerar:
 * a) curta: até 5 km
 * b) média: acima de 5 km e até 15 km
 * c) longa: acima de 15 km
 * - Contar quantas corridas longas foram registradas.
 * - Ao final, apresentar a quantidade de corridas longas.
 * 
 * 14. Criar uma classe chamada Exercicio14.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um menu com while.
 * - O menu deve ter as opções:
 * 1 - Registrar visitante
 * 2 - Mostrar total de visitantes
 * 3 - Mostrar total de visitantes menores de idade
 * 4 - Sair
 * - Enquanto o usuário não escolher a opção 4, o menu deve continuar
 * aparecendo.
 * - Quando escolher 1:
 * - solicitar o nome do visitante
 * - solicitar a idade do visitante
 * - contar mais um visitante
 * - se for menor de idade, contar também como menor de idade
 * - Quando escolher 2, mostrar o total de visitantes.
 * - Quando escolher 3, mostrar o total de visitantes menores de idade.
 * - Quando escolher 4, encerrar o sistema.
 * - Para opção inválida, mostrar mensagem de erro.
 * 
 * 15. Criar uma classe chamada Exercicio15.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar a quantidade de minutos utilizados em uma ligação.
 * - Utilizar try/catch para tratar erro de conversão.
 * - Se o número for válido, calcular o valor da ligação considerando R$ 0,75
 * por minuto.
 * - Se o valor digitado for inválido, apresentar
 * "Quantidade de minutos inválida".
 * - Ao final, apresentar "Processamento finalizado".
 * 
 * 16. Criar uma classe chamada Exercicio16.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar a idade de 4 participantes.
 * - Utilizar for para repetir o cadastro.
 * - A idade deve ser maior que 0 e menor que 130.
 * - Enquanto a idade estiver inválida, pedir novamente.
 * - Utilizar try/catch para evitar erro caso o usuário digite texto.
 * - Ao final, apresentar uma mensagem informando que as idades foram
 * cadastradas.
 * 
 * 17. Criar uma classe chamada Exercicio17.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar a quantidade de alunos que participarão de uma excursão.
 * - Utilizar for para cadastrar essa quantidade.
 * - Para cada aluno, solicitar:
 * a) nome
 * b) idade
 * c) se possui autorização dos responsáveis
 * - Contar quantos alunos possuem autorização.
 * - Contar quantos alunos não possuem autorização.
 * - Ao final, apresentar:
 * a) quantidade autorizada
 * b) quantidade não autorizada
 * 
 * 18. Criar uma classe chamada Exercicio18.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Utilizar for para solicitar 6 distâncias percorridas em caminhadas.
 * - Somar todas as distâncias.
 * - Descobrir a maior distância.
 * - Descobrir a menor distância.
 * - Calcular a média das distâncias.
 * - Ao final, apresentar:
 * a) soma das distâncias
 * b) maior distância
 * c) menor distância
 * d) média das distâncias
 * 
 * 19. Criar uma classe chamada Exercicio19.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de String com 4 posições para nomes de jogos.
 * - Preencher manualmente as 4 posições do vetor.
 * - Alterar o nome do segundo jogo.
 * - Apresentar todos os jogos em uma única mensagem.
 * - Apresentar também a quantidade de jogos usando length.
 * 
 * 20. Criar uma classe chamada Exercicio20.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de String para armazenar 5 nomes de animais.
 * - Criar um vetor de int para armazenar 5 idades dos animais.
 * - Utilizar for para solicitar o nome e a idade de cada animal.
 * - Utilizar outro for para montar uma mensagem com todos os animais e suas
 * idades.
 * - Apresentar a mensagem final com JOptionPane.
 * 
 * 21. Criar uma classe chamada Exercicio21.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de String para armazenar 5 nomes de atletas.
 * - Criar um vetor de double para armazenar o tempo de prova de cada atleta.
 * - Utilizar for para preencher os dados.
 * - Utilizar outro for para apresentar:
 * a) nome do atleta
 * b) tempo de prova
 * c) se o tempo foi abaixo de 60 segundos ou maior/igual a 60 segundos
 * - Ao final, apresentar também o melhor tempo registrado.
 * 
 * 22. Criar uma classe chamada Exercicio22.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de String para armazenar 6 nomes de músicas.
 * - Solicitar os 6 nomes usando for.
 * - Depois solicitar uma música para pesquisa.
 * - Utilizar outro for para verificar se a música existe no vetor.
 * - Ao final, apresentar:
 * a) "Música encontrada" caso exista
 * b) "Música não encontrada" caso não exista
 * 
 * 23. Criar uma classe chamada Exercicio23.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de double para armazenar 7 notas de satisfação de clientes.
 * - Solicitar as notas usando for.
 * - Depois percorrer o vetor para descobrir:
 * a) maior nota
 * b) menor nota
 * c) média das notas
 * d) quantidade de notas maiores ou iguais a 8
 * - Ao final, apresentar os resultados.
 * 
 * 24. Criar uma classe chamada Exercicio24.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um vetor de String para armazenar 5 apelidos.
 * - Solicitar os apelidos usando for.
 * - Percorrer o vetor e contar:
 * a) quantos apelidos possuem mais de 8 caracteres
 * b) quantos apelidos começam com a letra "L", ignorando maiúsculas e
 * minúsculas
 * c) quantos apelidos terminam com a letra "o", ignorando maiúsculas e
 * minúsculas
 * - Ao final, apresentar os resultados.
 * 
 * 25. Criar uma classe chamada Exercicio25.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Criar um menu com switch e while.
 * - O menu deve ter as opções:
 * 1 - Registrar atendimento
 * 2 - Mostrar quantidade de atendimentos
 * 3 - Mostrar quantidade de atendimentos urgentes
 * 4 - Sair
 * - Quando escolher 1:
 * - solicitar o nome da pessoa atendida
 * - solicitar o tipo de atendimento
 * - perguntar se o atendimento é urgente
 * - contar mais um atendimento
 * - se for urgente, contar mais um atendimento urgente
 * - Quando escolher 2:
 * - mostrar a quantidade total de atendimentos
 * - Quando escolher 3:
 * - mostrar a quantidade de atendimentos urgentes
 * - Quando escolher 4:
 * - encerrar o sistema
 * - Para opção inválida:
 * - mostrar mensagem de erro

 * 4. Criar uma classe chamada Exercicio04.
 * Criar o método main.
 * 
 * O que deve ser feito:
 * - Solicitar com JOptionPane o nome de um aluno.
 * - Solicitar com JOptionPane o nome de um livro emprestado.
 * - Solicitar com JOptionPane a quantidade de dias que o livro ficará
 * emprestado.
 * - Converter a quantidade de dias para int.
 * - Calcular a data aproximada de devolução considerando apenas a quantidade de
 * dias informada.
 * - Apresentar em uma mensagem:
 * a) nome do aluno
 * b) nome do livro
 * c) quantidade de dias de empréstimo
 * d) mensagem informando que o empréstimo foi registrado
 * 
*/