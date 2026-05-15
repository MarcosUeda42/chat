public class App {
    public static void main(String[] args) throws Exception {
        ConcreteMediator mediator = new ConcreteMediator();

        Pessoa pessoa1 = new Pessoa("Pessoa1");
        Pessoa pessoa2 = new Pessoa("Pessoa2");

        mediator.addPessoa(pessoa1);
        mediator.addPessoa(pessoa2);

        pessoa1.enviar("Pessoa2", "Olá, Pessoa2");
        pessoa2.enviar("Pessoa1", "Tchau, Pessoa1");
    }
}
