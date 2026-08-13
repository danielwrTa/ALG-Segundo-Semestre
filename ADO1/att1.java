
import javax.swing.JOptionPane;

public class att1 {

    public static int linha = -1;
    public static String nome[] = new String[20];
    public static double nota1[] = new double[20];
    public static double nota2[] = new double[20];
    public static double media[] = new double[20];

    public static void ler(String nom, double n1, double n2) {
        if (linha >= 19) {
            JOptionPane.showMessageDialog(null, "Limite de alunos atingido!");
            return;
        }

        linha++;
        nome[linha] = nom;
        nota1[linha] = n1;
        nota2[linha] = n2;
        media[linha] = (n1 + n2) / 2;
    }

    public static void exibir() {
        if (linha == -1) {
            JOptionPane.showMessageDialog(null, "Nenhum aluno cadastrado!");
            return;
        }

        String saida = "ALUNOS CADASTRADOS\n\n";

        for (int i = 0; i <= linha; i++) {
            saida += "Nome: " + nome[i]
                    + "\nNota 1: " + nota1[i]
                    + "\nNota 2: " + nota2[i]
                    + "\nMédia: " + media[i]
                    + "\n-------------------\n";
        }

        JOptionPane.showMessageDialog(null, saida);
    }

    public static void main(String[] args) {

        int opcao;

        do {

            String menu = "MENU\n\n"
                    + "1 - Cadastrar aluno\n"
                    + "2 - Exibir alunos\n"
                    + "3 - Sair\n\n"
                    + "Escolha uma opção:";

            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {

                case 1:
                    String nom = JOptionPane.showInputDialog("Digite o nome:");

                    double n1 = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite a Nota 1:"));

                    double n2 = Double.parseDouble(
                            JOptionPane.showInputDialog("Digite a Nota 2:"));

                    ler(nom, n1, n2);
                    break;

                case 2:
                    exibir();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Programa encerrado!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 3);
    }
}
