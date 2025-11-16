package aulapratica1;


// Classes e Objetos
// Essa Classe nao é executável... Precisa de uma Classe Main para ser executada
public class Pessoa { // Classe


    // o "private" faz parte do Encapsulamento
    private int codigo; // atributo

    private String nome; // atributo


    public Pessoa(int codigo, String nome){ // Métdo Construtor: inicializa o dados do Objeto

        this.codigo=codigo;

        this.nome=nome;
        // this refere-se a Classe Pessoa

    }

    public int getCodigo(){ // GetCodigo isso retorna
        return codigo;
    }

    public void setCodigo(int codigo){ //  setCodigo isso Modifica
        this.codigo=codigo;
    }

    public String getNome(){ // GetNome isso retorna
        return nome;
    }

    public void setNome(String nome){ // isso Modifica
        this.nome=nome;
    }

}
