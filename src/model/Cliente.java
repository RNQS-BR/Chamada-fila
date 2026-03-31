
package model;

public class Cliente {

    private int numero;
    private String nome;

    public Cliente(){
        this.numero = 0;
        this.nome= "";
    }
    
    public Cliente(int numero, String nome){
        this.nome = nome;
        this.numero = numero;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public int getNumero(){
        return this.numero;
    }    
    @Override
    public String toString(){
        return "Cliente [nome=" + nome + ", numero=" + numero + "]";
    }

}
