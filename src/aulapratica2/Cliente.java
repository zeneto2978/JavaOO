package aulapratica2;


// Aula sobre Herança

public class Cliente {

    // Seguindo sobre Encapsulamento
    private String nome;
    private String endereco;

    public Cliente (String nome, String endereco){ // Metodo Construtor

        this.nome=nome;
        this.endereco=endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String toString(){
        return "nome: " + nome + "endereco: " + endereco;
    }
}
