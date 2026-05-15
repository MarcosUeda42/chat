import java.util.ArrayList;
import java.util.List;

public class ConcreteMediator implements Mediator {
    private List<Pessoa> pessoas;

    public ConcreteMediator() {
        this.pessoas = new ArrayList<>();
    }

    public void addPessoa(Pessoa pessoa) {
        pessoas.add(pessoa);
        pessoa.setMediator(this);
    }

    public Pessoa getPessoa(String name) {
        for (Pessoa p : pessoas) {
            if (p.getNome().equals(name)) {
                return p;
            }
        }
        return null;
    }

    public void sendOperation(String e, String r, String msg) {
        Pessoa dest = getPessoa(r);
        if (dest != null) {
            dest.receive(e, msg);
        } else {
            System.out.println("Erro: " + r + " não encontrado.");
        }
    }
}
