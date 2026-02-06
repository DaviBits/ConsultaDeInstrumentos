package com.example.ejercicioconsultas.logica;

public class Instrumento {
    enum Tipo{
        IDENTIFICAR, TRATAR
    }
    enum Condicion{
        ESTRES, ANSIEDAD, AMBAS
    }
    enum Forma{
        TEST, ESCALA, CUESTIONARIO
    }
    private String nombre;//NOMBRE DEL INSTRUMENTO
    private Condicion condicion;//ANSIEDAD ESTRES O AMBAS
    private Forma forma;//TEST, ESCALA O CUESTIONARIO
    private Tipo tipo; //ES PARA IDENTIFICAR O TRATAR
    private String autores;//NOMBRE DEL AUTOR O AUTORES
    private boolean confianza;//CUENTA O NO CON EVALUACION DE CONFIANZA
    private boolean validez;//CUENTA O NO CON EVALUACION DE VALIDEZ
    private String citaDeEvaluacion;
    private int clave;//ID DEL INSTRUMENTO

    public Instrumento(int clave, String nombre, Condicion condicion, Forma forma,Tipo tipo,
                       String autores, boolean confianza, boolean validez, String citaDeEvaluacion) {
        this.clave = clave;
        this.nombre = nombre;
        this.condicion = condicion;
        this.forma = forma;
        this.tipo=tipo;
        this.autores = autores;
        this.confianza = confianza;
        this.validez=validez;
        this.citaDeEvaluacion = citaDeEvaluacion;
    }

    public Instrumento(){

    }
    //GETTERS
    public String getNombre(){return nombre;}
    public Condicion getCondicion(){return condicion;}
    public Forma getForma() {return forma;}
    public Tipo getTipo() {return tipo;}
    public String getAutores(){return autores;}
    public int getClave() {return clave;}
    public String getCitaDeEvaluacion() {return citaDeEvaluacion;}
    public boolean isConfianza() {return confianza;}
    public boolean isValidez() {return validez;}

    //SETTERS
    public void setCondicion(Condicion condicion) {this.condicion = condicion;}
    public void setForma(Forma forma) {this.forma = forma;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setAutores(String autores) {this.autores = autores;}
    public void setCitaDeEvaluacion(String citaDeEvaluacion) {this.citaDeEvaluacion = citaDeEvaluacion;}
    public void setTipo(Tipo tipo) {this.tipo = tipo;}
    public void setClave(int clave) {this.clave = clave;}
    public void setConfianza(boolean confianza) {this.confianza = confianza;}
    public void setValidez(boolean validez) {this.validez = validez;}

    //otros metodos
    public String toString(){
        return "=====================================================\n" +
                "clave=" + clave +
                ", \n nombre='" + nombre + '\'' +
                ", \n tipo=" + tipo +
                ", \n condicion=" + condicion +
                ", \n forma=" + forma +
                ", \n autor(es)='" + autores + '\'' +
                ", \n confiabilidad=" + (confianza ? "Sí" : "No") +
                ", \n validez=" + (validez ? "Sí" : "No") +
                ", \n cita='" + citaDeEvaluacion + '\'' +
                "\n=====================================================";
    }
}
