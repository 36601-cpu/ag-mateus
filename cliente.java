public class Cliente {
    
    private String nome;
    private int idade;
    private String email;
    private double saldo;

    // Construtor padrão
    public Cliente() {
        this.nome = "Sem nome";
        this.idade = 0;
        this.email = "sememail@email.com";
        this.saldo = 0.0;
    }

    // Construtor parametrizado
    public Cliente(String nome, int idade, String email, double saldo) {
        setNome(nome);
        setIdade(idade);
        setEmail(email);
        setSaldo(saldo);
    }

    // Getters e Setters com validação
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Email inválido!");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo inválido!");
        }
    }

    // Métodos específicos
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    // toString sobrescrito
    @Override
    public String toString() {
        return "Nome: " + nome +
               "\nIdade: " + idade +
               "\nEmail: " + email +
               "\nSaldo: R$ " + saldo;
    }
}