
package view;
import javax.swing.JOptionPane;
import model.FilaGenerica;
import model.Cliente;
import controller.FilaController;
public class Principal {
    public static void main(String[] args) throws Exception {
        FilaController fc = new FilaController();
        FilaGenerica<Cliente> fila = new FilaGenerica();
        FilaGenerica<Cliente> filaPrioritaria = new FilaGenerica();
        
        int senhaNormal = 1;
        int senhaPrioritaria = 1;
        
        int op = 0;
        while(op!=9){
            op = Integer.parseInt(JOptionPane.showInputDialog("1- adicionar senha normal \n"
                    + "2- adicionar senha prioritária \n"
                    + "3- chamar pessoa \n"
                    + "9- sair"));
            switch(op){
                case 1:
                fc.Inserirc1(fila, senhaNormal);
                break;
                
                case 2:
                fc.Inseirirc2(filaPrioritaria, senhaPrioritaria);
                break;
                
                case 3:
                fc.chamar(fila, filaPrioritaria, senhaNormal, senhaPrioritaria);
                break;
                
                case 9:
                   System.exit(0);
                    
            }
        }
        
    }
 
}
