public class Cliente {

    private String nome;
    private String telefone;
    private String email;
    private Integer id;

    public Cliente() {
    }

    // Construtor para inserção (sem ID).
    public Cliente(String nome, String telefone, String email) {
        this.nome = nome.toUpperCase();
        this.telefone = telefone;
        this.email = email;
    }

    // Construtor completo (com ID)
    public Cliente(Integer id, String nome, String telefone, String email) {
        this(nome, telefone, email);
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}