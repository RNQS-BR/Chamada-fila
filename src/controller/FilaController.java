
package controller;
import javax.swing.JOptionPane;
import model.FilaGenerica;
import model.Cliente;
public class FilaController {
    public void Inserirc1(FilaGenerica<Cliente> fila, int senhaNormal){
        Cliente c1 = new Cliente();                    
        
        c1.setNome(JOptionPane.showInputDialog("Nome: "));
        c1.setNumero(senhaNormal);
                    
        fila.Insert(c1);
                    
        senhaNormal++;        
    }
    
    public void Inseirirc2(FilaGenerica<Cliente> filaPrioritaria, int senhaPrioritaria){
        Cliente c2 = new Cliente();
        
        c2.setNome(JOptionPane.showInputDialog("Nome: "));
        c2.setNumero(senhaPrioritaria);
        
        filaPrioritaria.Insert(c2);
        
        senhaPrioritaria++;        
    }
    
    
    public void chamar(FilaGenerica<Cliente> fila, FilaGenerica<Cliente> filaPrioritaria, int senhaNormal, int senhaPrioritaria) throws Exception{
        Cliente atendido;
        if(fila.isEmpty() && filaPrioritaria.isEmpty()){
            throw new Exception("Filas vazias");
        }
        if(filaPrioritaria.isEmpty()){
           atendido = fila.remove();
           System.out.println("Cliente atendido " + atendido);   
        }
        
        int cont = 0;
        while(!filaPrioritaria.isEmpty() && cont < 3 ){ 
         atendido = filaPrioritaria.remove();
         System.out.println("Cliente atendido " + atendido);   
         cont = cont + 1;
       }        
    }
}
