package model;

import java.time.LocalDateTime;

public class Cliente {
    private Integer id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private LocalDateTime criadoEm;

    public Cliente(String nome, String cpf , String email, String telefone) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("cliente deve ter um nome");
        }else{this.nome = nome;}
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("cliente deve ter um CPF");
        }else{this.cpf = cpf;}

        this.email = email;
        this.telefone = telefone;
        this.criadoEm = LocalDateTime.now();
    }

    public Cliente(Integer id, String nome, String cpf, String email, String telefone, LocalDateTime criadoEm) {

        this(nome,cpf,email,telefone);
        this.id = id;
        this.criadoEm = criadoEm;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", email='" + email + '\'' +
                ", telefone='" + telefone + '\'' +
                ", criadoEm=" + criadoEm +
                '}';
    }
}
