package aulapratica2;

public class ClienteApp {

    public static void main(String[] args){

        ClientePF clientePF = new ClientePF("yyyyyyyy", "bairro tal", "12345678901");
        ClientePJ clientePj = new ClientePJ("gggggg", "bairro fulano", "009990907765554");

        System.out.println("cliente pf dados: " + clientePF.getNome() + " " + clientePF.getEndereco());

        System.out.println(clientePF.toString());
        System.out.println(clientePj.toString());

    } // fim da aula 22222
}
