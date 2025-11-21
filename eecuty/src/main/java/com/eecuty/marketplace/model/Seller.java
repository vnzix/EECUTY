
package com.eecuty.marketplace.model;

public class Seller extends User {
    private String companyName;
    private String cnpj;

    public Seller() { super(); }

    public Seller(String nome, String email, String username, String password, String companyName, String cnpj) {
        super(nome, email, username, password);
        this.companyName = companyName;
        this.cnpj = cnpj;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
}
