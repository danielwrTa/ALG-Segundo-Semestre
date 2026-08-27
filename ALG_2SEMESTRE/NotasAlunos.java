
import javax.swing.JOptionPane;



public class NotasAlunos {

    
    
    public static Aluno[] listaAlunos;
    public static int pos = -1;

    
    public static void main(String[] args) {
    int option;
    do { 
        option = Interger.parseInt(JOptionPane.showInputDialog("MENU\n 1- Definir quantidade de alunos\n 2- Inserir aluno \n Listar aluno\n 4 - sair"));
        switch (option) {
            case 1 :
                int tot = Integer.parseInt(JOptionPane.showInputDialog("Quantos alunos?"));
                listaalunos = new listaalunos[tot];
                break;
            case 2 :
                
                break;
             case 3 :
                
                break;
             case 4 :
                
                break;
        
            default:
                break;
        }
    } while (option != 4);

    }
}
