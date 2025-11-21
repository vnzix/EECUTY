
package com.eecuty.marketplace.model;

public class Product extends AbstractEntity {
    private String nome;
    private String descricao;
    private double preco;
    private Category categoria;
    private String imageUrl;
    private String tag;
    private String sellerId;

    public Product() { super(); }

    public Product(String nome, String descricao, double preco, Category categoria, String imageUrl, String tag, String sellerId) {
        super();
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.imageUrl = imageUrl;
        this.tag = tag;
        this.sellerId = sellerId;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public Category getCategoria() { return categoria; }
    public void setCategoria(Category categoria) { this.categoria = categoria; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getSellerId() { return sellerId; }
    public void setSellerId(String sellerId) { this.sellerId = sellerId; }
}
