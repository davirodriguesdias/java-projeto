package com.agenda.model;

public class Endereco {
    private String rua;
    private String cidade;
    private String estado;
    private String cep;


    public Endereco(String rua, String cidade, String estado, String cep) {
        this.rua = rua;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public String getRua() { 
        return rua; 
    }
   
    public String getCidade() { 
        return cidade; 
    }
    
    public String getEstado() { 
        return estado; 
    }
    
    public String getCep() { 
        return cep; 
    }
    public void setCep(String cep) { 
        this.cep = cep; 
    }
     public void setRua(String rua) { 
        this.rua = rua; 
    }
    public void setCidade(String cidade) { 
        this.cidade = cidade; 
    }
    public void setEstado(String estado) { 
        this.estado = estado; 
    }

    public String toString() {
        return rua + ", " + cidade + " - " + estado + " (CEP: " + cep + ")";
    }

}

