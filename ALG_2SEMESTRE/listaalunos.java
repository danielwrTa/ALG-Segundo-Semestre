import javax.swing.JOptionPane;

import Aluno.Aluno;


public class listaalunos {
    public int n;
    public Aluno lista_alunos[];

    public int indice = -1;

    public listaalunos (int totalAlunos) {

        this.n = totalAlunos;
        lista_alunos = new Aluno[n];
        this.indice = -1;
    }

    public void setAluno(String nome, double p1, double p2, double ado){
        if (indice > n) {

            System.out.println("istoro");
            
        }
        indice ++;
        this.lista_alunos [indice] = new Aluno();
        this.lista_alunos [indice].nome = nome;
        this.lista_alunos [indice].p1 = p1;
        this.lista_alunos [indice].p2 = p2;
        this.lista_alunos [indice].ado = ado;

    }

    public void listar(){

        String saida = "";
        for (Aluno aluno : lista_alunos) {
            saida+=aluno.nome+" - "+aluno.p1+" - "+aluno.p2+" - "+aluno.ado+"\n";
        }

        JOptionPane.showMessageDialog(null, saida);

    }

    public static void main(String[] args) {
        String totstr = JOptionPane.showInputDialog("Quantos");

        int tot = Integer.parseInt(totstr);

        listaalunos l1 = new listaalunos(tot);
        
        l1.setAluno("Eliseu", 10, 3, 8);
        l1.setAluno("maria", 10, 3, 8);
        
    }
}
