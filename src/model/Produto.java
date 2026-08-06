package model;

import exception.EstoqueInsuficienteException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Produto {
    private Integer id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int quantidadeEstoque;
    private LocalDateTime criadoEm;

    public void baixarEstoque(int quantidade) throws EstoqueInsuficienteException {
        if(quantidade<1){
            throw new IllegalArgumentException("quantidade deve ser maior que zero!");
        }
        if (quantidade > this.quantidadeEstoque){
            throw new EstoqueInsuficienteException("Quantidade de saida não pode ser maior que o estoque!");
        }
        this.quantidadeEstoque -= quantidade;
    }

    public void repor(int quantidade) {
        if( quantidade<1){
            throw new IllegalArgumentException("quantidade deve ser maior que zero!");
        }
        this.quantidadeEstoque+=quantidade;
    }

    public Produto(String nome, String descricao, BigDecimal preco, int quantidadeEstoque) {
        this.nome = nome;
        if(quantidadeEstoque>=0){
            this.quantidadeEstoque = quantidadeEstoque;
        }else{
            throw new IllegalArgumentException("Quantidade não pode ser negativa!");
        }
        this.criadoEm = LocalDateTime.now();
        this.descricao = descricao;
        if(preco.compareTo(BigDecimal.ZERO)>0) {
            this.preco = preco;
        }else{
            throw new IllegalArgumentException("preço deve ser maior que zero!");
        }
    }

    public Produto(Integer id, String nome, String descricao, BigDecimal preco,
                   int quantidadeEstoque, LocalDateTime criadoEm) {
        this(nome, descricao, preco,quantidadeEstoque );
        this.id = id;
        this.criadoEm = criadoEm;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', descricao='" + descricao + "', preco=" + preco + ", estoque=" + quantidadeEstoque + ", criadoEm=" + criadoEm + "}";
    }
}
