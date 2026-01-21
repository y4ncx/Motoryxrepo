package org.y4ncx.domain.model;

public class Moto {
    private Long id;
    private String marca;
    private String modelo;
    private Double cilindraje;
    private String desc;


    public Moto (Long id, String marca, String modelo, Double cilindraje, String desc){
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindraje = cilindraje;
        this.desc = desc;
    };

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getMarca() {return marca;}
    public void setMarca(String marca) {this.id = id;}

    public String getModelo() {return modelo;}
    public void setModelo(String modelo) {this.modelo = modelo;}

    public Double getCilindraje() {return cilindraje;}
    public void setCilindraje(Double cilindraje) {this.cilindraje = cilindraje;}

    public String getDesc() {return desc;}
    public void setDesc(String desc) {this.desc = desc;}


}
