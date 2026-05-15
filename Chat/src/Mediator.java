public interface Mediator {
    void addPessoa(Pessoa pessoa);
    void sendOperation(String e, String r, String msg);
    Pessoa getPessoa(String name);
}
