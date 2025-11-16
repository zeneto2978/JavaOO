package aulapratica2;


//Conceito de Herança
// class PessoaPj = Classe filha / que herda


// "extends" = Herda da Classe Pai (Cliente.Java)
public class ClientePJ extends Cliente{

    private String cnpj; // atributo

    //Metodo Construtor
    public ClientePJ(String nome, String endereco, String cnpj){
        super(nome, endereco); // "super" classe Pai
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String toString(){
        return super.toString()+ "cnpj: " + cnpj;
    }
}
