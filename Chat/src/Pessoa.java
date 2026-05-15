public class Pessoa extends Colleague {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void enviar(String s, String msg) {
        System.out.println(nome + " mandou para " + s + ": " + msg);
        getMediator().sendOperation(nome, s, msg);
    }

    public void receive(String s, String msg) {
        System.out.println(nome + " recebeu de " + s + ": " + msg);
    }
}
