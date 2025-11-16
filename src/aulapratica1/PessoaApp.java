package aulapratica1;

public class PessoaApp {
    public static void main(String[] args){
        Pessoa pessoa1 = new Pessoa(1,"José Neto");
        Pessoa pessoa2 = new Pessoa(2,"eitor");
        Pessoa pessoa3 = new Pessoa(3,"Bernardo");

        System.out.println("O nome do objeto pessoa2 é: " + pessoa2.getNome());

        pessoa2.setNome("Heitor");
        System.out.println("O nome do objeto pessoa2 é: " + pessoa2.getNome());

    }
}
