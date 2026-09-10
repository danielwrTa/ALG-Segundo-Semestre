 
import javax.swing.JOptionPane;
 
public class Busca {
    public int n;
    public user [] listaUser;
    public int pos = -1;
 
 
    Busca( int n) {
        this.n = n;
        listaUser = new user [ this.n];
 
    }


    public static void main(String[] args) {
 
       
        String strn = JOptionPane.showInputDialog(null, "Qtds de usuarios?");
        Busca b1 = new Busca ( Integer.parseInt(strn) );
        String strItem;
        String menu = "*** Menu de controle *** \n1 Inserir \n2 Listar \n Sair";
        while (true){
            strItem = JOptionPane.showInputDialog(null, menu);

            switch (strItem) {
                case "1":
                    inserir(nome, senha);
                    break;
                case "2":

                break;
                default:
                    throw new AssertionError();
            }
           
 
        }
 
 
 
    }
 
 
}
 
 